"""Deterministic port of TemperatureRegulationModel; run with python tools/temperature_simulation.py."""
from itertools import product
import csv
from pathlib import Path

UPDATES = 4800  # 40 minutes at 10 game ticks/update
AMBIENTS = (-30, -15, 0, 10, 20, 30, 40, 55)
WINDS = (0, .5, 1)
WETNESSES = (0, 1)
INSULATION = (0, .2, .42)
EXPOSURES = (0, 1)
HYDRATIONS = (.2, .7, 1)
ACTIVITIES = (0, .0015)


def clamp(v, lo, hi):
    return max(lo, min(hi, v))


def smooth(a, b, v):
    p = clamp((v - a) / (b - a), 0, 1)
    return p * p * (3 - 2 * p)


def step(body, ambient, biome, wind, wet, insulation, exposure, hydration, activity,
         air_rate, water_rate, wet_rate, wind_gain, wet_calm, homeostasis_rate,
         sweat_rate, hydration_cooling_rate, water_gradient, immersed=False,
         cold_air_gain=1, cold_wind_gain=.45):
    stress = ambient - 20
    extreme = max(smooth(1.5, 2, biome), smooth(.15, -.5, biome))
    sensitivity = 1 + .65 * (smooth(1.5, 2, biome) * smooth(0, 8, stress)
                             + smooth(.15, -.5, biome) * smooth(0, 8, -stress))
    cold_exposure = max(20 - ambient, 0)
    cold_gain = 1 + (cold_air_gain - 1) * smooth(0, 5, cold_exposure)
    effective_wind_gain = cold_wind_gain if stress < 0 else wind_gain
    air = stress * air_rate * sensitivity * (.45 + .55 * exposure) * (1 - .65 * insulation) * cold_gain * (1 + effective_wind_gain * wind)
    water_temp = clamp(ambient - 4, 4, 32)
    water = (water_temp - (body if water_gradient else 20)) * water_rate * sensitivity * (1 - .35 * insulation)
    hot_stress = smooth(0, 8, stress)
    hot_body = smooth(37, 38.5, body)
    homeostasis = (37 - body) * homeostasis_rate * (1 - (1 - hydration) * hot_stress * hot_body * extreme)
    wet_loss = wet * (wet_calm + (1 - wet_calm) * wind) * cold_exposure * wet_rate * sensitivity * (.45 + .55 * exposure) * (1 - insulation)
    transfer = water if immersed else max(air - wet_loss, -.04)
    sweating = clamp((body - 37.5) / 2, 0, 1) * max(ambient - 20, 0) * sweat_rate * hydration * exposure
    hydration_cooling = hydration_cooling_rate * hot_stress * hydration * (.5 + .5 * exposure)
    dehydration = smooth(.25, 0, hydration)
    dehydration_heat = (39 + 4 * dehydration - body) * .01 * dehydration * smooth(1.5, 2, biome) * hot_stress
    nxt = clamp(body + transfer + homeostasis + activity + dehydration_heat - sweating - hydration_cooling, 25, 45)
    regulation = smooth(.75, .85, hydration) * extreme * max(hot_stress, hot_body)
    regulated = min(nxt, max(38.5, body - .05))
    return nxt + (regulated - nxt) * regulation


def run(case, coeffs, event=None, cold_air_gain=1, cold_wind_gain=.45):
    ambient, wind, wet, insulation, exposure, hydration, activity, immersed = case
    biome = 2 if ambient >= 35 else -.5 if ambient <= -5 else .5
    body, low, high, max_step, first_exit = 37., 37., 37., 0., None
    tail = []
    for i in range(1, UPDATES + 1):
        a, w = ambient, wet
        if event == 'snap' and i <= UPDATES // 2:
            a, w = 20, 0
        elif event == 'get_wet' and i > UPDATES // 2:
            w = 1
        nxt = step(body, a, biome, wind, w, insulation, exposure, hydration, activity,
                   *coeffs, immersed, cold_air_gain, cold_wind_gain)
        max_step = max(max_step, abs(nxt - body))
        body = nxt
        low, high = min(low, body), max(high, body)
        if first_exit is None and not 36 <= body <= 38:
            first_exit = i * 10
        if i > UPDATES - 200:
            tail.append(body)
    return dict(case=case, low=low, high=high, end=body, max_step=max_step,
                exit_ticks=first_exit, tail_range=max(tail) - min(tail))


