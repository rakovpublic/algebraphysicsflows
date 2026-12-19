/-! Negative control (T6733): FALSE statement, must fail to check. Without intermediate orthogonality the product of projectors is not the projector onto (E1 + E2)^perp = 0. -/
def dot (u v : Int × Int) : Int := u.1 * v.1 + u.2 * v.2
def proj2 (v e : Int × Int) : Int × Int := (dot v e * e.1, dot v e * e.2)
theorem proj_product_is_zero_wrong : proj2 (0, 1) (1, -1) = (0, 0) := by decide
