/-! Negative control (T6662, T6687): FALSE statement, must fail to check. chi(Gr_C(2,5), O(1)) = dim Lambda^2 C^5 is 10, not 3 (no family count from the index). -/
def pairs : List (Nat × Nat) := (List.range 5).flatMap fun a => ((List.range 5).filter (fun b => a < b)).map fun b => (a, b)
def wnum (k : Int) : Int :=
  let l : List Int := [k, k, 0, 0, 0]
  (pairs.map fun q => l.getD q.1 0 - l.getD q.2 0 + (q.2 : Int) - (q.1 : Int)).foldl (· * ·) 1
def wden : Int := (pairs.map fun q => (q.2 : Int) - (q.1 : Int)).foldl (· * ·) 1
theorem three_families_wrong : wnum 1 = wden * 3 := by decide
