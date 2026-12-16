"""Sweep response speed and environmental gain against the current 3x calibration."""
from itertools import product
import statistics

import temperature_simulation as sim

sim.UPDATES = 1600  # 13m 20s at 10 game ticks per update
CASES = list(product((-30, -15, 0, 10, 20, 30, 40, 55), (0, 1), (0, 1),
                     (0, .42), (0, 1), (.2, .7, 1), (0, .0015), (False, True)))
CURRENT = (.000165, .00105, .00006, .45, .35, .0036, .000024, .00075, True)


def candidate(response_scale, ambient_gain):
    rates = list(CURRENT)
    for index in (0, 1, 2):
        rates[index] *= response_scale * ambient_gain
    for index in (5, 6, 7):
        rates[index] *= response_scale
    return tuple(rates)


if __name__ == '__main__':
    print(f"cases={len(CASES)}; duration={sim.UPDATES * 10} game ticks each")
    for speed, gain in product((1, 1.5, 2), (1, 1.25, 1.5)):
        rows = [sim.run((*case[:6], case[6] * 3 * speed, case[7]), candidate(speed, gain))
                for case in CASES]
        exits = [r['exit_ticks'] for r in rows if r['exit_ticks'] is not None]
        outside = sum(r['end'] < 34.5 or r['end'] > 39.5 for r in rows)
        print(f"speed={speed:g}x ambient_gain={gain:g}x outside={outside}/{len(rows)} "
              f"avg_end={statistics.mean(r['end'] for r in rows):.2f}C "
              f"median_comfort_exit={statistics.median(exits) if exits else 'none'} ticks "
              f"mean_max_step={statistics.mean(r['max_step'] for r in rows):.4f}C "
              f"worst_step={max(r['max_step'] for r in rows):.4f}C "
              f"not_settled={sum(r['tail_range'] > .05 for r in rows)}")
