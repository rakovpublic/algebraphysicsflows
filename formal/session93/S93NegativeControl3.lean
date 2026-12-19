/-! Negative control (T7023): FALSE statement, must fail to check. A single CONDITIONAL layer cannot yield the DERIVED label (code 0). -/
def lbl (c : List Nat) : Nat := let w := c.foldl max 0; if w == 3 then 3 else w
theorem gate_wrong : lbl [0,1,0,0,0,0,0,0,0] = 0 := by decide
