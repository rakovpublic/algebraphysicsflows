/-! Negative control 1 (Session 95): FALSE statement, must fail to check: the unique-plane count is 2, not 3 (multiplicity one is not uniqueness). -/
set_option maxRecDepth 400000

-- (1) Rule 128: invariant k-planes of A = ⊕ M_{n_i} on ⊕ C^{n_i} ⊗ C^{m_i} are ⊕ C^{n_i} ⊗ W_i, Σ n_i dim W_i = k; component dim Σ d_i (m_i - d_i).
-- comps t k = list of component dimensions over all admissible dimension vectors d
def comps : List (Nat × Nat) → Nat → List Nat
  | [], k => if k == 0 then [0] else []
  | (n, m) :: rest, k => (List.range (m + 1)).foldr (fun d acc => (if n * d ≤ k then (comps rest (k - n * d)).map (· + d * (m - d)) else []) ++ acc) []
def variety (t : List (Nat × Nat)) : List Int :=
  let c := comps t 2
  [(c.length : Int), if c.isEmpty then -1 else ((c.foldl max 0 : Nat) : Int), if c == [0] then 1 else 0]
def wtypes : List (List (Nat × Nat)) := [[(1, 5)], [(1, 3), (1, 1), (1, 1)], [(1, 5)], [(1, 5)], [(1, 3), (1, 1), (1, 1)], [(1, 5)], [(1, 5)], [(3, 1), (1, 2)], [(1, 3), (1, 1), (1, 1)], [(1, 3), (1, 1), (1, 1)], [(1, 5)], [(1, 5)], [(1, 5)], [(1, 5)], [(1, 5)], [(3, 1), (1, 2)], [(4, 1), (1, 1)]]
def javaVar : List (List Int) := [[1, 6, 0], [4, 2, 0], [1, 6, 0], [1, 6, 0], [4, 2, 0], [1, 6, 0], [1, 6, 0], [1, 0, 1], [4, 2, 0], [4, 2, 0], [1, 6, 0], [1, 6, 0], [1, 6, 0], [1, 6, 0], [1, 6, 0], [1, 0, 1], [0, -1, 0]]
def gateLabel (c : List Nat) : Nat := let w := c.foldl max 0; if w == 3 then 3 else if w == 0 then 0 else if w == 1 then 1 else 2
def setAt (l : List Nat) (i v : Nat) : List Nat := l.set i v
def hilb (d : Nat) : Nat := (d + 1) * (d + 2) * (d + 2) * (d + 3) * (d + 3) * (d + 4) / 144
def codim (n r : Nat) : Nat := n * (n + 1) / 2 - (r * (n - r) + 1 + (n - r) * (n - r + 1) / 2)
theorem wrong : (javaVar.filter (fun v => v.get! 2 == 1)).length = 3 := by decide
