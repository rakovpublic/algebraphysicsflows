/-! Negative control (T6516): the stabiliser of an ordered 2-history in S_5 does not have order 12. -/
def perms : List Nat → List (List Nat)
  | [] => [[]]
  | a :: l => (perms l).flatMap fun p => (List.range (p.length + 1)).map fun i => p.take i ++ [a] ++ p.drop i
def perms5 : List (List Nat) := perms [0, 1, 2, 3, 4]
theorem aut_wrong : (perms5.filter fun p => p.getD 0 9 = 0 ∧ p.getD 1 9 = 1).length = 12 := by decide
