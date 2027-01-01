#!/usr/bin/env python3
"""Exact same-geometric-orbit, distinct declared positive-time parametrizations."""
from fractions import Fraction as Q
from verify_session134_source_box_hit_independence import area

def verify():
    initial=(Q(1),Q(1),Q(2));content=Q(5)
    start=area(initial)
    end=area((Q(0),Q(1),Q(2)))
    slope=start-end
    hit=(start-content)/slope
    assert hit==Q(5,6) and 0<hit<initial[0]
    times=[]
    for rate in (Q(1),Q(1,2),Q(3,2),Q(2)):
        t=hit/rate
        assert rate>0 and t>0
        before=area((initial[0]-rate*t/2,*initial[1:]))
        at=area((initial[0]-rate*t,*initial[1:]))
        assert before>content and at==content
        assert initial[0]-rate*t==initial[0]-hit==Q(1,6)
        times.append(t)
    assert len(set(times))==4
    return times

if __name__=='__main__':print('PASS: same source geometric first hit; four distinct declared positive clock times',verify())
