/-! Negative control (T6944): FALSE statement, must fail to check. The OP19 d = 3 equality count on TS89 is 38, not 39. -/
set_option maxRecDepth 200000
def grid : List Nat := [1, 2, 3, 4, 6, 9, 100]
def ms3 : List (List Nat) := (List.range 7).flatMap fun i => ((List.range 7).filter (· ≥ i)).flatMap fun j => ((List.range 7).filter (· ≥ j)).map fun k => [grid.getD i 0, grid.getD j 0, grid.getD k 0]
def ms4 : List (List Nat) := (List.range 7).flatMap fun i => ((List.range 7).filter (· ≥ i)).flatMap fun j => ((List.range 7).filter (· ≥ j)).flatMap fun k => ((List.range 7).filter (· ≥ k)).map fun m => [grid.getD i 0, grid.getD j 0, grid.getD k 0, grid.getD m 0]
def pred (l : List Nat) : Bool := let a := l.getD 0 0; let b := l.getD 1 0; let c := l.getD 2 0; b * b > a * c || (a == b && b == c)
theorem op19_wrong : (ms3.countP pred) = 39 := by decide
