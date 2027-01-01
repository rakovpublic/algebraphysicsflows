#!/usr/bin/env python3
"""Independent integer-dimension audit of the existing CCDR chi readings.
No physical measure or source convention is adopted by this verifier.
"""

def check(k):
    assert 4<=k<=11
    g=k-2
    # Literal §1.1: V spatial k, boundary k-1, G_k dimension k-2.
    literal_boundary_over_g=(k-1)-g
    assert literal_boundary_over_g==1
    literal_chi=0-literal_boundary_over_g
    # R_ENT: spatial k-1, boundary k-2, entropy density L^{-(k-1)}.
    spatial=k-1
    corrected_boundary_over_g=(k-2)-g
    assert corrected_boundary_over_g==0
    rho_entropy=-(k-1)
    # With W=C^2 of dimension L^-4, c_W/G * W has dimension
    # [c_W]-(k-2)-4. To match rho_entropy, c_W must have L^3.
    required_cw=rho_entropy+g+4
    assert required_cw==3
    mismatch_if_dimensionless=(0-g-4)-rho_entropy
    assert mismatch_if_dimensionless==-3
    return k,literal_chi,corrected_boundary_over_g,required_cw

if __name__=='__main__':
    rows=[check(k) for k in range(4,12)]
    assert len(rows)==8
    print('PASS: k, literal chi exponent, conditional R_ENT boundary/G exponent, required c_W exponent')
    for row in rows:print(*row)
