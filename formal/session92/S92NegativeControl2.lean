/-! Negative control (T6781): FALSE statement, must fail to check. The cluster histogram on TS89 d = 3 has 56 (not 57) simple-minimum boxes. -/
def grid : List Nat := [1, 2, 3, 4, 6, 9, 100]
def ms3 : List (List Nat) := (List.range 7).flatMap fun i => ((List.range 7).filter (· ≥ i)).flatMap fun j => ((List.range 7).filter (· ≥ j)).map fun k => [grid.getD i 0, grid.getD j 0, grid.getD k 0]
def multMin (l : List Nat) : Nat := l.countP fun x => x == l.foldl min 1000
theorem cluster_d3_wrong : (ms3.countP fun l => multMin l == 1) = 57 := by decide
