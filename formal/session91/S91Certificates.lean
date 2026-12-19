/-! Session 91 finite certificates (core Lean 4.15, no Mathlib). Kernel-checked by `decide`, `rfl` and structural induction.
  T6568: (1) finite barycentric lemma: on finitely supported measures (lists of weighted atoms), any update that is additive over atoms (AFFINE_MAP on the
             finite core) and sends a weighted Dirac atom at x to the atom at F x (DIRAC_COMPATIBLE) equals the pushforward F_#. The weak* extension to all
             finite positive Radon measures is NOT formalised here (needs measure theory / Mathlib).
         (2) affinity countermodel arithmetic: Var((delta_0 + delta_1)/2) = 1/4 and mean U = (3/4)(1/2) = 3/8 != 1/2.
  T6598: (3) star stabiliser profiles: S3 on {0,1,2} fixing 3, 4 has order 6, 4 orbits on the 10 line pairs and 2 fixed lines; S4 fixing 4 has order 24, 2 orbits, 1 fixed line.
  T6637: (4) Fock triangle element 1 + [[0,-1],[1,0]] + 1 + 1: prod eps = -1 and sgn pi = -1, so it lies in the twisted index-2 subgroup {prod eps = sgn pi}
             of W(B5) and not in the standard W(D5) {prod eps = 1}; trace 3.
         (5) Euler count b1 = E - V + C = 65 for (V, E, C) = (81, 129, 17).
  T6662: (6) Weyl dimensions of (k,k,0,0,0) for GL5: 1, 10, 50, 175 (k = 0..3); Betti numbers of Gr_C(2,5) = partitions in a 2 x 3 box by size: 1,1,2,2,2,1,1. -/

set_option maxRecDepth 200000

-- (1) finite barycentric lemma
def push {α β : Type} (f : α → β) (l : List (Nat × α)) : List (Nat × β) := l.map (fun p => (p.1, f p.2))

theorem barycentric_finite {α β : Type} (f : α → β) (U : List (Nat × α) → List (Nat × β))
    (hnil : U [] = []) (haff : ∀ a l, U (a :: l) = U [a] ++ U l) (hdirac : ∀ w x, U [(w, x)] = [(w, f x)]) :
    ∀ l, U l = push f l
  | [] => by rw [hnil]; rfl
  | (w, x) :: l => by
      rw [haff, hdirac, barycentric_finite f U hnil haff hdirac l]; rfl

-- (2) affinity countermodel (fractions over the common denominator 8)
-- E[x^2] = 1/2, (E x)^2 = 1/4
theorem var_scaled : (2 : Int) * (0 * 0 + 1 * 1) - (0 + 1) * (0 + 1) = 1 := by decide               -- 4 Var = 1
theorem mean_countermodel : (4 - 1 : Int) * 1 = 3 ∧ (3 : Int) ≠ 4 := by decide                         -- 8 * meanU = (1 - 1/4) * 1/2 * 8 = 3, 8 * 1/2 = 4

-- (3) star stabiliser profiles in S5
def perms : List Nat → List (List Nat)
  | [] => [[]]
  | a :: l => (perms l).flatMap fun p => (List.range (p.length + 1)).map fun i => p.take i ++ [a] ++ p.drop i
def S3fix : List (List Nat) := (perms [0, 1, 2]).map fun p => p ++ [3, 4]
def S4fix : List (List Nat) := (perms [0, 1, 2, 3]).map fun p => p ++ [4]
def pairs : List (Nat × Nat) := (List.range 5).flatMap fun a => ((List.range 5).filter (fun b => a < b)).map fun b => (a, b)
def img (g : List Nat) (p : Nat × Nat) : Nat × Nat := let a := g.getD p.1 9; let b := g.getD p.2 9; if a < b then (a, b) else (b, a)
def orbitRep (G : List (List Nat)) (p : Nat × Nat) : Nat × Nat :=
  (G.map fun g => img g p).foldl (fun m q => if q.1 * 5 + q.2 < m.1 * 5 + m.2 then q else m) p
def nOrbits (G : List (List Nat)) : Nat := (pairs.filter fun p => orbitRep G p == p).length
def nFixed (G : List (List Nat)) : Nat := ((List.range 5).filter fun i => G.all fun g => g.getD i 9 == i).length
theorem pi_CXPL : S3fix.length = 6 ∧ nOrbits S3fix = 4 ∧ nFixed S3fix = 2 := by decide
theorem pi_PENCIL : S4fix.length = 24 ∧ nOrbits S4fix = 2 ∧ nFixed S4fix = 1 := by decide

-- (4) Fock triangle element (columns: image index and sign)
def triPerm : List Nat := [0, 2, 1, 3, 4]
def triSign : List Int := [1, 1, -1, 1, 1]
def inversions (p : List Nat) : Nat := (pairs.filter fun q => p.getD q.1 0 > p.getD q.2 0).length
def chi1 : Int := triSign.foldl (· * ·) 1
def sgnPi : Int := if inversions triPerm % 2 = 0 then 1 else -1
def trace : Int := ((List.range 5).filter fun j => triPerm.getD j 9 == j).foldl (fun s j => s + triSign.getD j 0) 0
theorem fock_twisted : chi1 = -1 ∧ sgnPi = -1 ∧ chi1 = sgnPi ∧ chi1 ≠ 1 ∧ trace = 3 := by decide

-- (5) Euler count
theorem b1_edge_graph : (129 : Int) - 81 + 17 = 65 := by decide

-- (6) Weyl dimension of (k,k,0,0,0) and Betti numbers of Gr_C(2,5)
def wnum (k : Int) : Int :=
  let l : List Int := [k, k, 0, 0, 0]
  (pairs.map fun q => l.getD q.1 0 - l.getD q.2 0 + (q.2 : Int) - (q.1 : Int)).foldl (· * ·) 1
def wden : Int := (pairs.map fun q => (q.2 : Int) - (q.1 : Int)).foldl (· * ·) 1
theorem bott_dims : wnum 0 = wden * 1 ∧ wnum 1 = wden * 10 ∧ wnum 2 = wden * 50 ∧ wnum 3 = wden * 175 := by decide
def boxCount (n : Nat) : Nat := ((List.range 4).flatMap fun a => ((List.range 4).filter fun b => a ≤ b).map fun b => a + b).count n
theorem betti_Gr25 : (List.range 7).map boxCount = [1, 1, 2, 2, 2, 1, 1] := by decide
