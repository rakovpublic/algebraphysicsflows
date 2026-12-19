/-! Negative control (T7013): FALSE statement, must fail to check. The per-generation Y^3 anomaly vanishes; claiming it equals 6 must fail. -/
def sect : List (Int × Int) := [(1, 0), (3, -4), (6, 1), (1, 6), (2, -3), (3, 2)]
theorem y3_wrong : (sect.map fun s => s.1 * s.2 * s.2 * s.2).foldl (· + ·) 0 = 6 := by decide
