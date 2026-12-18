-- Session 85 T5658 (formal-export-85 rows 5658). Checker-ready; NOT checked.
-- det Cartan(rank 5) = 4 (Bourbaki labels; D5 edges 1-2-3, 3-4, 3-5; E8 edges 1-3-4-5-6-7-8, 2-4)
-- det Cartan(rank 8) = 1 (Bourbaki labels; D5 edges 1-2-3, 3-4, 3-5; E8 edges 1-3-4-5-6-7-8, 2-4)
def cartanD5 : Matrix (Fin 5) (Fin 5) Int := !![2,-1,0,0,0; -1,2,-1,0,0; 0,-1,2,-1,-1; 0,0,-1,2,0; 0,0,-1,0,2]
theorem detD5 : cartanD5.det = 4 := by decide
def cartanE8 : Matrix (Fin 8) (Fin 8) Int := !![2,0,-1,0,0,0,0,0; 0,2,0,-1,0,0,0,0; -1,0,2,-1,0,0,0,0; 0,-1,-1,2,-1,0,0,0; 0,0,0,-1,2,-1,0,0; 0,0,0,0,-1,2,-1,0; 0,0,0,0,0,-1,2,-1; 0,0,0,0,0,0,-1,2]
theorem detE8 : cartanE8.det = 1 := by decide
