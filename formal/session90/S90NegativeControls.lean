/-! Negative controls (T6516): every statement here is FALSE and the file must fail to check. -/
def polyMul (p q : List Nat) : List Nat :=
  (List.range (p.length + q.length - 1)).map fun k =>
    (List.range (k + 1)).foldl (fun s i => s + (p.getD i 0) * (q.getD (k - i) 0)) 0
def oneXk (k : Nat) : List Nat := (List.range (k + 1)).map fun i => if i = 0 ∨ i = k then 1 else 0
-- the S89 rendering error (degrees printed as Betti numbers)
theorem betti_wrong : polyMul (polyMul (polyMul (oneXk 1) (oneXk 2)) (oneXk 3)) (oneXk 4) = [0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10] := by decide
