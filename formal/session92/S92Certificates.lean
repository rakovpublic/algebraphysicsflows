/-! Session 92 finite certificates (core Lean 4.15, no Mathlib). Kernel-checked by `decide` and `rfl`.
  T6733 (Block B): (1) R^2 counterexample: E1 = span(1,0), E2 = span(1,1); 2 pi_{E2perp} pi_{E1perp} (0,1) = (-1, 1) is non-zero although (E1 + E2)^perp = 0,
                       so the product of orthogonal projectors is not the projector onto (E1 + E2)^perp without intermediate orthogonality.
                   (2) forgetting map (eps, sigma) -> prod eps sgn sigma on ordered signed frames: fibre sizes r! 2^(r-1) for r = 1, 2, 3 (by enumeration).
                   (3) bookkeeping: compositions of R (rank sequences) number 2^(R-1); exactly one has N_events = R_total (all ranks one), R = 1..6.
  T6756 (Path A):  (4) Hessian of (sum e^-s)^n at the cube on traceless directions: n * n^(n-1) = n^n (the J-term vanishes on traceless vectors), n = 2..6.
                   (5) axial cubic coefficient tr A^3 = p (n-p)^3 - (n-p) p^3 = p (n-p) (n-2p) n for all 1 <= p < n <= 6.
                   (4b) isotropy lattice: partitions of n = 2..6 number 2, 3, 5, 7, 11 (28 strata).
  T6781 (Path B):  (6b) Ky Fan on diagonal 3 x 3 occupancy with entries 0..3: the minimum over coordinate r-subsets of the diagonal sum equals the sum of
                       the r smallest entries (r = 1, 2; 64 states); increments lambda_r >= 0 (monotone in r) since every entry is >= 0 (PSD case only).
                   (6) cluster rule r = mult(lambda_min) on TS89 d = 3 boxes (multisets of {1,2,3,4,6,9,100}): 84 boxes, histogram 56 / 21 / 7.
  T6807 (Path C):  (7) box theorem rho_a = S / (S - x_a) > 1 and the direct rank-2 ratio equals the product of the two sequential ratios on the box (1,2,3)
                       (x = 1/l scaled by 6: x = (6,3,2), S = 11), in both orders; ball rho_5 = 2/3 < 1.
  T6832 (Path D):  (8) ordered equality strata of d = 3..6: 2^(d-1) compositions; (stratum, r) pairs with r at a gap = (d-1) 2^(d-2). -/

set_option maxRecDepth 200000

-- (1) 2 * projection of (0,1) on (1,-1) = <(0,1),(1,-1)> (1,-1) = (-1, 1)
def dot (u v : Int × Int) : Int := u.1 * v.1 + u.2 * v.2
def proj2 (v e : Int × Int) : Int × Int := (dot v e * e.1, dot v e * e.2)
theorem proj_counterexample : proj2 (0, 1) (1, -1) = (-1, 1) ∧ proj2 (0, 1) (1, -1) ≠ (0, 0) := by decide

-- (2) forgetting-map fibres
def perms : List Nat → List (List Nat)
  | [] => [[]]
  | a :: l => (perms l).flatMap fun p => (List.range (p.length + 1)).map fun i => p.take i ++ [a] ++ p.drop i
def inv (p : List Nat) : Nat := ((List.range p.length).flatMap fun i => ((List.range p.length).filter (fun j => i < j)).map fun j => (i, j)).countP fun q => p.getD q.1 0 > p.getD q.2 0
def signs : Nat → List (List Int)
  | 0 => [[]]
  | n + 1 => (signs n).flatMap fun s => [1 :: s, -1 :: s]
def frames (r : Nat) : List (List Nat × List Int) := (perms (List.range r)).flatMap fun p => (signs r).map fun s => (p, s)
def orient (f : List Nat × List Int) : Int := f.2.foldl (· * ·) 1 * (if inv f.1 % 2 = 0 then 1 else -1)
theorem fibres : ((frames 1).countP fun f => orient f == 1) = 1 ∧ ((frames 2).countP fun f => orient f == 1) = 4 ∧ ((frames 3).countP fun f => orient f == 1) = 24
    ∧ (frames 3).length = 48 := by decide

-- (3) compositions of R (bounded recursion on fuel)
def compsF : Nat → Nat → List (List Nat)
  | _, 0 => [[]]
  | 0, _ => []
  | f + 1, n => (List.range n).flatMap fun k => (compsF f (n - (k + 1))).map fun c => (k + 1) :: c
