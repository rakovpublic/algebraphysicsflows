/-! Negative control (T6637, T6687): FALSE statement, must fail to check. The Fock triangle element is NOT in the standard W(D5) (prod eps = 1). -/
def triSign : List Int := [1, 1, -1, 1, 1]
theorem fock_standard_wrong : triSign.foldl (· * ·) 1 = 1 := by decide
