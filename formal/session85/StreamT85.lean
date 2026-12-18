-- Session 85 T5659 (formal-export-85 rows 5659). Checker-ready; NOT checked.
example : (1:ℚ)/2 + 1/2 + 1/2 = 3/2 := by norm_num
example : (1:ℚ)/1 + 1/4 + 1/4 = 3/2 := by norm_num
example : (1:ℚ)/1 + 1/3 + 1/6 = 3/2 := by norm_num
example : (1:ℚ)/3/2 + 1/3/2 + 1/6 = 3/2 := by norm_num
example : (1:ℕ) * (1 + 1) / 2 - 1 = 0 := by decide
example : (2:ℕ) * (2 + 1) / 2 - 1 = 2 := by decide
example : (3:ℕ) * (3 + 1) / 2 - 1 = 5 := by decide
example : (4:ℕ) * (4 + 1) / 2 - 1 = 9 := by decide
example : (5:ℕ) * (5 + 1) / 2 - 1 = 14 := by decide
example : (6:ℕ) * (6 + 1) / 2 - 1 = 20 := by decide
-- d = 3 box criterion: I2^2(fold a) = 4 (l_i + l_j)^2 / (l_i l_j); argmin mask bit a (0 = fold l1, 2 = fold l3)
def f (x y : ℚ) : ℚ := 4 * (x + y)^2 / (x * y)
-- (1,1,1): sign(l2^2 - l1 l3) = 0, argmin mask 7
-- (1,1,2): sign(l2^2 - l1 l3) = -1, argmin mask 4
-- (1,1,3): sign(l2^2 - l1 l3) = -1, argmin mask 4
-- (1,1,4): sign(l2^2 - l1 l3) = -1, argmin mask 4
-- (1,2,2): sign(l2^2 - l1 l3) = 1, argmin mask 1
-- (1,2,3): sign(l2^2 - l1 l3) = 1, argmin mask 1
-- (1,2,4): sign(l2^2 - l1 l3) = 0, argmin mask 5
-- (1,3,3): sign(l2^2 - l1 l3) = 1, argmin mask 1
-- (1,3,4): sign(l2^2 - l1 l3) = 1, argmin mask 1
-- (1,4,4): sign(l2^2 - l1 l3) = 1, argmin mask 1
-- (2,2,2): sign(l2^2 - l1 l3) = 0, argmin mask 7
-- (2,2,3): sign(l2^2 - l1 l3) = -1, argmin mask 4
-- (2,2,4): sign(l2^2 - l1 l3) = -1, argmin mask 4
-- (2,3,3): sign(l2^2 - l1 l3) = 1, argmin mask 1
-- (2,3,4): sign(l2^2 - l1 l3) = 1, argmin mask 1
-- (2,4,4): sign(l2^2 - l1 l3) = 1, argmin mask 1
-- (3,3,3): sign(l2^2 - l1 l3) = 0, argmin mask 7
-- (3,3,4): sign(l2^2 - l1 l3) = -1, argmin mask 4
-- (3,4,4): sign(l2^2 - l1 l3) = 1, argmin mask 1
-- (4,4,4): sign(l2^2 - l1 l3) = 0, argmin mask 7
