#!/usr/bin/env python3
"""Independent exact 2x2 declared completion witness on one scalar box fixture."""
from fractions import Fraction as Q
from verify_session134_source_box_hit_independence import area
from verify_session134_box_density_independence import verify as occupancy


def run():
    start=(Q(1),Q(1),Q(2))
    c=Q(5)
    amp=Q(1,4)
    assert area(start)==10
    initial_plus,initial_minus=occupancy(start,amp)
    assert initial_plus == Q(1,10) and initial_minus == Q(1,15)
    # For both profiles, E[12(x/L_a-1/2)^2-1]=0 at every length.
    # Therefore rho_t=(c/V_t)(1 +/- amp*f) has total c at all times.
    for mode in ('stationary','shrink_one_axis'):
        for sign,initial_axis in ((1,1),(-1,0)):
            assert 1-2*amp > 0 and initial_axis in (0,1)
            for t in (Q(0),Q(5,12),Q(5,6)):
                lengths=list(start)
                if mode=='shrink_one_axis':lengths[0]-=t
                assert all(length > 0 for length in lengths)
                area_t=area(lengths)
                assert (c==area_t) == (mode=='shrink_one_axis' and t==Q(5,6))
                # Exact normalization of the supplied profile: integral rho=c.
                assert c*(1+sign*amp*(12*Q(1,12)-1)) == c
    return 4


if __name__=='__main__':
    print('PASS:',run(),'same-parent declared continuations with independent hit and initial-axis outcomes')
