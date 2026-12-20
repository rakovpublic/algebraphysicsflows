/-! Negative control 3 (Session 94): FALSE statement, must fail to check: a layer coded 3 gives label 3, not 2. -/
set_option maxRecDepth 200000

-- (1) invariant 2-planes of a holonomy type [(irrep dim, multiplicity)]: options and positive-dimensional families (Rule 107)
def opts : List (Nat × Nat) → Nat × Bool
  | [] => (0, false)
  | (d, m) :: rest =>
    let r := opts rest
    let own : Nat × Bool := if d == 2 then (1, m ≥ 2) else if d == 1 && m ≥ 2 then (1, m ≥ 3) else (0, false)
    let prs : Nat × Bool := if d == 1 then rest.foldl (fun acc t => if t.1 == 1 then (acc.1 + 1, acc.2 || m ≥ 2 || t.2 ≥ 2) else acc) (0, false) else (0, false)
    (r.1 + own.1 + prs.1, r.2 || own.2 || prs.2)
def cls (t : List (Nat × Nat)) : Nat := let o := opts t; if o.1 == 0 then 0 else if o.1 == 1 && !o.2 then 1 else 2
def holTypes : List (List (Nat × Nat)) := [[(1, 5)], [(1, 1), (1, 1), (1, 3)], [(1, 5)], [(1, 5)], [(1, 1), (1, 1), (1, 3)], [(1, 5)], [(1, 5)], [(1, 2), (3, 1)], [(1, 1), (1, 1), (1, 3)], [(1, 1), (1, 1), (1, 3)], [(1, 5)], [(1, 5)], [(1, 5)], [(1, 5)], [(1, 5)], [(1, 2), (3, 1)], [(1, 1), (4, 1)]]
def javaCls : List Nat := [2, 2, 2, 2, 2, 2, 2, 1, 2, 2, 2, 2, 2, 2, 2, 1, 0]
def gateLabel (c : List Nat) : Nat := let w := c.foldl max 0; if w == 3 then 3 else if w == 0 then 0 else if w == 1 then 1 else 2
def setAt (l : List Nat) (i v : Nat) : List Nat := l.set i v
def c3 (n : Nat) : Nat := n * (n - 1) * (n - 2) / 6
def z : List Nat := List.replicate 11 0
theorem wrong : gateLabel (setAt z 0 3) = 2 := by decide
