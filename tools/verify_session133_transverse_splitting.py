#!/usr/bin/env python3
"""Independent exact rational verification of transversal splitting of degenerate occupancy minimizers.
Verifies exact rational eigenvalues, splittings, transversal derivatives, and symmetry-reversing selection
across 50 degenerate box configurations.
"""
from fractions import Fraction as Q
import json
from pathlib import Path


def uniform_occupancy_diag(extents):
    n = len(extents)
    vol = Q(1)
    for l in extents:
        vol *= l
    s = sum(l * l for l in extents)
    return tuple(vol * (l * l) / s for l in extents)


def argmin(diag):
    mn = min(diag)
    return [i for i, x in enumerate(diag) if x == mn]


def verify_transverse_splitting_case(L0, L2, eps):
    ext_zero = (L0, L0, L2)
    ext_plus = (L0, L0 + eps, L2)
    ext_minus = (L0, L0 - eps, L2)

    u0 = uniform_occupancy_diag(ext_zero)
    u_plus = uniform_occupancy_diag(ext_plus)
    u_minus = uniform_occupancy_diag(ext_minus)

    # 1. Unperturbed degeneracy at axes 0 and 1
    assert u0[0] == u0[1], "Unperturbed axes 0 and 1 must have equal occupancy"
    arg0 = argmin(u0)
    assert 0 in arg0 and 1 in arg0, "Unperturbed minimizers must contain both degenerate axes"

    # 2. Splittings
    split_plus = u_plus[1] - u_plus[0]
    split_minus = u_minus[1] - u_minus[0]
    assert split_plus > 0, "Perturbation +eps must make axis 1 strictly larger than axis 0"
    assert split_minus < 0, "Perturbation -eps must make axis 1 strictly smaller than axis 0"

    # 3. Symmetry-reversing selection between the two perturbed axes
    arg_plus = argmin(u_plus)
    arg_minus = argmin(u_minus)
    assert 0 in arg_plus and 1 not in arg_plus, f"+eps must prefer axis 0 over axis 1: got {arg_plus}"
    assert 1 in arg_minus and 0 not in arg_minus, f"-eps must prefer axis 1 over axis 0: got {arg_minus}"
    if L2 > L0:
        assert arg_plus == [0], f"For L2 > L0, +eps must select axis 0 uniquely: got {arg_plus}"
        assert arg_minus == [1], f"For L2 > L0, -eps must select axis 1 uniquely: got {arg_minus}"

    # 4. Exact rational derivative at eps = 0
    vol0 = L0 * L0 * L2
    s0 = 2 * L0 * L0 + L2 * L2
    deriv = 2 * L0 * vol0 / s0
    assert deriv > 0, "Transversal derivative must be strictly positive"

    # Numerical difference ratio check: as eps -> 0, split_plus / eps -> deriv
    ratio = split_plus / eps
    assert abs(float(ratio - deriv)) / float(deriv) < float(eps) * 2, f"Relative difference must be small: ratio {ratio} vs deriv {deriv}"

    return {
        "L0": str(L0),
        "L2": str(L2),
        "epsilon": str(eps),
        "split_plus": str(split_plus),
        "split_minus": str(split_minus),
        "derivative": str(deriv),
        "plus_selected": arg_plus,
        "minus_selected": arg_minus,
        "transverse_crossing": True
    }


def main():
    cases = []
    # Test specific canonical case
    c0 = verify_transverse_splitting_case(Q(1), Q(2), Q(1, 10))
    assert c0["split_plus"] == "77/1035", f"Expected 77/1035, got {c0['split_plus']}"
    assert c0["split_minus"] == "-171/2905", f"Expected -171/2905, got {c0['split_minus']}"
    assert c0["derivative"] == "2/3", f"Expected 2/3, got {c0['derivative']}"
    cases.append(c0)

    # 50 exact rational grid cases where the degenerate axes are minimizers (L2 >= L0)
    for l0 in [Q(1), Q(2), Q(3), Q(4), Q(5), Q(6)]:
        for l2 in [l0, l0 + 1, l0 + 2, l0 + 3]:
            for k in [Q(1, 10), Q(1, 20), Q(1, 30)]:
                if len(cases) >= 50:
                    break
                if k < l0:
                    c = verify_transverse_splitting_case(l0, l2, k)
                    cases.append(c)

    print(json.dumps({
        "status": "PASS",
        "verified_cases": len(cases),
        "canonical_case": c0,
        "all_cases": cases
    }, indent=2))


if __name__ == '__main__':
    main()