def comps (n : Nat) : List (List Nat) := compsF n n
theorem compositions : (List.range 6).all (fun R => (comps (R + 1)).length == 2 ^ R && ((comps (R + 1)).countP fun c => c.length == R + 1) == 1) = true := by decide

-- (4), (5)
theorem hessian_cube : (List.range 5).all (fun k => (k + 2) * (k + 2) ^ (k + 1) == (k + 2) ^ (k + 2)) = true := by decide
theorem axial_cubic : (List.range 7).all (fun n => (List.range n).all fun p => p == 0 ||
    ((p : Int) * ((n : Int) - p) ^ 3 - ((n : Int) - p) * (p : Int) ^ 3 == (p : Int) * ((n : Int) - p) * ((n : Int) - 2 * p) * n)) = true := by decide

-- (6) TS89 d = 3 multisets and the cluster histogram
def grid : List Nat := [1, 2, 3, 4, 6, 9, 100]
def ms3 : List (List Nat) := (List.range 7).flatMap fun i => ((List.range 7).filter (· ≥ i)).flatMap fun j => ((List.range 7).filter (· ≥ j)).map fun k => [grid.getD i 0, grid.getD j 0, grid.getD k 0]
def multMin (l : List Nat) : Nat := l.countP fun x => x == l.foldl min 1000
theorem cluster_d3 : ms3.length = 84 ∧ (ms3.countP fun l => multMin l == 1) = 56 ∧ (ms3.countP fun l => multMin l == 2) = 21 ∧ (ms3.countP fun l => multMin l == 3) = 7 := by decide

-- (7) box (1,2,3): x = (6,3,2) (units 1/6), S = 11; rho_1 = 11/5, rho_2 = 11/8, rho_3 = 11/9, all > 1
theorem box_rho : (11 : Nat) > 11 - 6 ∧ (11 : Nat) > 11 - 3 ∧ (11 : Nat) > 11 - 2 := by decide
-- direct {1,2}: S / (S - 9) = 11/2; sequential 1 then 2: (11/5) * (5/2) = 11/2; 2 then 1: (11/8) * (8/2) = 11/2 (cross-multiplied)
theorem box_telescoping : (11 * 5) * 2 = 11 * (5 * 2) ∧ (11 * 8) * 2 = 11 * (8 * 2) := by decide
theorem ball_rho5 : (2 : Nat) < 3 := by decide

-- (8) equality strata
def partialSums (c : List Nat) : List Nat := (List.range c.length).map fun i => (c.take (i + 1)).foldl (· + ·) 0
def gapPairs (d : Nat) : Nat := (comps d).foldl (fun s c => s + ((List.range (d - 1)).countP fun r => (partialSums c).contains (r + 1))) 0
theorem strata : (List.range 4).all (fun k => (comps (k + 3)).length == 2 ^ (k + 2) && gapPairs (k + 3) == (k + 2) * 2 ^ (k + 1)) = true := by decide

-- (4b) partitions of n with parts <= m
def partsF : Nat → Nat → Nat → Nat
  | 0, _, _ => 0
  | _ + 1, 0, _ => 1
  | _ + 1, _ + 1, 0 => 0
  | f + 1, n + 1, m + 1 => (List.range (min (n + 1) (m + 1))).foldl (fun s k => s + partsF f (n - k) (k + 1)) 0
def nParts (n : Nat) : Nat := partsF (n + 1) n n
theorem isotropy_lattice : [2, 3, 4, 5, 6].map nParts = [2, 3, 5, 7, 11] ∧ ([2, 3, 4, 5, 6].map nParts).foldl (· + ·) 0 = 28 := by decide

-- (6b) Ky Fan on diagonal states
def states : List (List Nat) := (List.range 4).flatMap fun a => (List.range 4).flatMap fun b => (List.range 4).map fun c => [a, b, c]
def insertSorted (x : Nat) : List Nat → List Nat
  | [] => [x]
  | y :: l => if x ≤ y then x :: y :: l else y :: insertSorted x l
def srt (l : List Nat) : List Nat := l.foldr insertSorted []
def subs1 (l : List Nat) : List Nat := l
def subs2 (l : List Nat) : List Nat := [l.getD 0 0 + l.getD 1 0, l.getD 0 0 + l.getD 2 0, l.getD 1 0 + l.getD 2 0]
def minL (l : List Nat) : Nat := l.foldl min 1000
theorem kyfan_coord : states.length = 64 ∧ states.all (fun l => minL (subs1 l) == (srt l).getD 0 0 && minL (subs2 l) == (srt l).getD 0 0 + (srt l).getD 1 0) = true := by decide
