"""Compare 1x–2x response-rate candidates on a deterministic subset of the full grid."""
from itertools import product
import statistics

from temperature_simulation import run

UPDATES = 2400
CASES = product((-30, -15, 0, 20, 40, 55), (0, 1), (0, 1), (0, .42),
                (0, 1), (.2, 1), (0, .0015), (False, True))
BASE_CASES = list(CASES)
BASE_RATES = (.000165, .00105, .00006, .45, .35, .0036, .000024, .00075, True)


def rates_at(scale):
    rates = list(BASE_RATES)
    for index in (0, 1, 2, 5, 6, 7):
        rates[index] *= scale
    return tuple(rates)


if __name__ == '__main__':
    import temperature_simulation as sim
    sim.UPDATES = UPDATES
    print(f"parameter sweep: {len(BASE_CASES)} conditions per rate, {UPDATES} updates each")
    for scale in (1, 1.5, 2):
        rows = [run((*case[:6], case[6] * 3 * scale, case[7]), rates_at(scale)) for case in BASE_CASES]
        exits = [r['exit_ticks'] for r in rows if r['exit_ticks'] is not None]
        outside = sum(r['end'] < 34.5 or r['end'] > 39.5 for r in rows)
        print(f"scale={scale} outside={outside}/{len(rows)} "
              f"mean_end={statistics.mean(r['end'] for r in rows):.2f}C "
              f"mean_scenario_max_step={statistics.mean(r['max_step'] for r in rows):.4f}C "
              f"worst_step={max(r['max_step'] for r in rows):.4f}C "
              f"median_comfort_exit={statistics.median(exits) if exits else 'none'} ticks "
              f"not_settled={sum(r['tail_range'] > .05 for r in rows)}")
