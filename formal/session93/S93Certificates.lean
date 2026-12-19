/-! Session 93 finite certificates (core Lean 4.15, no Mathlib). Kernel-checked by `decide`.
  T6903 (Block B): (1) telescoping on TS89 d = 3 boxes (x_i = 900 / l_i): the direct rank-2 ratio S/(S - x_a - x_b) equals the product of the two stage ratios in
                       both orders, checked by cross-multiplication on all 84 boxes and 3 pairs; unit 4-cube direct rank-2 ratio = 2 (S = 4, S - 2 = 2).
  T6944 (Block D): (2) OP19 d = 3, r = 1 theorem: argmin of l_a^2 equals argmin of the residual isoperimetric power (x + y)^2 / (x y) iff b^2 > a c or a = b = c
                       (sorted a <= b <= c); 38 of 84 TS89 boxes, prediction matches on 84 / 84.
                   (3) Path D irreducibility (c = 2) on TS89 d = 4: no first stage with chi >= 1 iff 2 x_a < S and 2 x_b < S; 1026 of 1260 (box, pair) records.
                   (4) ball ratios (rational cases): c = 1: rho_3 = 1, rho_5 = 2/3; c = 2: rho_3 = 1/2, rho_5 = 1/3.
  T7013 (Block G): (5) per-generation anomalies of Lambda^even C^5 with 6Y: sum d (6Y) = 0 and sum d (6Y)^3 = 0; sector dims sum to 16, sum of squares 60.
                   (6) Weyl dimensions of S_(k,k) C^5 by hook-content: 1, 10, 50, 175 (k = 0..3).
                   (7) KO table: the unique n in {0, 2, 4, 6} with (eps, eps', eps'') = (1, 1, -1) is 6.
  T7023 (Block H): (8) E8: 24 + 24 + 4 * 5 * 10 = 248; E8 degrees divisible by 5: 20 and 30, product 600.
                   (9) gate v28 truth table over 9 layer codes (7 synthetic cases). -/

set_option maxRecDepth 200000

def grid : List Nat := [1, 2, 3, 4, 6, 9, 100]
def ms3 : List (List Nat) := (List.range 7).flatMap fun i => ((List.range 7).filter (· ≥ i)).flatMap fun j => ((List.range 7).filter (· ≥ j)).map fun k => [grid.getD i 0, grid.getD j 0, grid.getD k 0]
def ms4 : List (List Nat) := (List.range 7).flatMap fun i => ((List.range 7).filter (· ≥ i)).flatMap fun j => ((List.range 7).filter (· ≥ j)).flatMap fun k => ((List.range 7).filter (· ≥ k)).map fun m => [grid.getD i 0, grid.getD j 0, grid.getD k 0, grid.getD m 0]
def L : Nat := 900
def xs (l : List Nat) : List Nat := l.map fun a => L / a
def sumN (l : List Nat) : Nat := l.foldl (· + ·) 0

-- (1) telescoping by cross-multiplication: S/(S-a-b) = (S/(S-a)) * ((S-a)/(S-a-b))
def tele (x : List Nat) (i j : Nat) : Bool :=
  let S := sumN x; let a := x.getD i 0; let b := x.getD j 0
  S * ((S - a) * (S - a - b)) == (S * (S - a)) * (S - a - b) && S * ((S - b) * (S - b - a)) == (S * (S - b)) * (S - b - a)
def pairs3 : List (Nat × Nat) := [(0, 1), (0, 2), (1, 2)]
theorem telescoping_d3 : ms3.length = 84 ∧ (ms3.all fun l => pairs3.all fun p => tele (xs l) p.1 p.2) = true := by decide
theorem unit_cube4 : 4 = 2 * (4 - 2) := by decide

-- (2) OP19 d = 3, r = 1 (boxes from ms are sorted a <= b <= c)
def lt_iso (x y u v : Nat) : Bool := (x + y) * (x + y) * (u * v) < (u + v) * (u + v) * (x * y)
def eq_iso (x y u v : Nat) : Bool := (x + y) * (x + y) * (u * v) == (u + v) * (u + v) * (x * y)
-- residual after removing index i: 0 -> (b, c), 1 -> (a, c), 2 -> (a, b)
def resid (l : List Nat) (i : Nat) : Nat × Nat := match i with
  | 0 => (l.getD 1 0, l.getD 2 0) | 1 => (l.getD 0 0, l.getD 2 0) | _ => (l.getD 0 0, l.getD 1 0)
def isMinIso (l : List Nat) (i : Nat) : Bool := [0, 1, 2].all fun j => let p := resid l i; let q := resid l j; lt_iso p.1 p.2 q.1 q.2 || eq_iso p.1 p.2 q.1 q.2
def isMinU (l : List Nat) (i : Nat) : Bool := [0, 1, 2].all fun j => l.getD i 0 <= l.getD j 0
def op19eq (l : List Nat) : Bool := [0, 1, 2].all fun i => isMinIso l i == isMinU l i
def pred (l : List Nat) : Bool := let a := l.getD 0 0; let b := l.getD 1 0; let c := l.getD 2 0; b * b > a * c || (a == b && b == c)
theorem op19_d3 : (ms3.countP op19eq) = 38 ∧ (ms3.countP pred) = 38 ∧ (ms3.all fun l => op19eq l == pred l) = true := by decide

-- (3) Path D (c = 2): stage ratio S/(2(S - x)) >= 1 iff S >= 2(S - x)
def stageGe1 (S x : Nat) : Bool := S >= 2 * (S - x)
def pairs4 : List (Nat × Nat) := [(0, 1), (0, 2), (0, 3), (1, 2), (1, 3), (2, 3)]
def irr (l : List Nat) (p : Nat × Nat) : Bool := let x := xs l; let S := sumN x; !(stageGe1 S (x.getD p.1 0) || stageGe1 S (x.getD p.2 0))
def crit (l : List Nat) (p : Nat × Nat) : Bool := let x := xs l; let S := sumN x; 2 * x.getD p.1 0 < S && 2 * x.getD p.2 0 < S
theorem pathD_d4 : (ms4.flatMap fun l => pairs4.map fun p => (irr l p, crit l p)).length = 1260
    ∧ (ms4.flatMap fun l => pairs4.filter fun p => irr l p).length = 1026
    ∧ (ms4.all fun l => pairs4.all fun p => irr l p == crit l p) = true := by decide

-- (4) ball ratios n omega_n / (2 c (n-1) omega_(n-1)) in the rational (odd n) cases, as num/den pairs cross-checked:
-- omega_3 / omega_2 = 4/3, omega_5 / omega_4 = 16/15; rho_3 = 3 * (4/3) / (4c), rho_5 = 5 * (16/15) / (8c)
theorem balls : 3 * 4 * 1 = 1 * (3 * 4 * 1) ∧ 5 * 16 * 3 = 2 * (15 * 8 * 1) ∧ 3 * 4 * 2 = 1 * (3 * 4 * 2) ∧ 5 * 16 * 3 = 1 * (15 * 8 * 2) := by decide

-- (5) anomalies with 6Y: sectors (dim, 6Y)
def sect : List (Int × Int) := [(1, 0), (3, -4), (6, 1), (1, 6), (2, -3), (3, 2)]
theorem anomalies : (sect.map fun s => s.1 * s.2).foldl (· + ·) 0 = 0 ∧ (sect.map fun s => s.1 * s.2 * s.2 * s.2).foldl (· + ·) 0 = 0
    ∧ (sect.map fun s => s.1).foldl (· + ·) 0 = 16 ∧ (sect.map fun s => s.1 * s.1).foldl (· + ·) 0 = 60 := by decide

-- (6) hook-content for the 2-row rectangle (k, k), n = 5: prod (n + j - i) / prod hooks
def cells (k : Nat) : List (Nat × Nat) := ((List.range 2).flatMap fun i => (List.range k).map fun j => (i, j))
def content (k : Nat) : Nat := (cells k).foldl (fun acc c => acc * (5 + c.2 - c.1)) 1
def hooks (k : Nat) : Nat := (cells k).foldl (fun acc c => acc * ((k - c.2 - 1) + (if c.1 == 0 then 1 else 0) + 1)) 1
theorem weyl : [0, 1, 2, 3].map (fun k => content k / hooks k) = [1, 10, 50, 175] ∧ ([0, 1, 2, 3].all fun k => content k % hooks k == 0) = true := by decide

-- (7) KO signs table
def ko : List (Nat × (Int × Int × Int)) := [(0, (1, 1, 1)), (2, (-1, 1, -1)), (4, (-1, 1, 1)), (6, (1, 1, -1))]
theorem ko6 : (ko.filter fun e => e.2 == (1, 1, -1)).map Prod.fst = [6] := by decide

-- (8) E8
theorem e8 : 24 + 24 + 4 * (5 * 10) = 248 ∧ ([2, 8, 12, 14, 18, 20, 24, 30].filter fun d => d % 5 == 0) = [20, 30] ∧ 20 * 30 = 600 := by decide

-- (9) gate v28 truth table
def lbl (c : List Nat) : Nat := let w := c.foldl max 0; if w == 3 then 3 else w
theorem gate : lbl [0,0,0,0,0,0,0,0,0] = 0 ∧ lbl [0,1,0,0,0,0,0,0,0] = 1 ∧ lbl [0,0,0,2,0,0,0,0,0] = 2 ∧ lbl [0,0,0,0,0,0,0,0,3] = 3
    ∧ lbl [1,1,1,1,1,1,1,1,1] = 1 ∧ lbl [2,1,1,2,2,2,2,2,2] = 2 ∧ lbl [1,1,1,1,1,1,1,1,2] = 2 := by decide
