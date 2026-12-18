-- Session 85 T5657 (generated from CCDRFinitePath.formal-export-85 row 5657). Checker-ready; NOT checked (Lean 4 unavailable, T5655).
-- Statement: for a, b in {-1,0,1}^5 the Pluecker coordinates p_ij = a_i b_j - a_j b_i satisfy p01 p23 - p02 p13 + p03 p12 = 0.
def grid : List Int := [-1, 0, 1]
def pl (a b : Fin 5 → Int) : Int :=
  let p := fun i j => a i * b j - a j * b i
  p 0 1 * p 2 3 - p 0 2 * p 1 3 + p 0 3 * p 1 2
theorem pluecker_decomposable (a b : Fin 5 → Int) : pl a b = 0 := by
  simp [pl]; ring
-- Java census: 59049 pairs, 0 failures.
