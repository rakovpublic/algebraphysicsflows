/-! Session 90 finite certificates (core Lean 4.15, no Mathlib). Each statement is a finite computation checked by the kernel (`decide` / `rfl`).
  T6515: (1) Betti numbers of the S+ dot orbit = coefficients of (1+x)(1+x^2)(1+x^3)(1+x^4);
         (2) flag lemma on an integer witness: eigenvectors of M are fixed by the compression to their orthogonal complements;
         (3) intertwiner T = sigma o j over Gaussian integers: T A = conj(A) T for the three su(2) generators, T*conj(T) = -1 (charge / sign);
         (4) groupoid: ordered 2-histories in 5 axes have stabiliser of order 6 (|Aut| = 6, cardinality 1/6);
         (5) edge graph Euler count: b1 = E - V + C = 65 for (V, E, C) = (81, 129, 17). -/

def polyMul (p q : List Nat) : List Nat :=
  (List.range (p.length + q.length - 1)).map fun k =>
    (List.range (k + 1)).foldl (fun s i => s + (p.getD i 0) * (q.getD (k - i) 0)) 0

def oneXk (k : Nat) : List Nat := (List.range (k + 1)).map fun i => if i = 0 ∨ i = k then 1 else 0

theorem betti_OG510 :
    polyMul (polyMul (polyMul (oneXk 1) (oneXk 2)) (oneXk 3)) (oneXk 4) = [1, 1, 1, 2, 2, 2, 2, 2, 1, 1, 1] := by decide

theorem betti_sum : ([1, 1, 1, 2, 2, 2, 2, 2, 1, 1, 1] : List Nat).foldl (· + ·) 0 = 16 := by decide

-- (2) M = sum_i v_i v_i^T with orthogonal v1 = (1,1,0), v2 = (1,-1,1), v3 = (1,-1,-2): eigenvalues 2 < 3 < 6 (simple), so E_{<=1} = <v1>, E_{<=2} = <v1, v2>;
--     the tie witness Mt = 3 v1 v1^T + 2 v2 v2^T + v3 v3^T has eigenvalue 6 on v1 and v2 and 6 on v3 (one 3-fold tie): the flag is undefined there (SPECTRAL_TIE)
def M3 : List (List Int) := [[3, -1, -1], [-1, 3, 1], [-1, 1, 5]]
def Mt : List (List Int) := [[6, 0, 0], [0, 6, 0], [0, 0, 6]]
def mv (m : List (List Int)) (v : List Int) : List Int := m.map fun r => (List.zipWith (· * ·) r v).foldl (· + ·) 0
def dot (u v : List Int) : Int := (List.zipWith (· * ·) u v).foldl (· + ·) 0
theorem eig1 : mv M3 [1, 1, 0] = [2, 2, 0] := by decide
theorem eig2 : mv M3 [1, -1, 1] = [3, -3, 3] := by decide
theorem eig3 : mv M3 [1, -1, -2] = [6, -6, -12] := by decide
theorem orth : dot [1, 1, 0] [1, -1, 1] = 0 ∧ dot [1, 1, 0] [1, -1, -2] = 0 ∧ dot [1, -1, 1] [1, -1, -2] = 0 := by decide
theorem tie_witness : mv Mt [1, 1, 0] = [6, 6, 0] ∧ mv Mt [1, -1, 1] = [6, -6, 6] ∧ mv Mt [1, -1, -2] = [6, -6, -12] := by decide

-- (3) Gaussian integers as pairs
structure GI where (re im : Int) deriving DecidableEq
def gmul (a b : GI) : GI := ⟨a.re * b.re - a.im * b.im, a.re * b.im + a.im * b.re⟩
def gadd (a b : GI) : GI := ⟨a.re + b.re, a.im + b.im⟩
def gconj (a : GI) : GI := ⟨a.re, -a.im⟩
abbrev Mat := GI × GI × GI × GI   -- (a, b, c, d) = [[a, b], [c, d]]
def mmul (x y : Mat) : Mat :=
  let (a, b, c, d) := x; let (e, f, g, h) := y
  (gadd (gmul a e) (gmul b g), gadd (gmul a f) (gmul b h), gadd (gmul c e) (gmul d g), gadd (gmul c f) (gmul d h))
def mconj (x : Mat) : Mat := let (a, b, c, d) := x; (gconj a, gconj b, gconj c, gconj d)
def z : GI := ⟨0, 0⟩
def o : GI := ⟨1, 0⟩
def mo : GI := ⟨-1, 0⟩
def i' : GI := ⟨0, 1⟩
def mi : GI := ⟨0, -1⟩
def T : Mat := (z, mo, o, z)
def A1 : Mat := (i', z, z, mi)
def A2 : Mat := (z, o, mo, z)
def A3 : Mat := (z, i', i', z)
theorem T_intertwines : mmul T A1 = mmul (mconj A1) T ∧ mmul T A2 = mmul (mconj A2) T ∧ mmul T A3 = mmul (mconj A3) T := by decide
theorem T_sign : mmul (mconj T) T = (mo, z, z, mo) := by decide

-- (4) stabiliser of an ordered 2-history (0, 1) in S_5
def perms : List Nat → List (List Nat)
  | [] => [[]]
  | a :: l => (perms l).flatMap fun p => (List.range (p.length + 1)).map fun i => p.take i ++ [a] ++ p.drop i
def perms5 : List (List Nat) := perms [0, 1, 2, 3, 4]
theorem aut_ordered_d5k2 : (perms5.filter fun p => p.getD 0 9 = 0 ∧ p.getD 1 9 = 1).length = 6 := by decide
theorem aut_unordered_d5k2 : (perms5.filter fun p => (p.getD 0 9 = 0 ∧ p.getD 1 9 = 1) ∨ (p.getD 0 9 = 1 ∧ p.getD 1 9 = 0)).length = 12 := by decide

-- (5) Euler count of the edge graph
theorem b1_edge_graph : (129 : Int) - 81 + 17 = 65 := by decide