def suite(coeffs, activity_scale=1, cold_air_gain=1, cold_wind_gain=.45):
    cases = product(AMBIENTS, WINDS, WETNESSES, INSULATION, EXPOSURES, HYDRATIONS, ACTIVITIES, (False, True))
    results = [run((*c[:6], c[6] * activity_scale, c[7]), coeffs,
                   cold_air_gain=cold_air_gain, cold_wind_gain=cold_wind_gain) for c in cases]
    return results


def report(label, results):
    outside = sum(r['end'] < 34.5 or r['end'] > 39.5 for r in results)
    unstable = sum(r['tail_range'] > .05 for r in results)
    mean_end = sum(r['end'] for r in results) / len(results)
    mean_step = sum(r['max_step'] for r in results) / len(results)
    print(f"{label}: n={len(results)} avg_end={mean_end:.2f}C outside_effect_threshold={outside} "
          f"avg_max_step={mean_step:.4f}C unstable_tail={unstable}")
    print("  worst end deviations:")
    for r in sorted(results, key=lambda x: -abs(x['end'] - 37))[:4]:
        a, wi, wet, ins, exp, hyd, act, immersed = r['case']
        print(f"    ambient={a:>3} wind={wi:.1f} wet={wet:.0f} insulation={ins:.2f} exposure={exp:.0f} "
              f"hydration={hyd:.1f} activity={act:.4f} immersed={immersed}: range={r['low']:.2f}..{r['high']:.2f} "
              f"end={r['end']:.2f} max_step={r['max_step']:.4f} exit_tick={r['exit_ticks']}")


if __name__ == '__main__':
    current = (.000165, .00105, .00006, .45, .35, .0036, .000024, .00075, True)
    faster = (.0004125, .002625, .00015, .45, .35, .0072, .000048, .0015, True)
    before = suite(current, activity_scale=3)
    after = suite(faster, activity_scale=6, cold_air_gain=4.5, cold_wind_gain=2.0)
    print(f"duration={UPDATES * 10} game ticks/scenario; dt=10 ticks; ambient grid={AMBIENTS}; "
          f"wind={WINDS}; wet={WETNESSES}; insulation={INSULATION}; exposure={EXPOSURES}; "
          f"hydration={HYDRATIONS}; base activity={ACTIVITIES}; activity scale=3x current/6x faster")
    report('current', before)
    report('faster', after)
    Path('build').mkdir(exist_ok=True)
    with Path('build/temperature-simulation.csv').open('w', newline='') as output:
        writer = csv.DictWriter(output, fieldnames=('version', 'ambient', 'wind', 'wet', 'insulation',
            'exposure', 'hydration', 'activity', 'immersed', 'min', 'max', 'end', 'max_step',
            'exit_ticks', 'tail_range'))
        writer.writeheader()
        for version, rows in (('current', before), ('faster', after)):
            for row in rows:
                a, wind, wet, insulation, exposure, hydration, activity, immersed = row['case']
                writer.writerow(dict(version=version, ambient=a, wind=wind, wet=wet,
                    insulation=insulation, exposure=exposure, hydration=hydration, activity=activity,
                    immersed=immersed, min=row['low'], max=row['high'], end=row['end'],
                    max_step=row['max_step'], exit_ticks=row['exit_ticks'], tail_range=row['tail_range']))
    for name, case, event in (
        ('cold snap', (-15, .8, 0, .45, 1, .7, 0, False), 'snap'),
        ('become wet in cold', (-15, 1, 0, 0, 1, .7, 0, False), 'get_wet'),
        ('hot snap', (40, .5, 0, .2, 1, .7, 0, False), 'snap'),
    ):
        x = run(case, current, event)
        y = run(case, faster, event, cold_air_gain=4.5, cold_wind_gain=2.0)
        print(f"{name}: current end={x['end']:.2f}C min={x['low']:.2f} max={x['high']:.2f}; "
              f"faster end={y['end']:.2f}C min={y['low']:.2f} max={y['high']:.2f} "
              f"max_step={y['max_step']:.4f}C")
