# LOCAL SM on an oriented A1 edge (Session 89, T6206–T6230)

Status: **LOCAL_SM_DERIVED_OVER[B89_scoped+oriented-edge]**. Lie-type naming is MODULO[Cartan–Killing]; every other statement is a finite certificate over the 258 oriented A1 edges of the U86-BLD complexes (129 unordered edges).

## Centre and cuts
dim l_c = 13 = 11 (derived) + 2 (centre), on 258/258 oriented edges. The central functionals are a·X_x + b·X_y. The endpoint cuts are [1:−5] and [5:−1]; the three candidate constructions agree on 258/258 (rows 6208).

| candidate | a | b | disagreements |
|---|---|---|---|
| 0 | 1 | -5 | 0 |
| 1 | 5 | -1 | 0 |
| 2 | 1 | -5 | 0 |
| 3 | 5 | -1 | 0 |
| 4 | 1 | -5 | 0 |
| 5 | 5 | -1 | 0 |

Reversal-invariant cuts: [1:1] gives 4 distinct charges, [1:−1] gives 3. Neither is the SM hypercharge, so **no unoriented SM cut exists**. The SM cut needs an orientation (ORIENTED_BY[endpoint choice]).

## Reversal and assignments
The reversal element exchanges L_x and L_y. 2 joint cells keep their charge under reversal and 4 change it.

STANDARD_ASSIGNMENT (orientation 0) and FLIPPED_ASSIGNMENT (orientation 1). These are descriptive labels, not adopted target labels. Columns: cell (i,j), dim, 6Y.

| orientation | cell | dim | 6Y |
|---|---|---|---|
| 0 | (0,1) | 1 | 0 |
| 0 | (1,0) | 1 | 6 |
| 0 | (1,1) | 6 | 1 |
| 0 | (1,2) | 3 | -4 |
| 0 | (2,1) | 3 | 2 |
| 0 | (2,2) | 2 | -3 |
| 1 | (0,1) | 1 | 6 |
| 1 | (1,0) | 1 | 0 |
| 1 | (1,1) | 6 | 1 |
| 1 | (1,2) | 3 | 2 |
| 1 | (2,1) | 3 | -4 |
| 1 | (2,2) | 2 | -3 |

The two assignments put different charges on the same physical cells, so the charge assignment is an orientation torsor (check_independent I4, I6).

## Sectors per orientation (comparator v2.1)
Cells are indexed in each orientation's own (source, target) frame, so the two tables coincide; the physical assignments (table above) differ on 4 cells.

Orientation 0:

| cell (i,j) | dim | colour | weak | 6Y | colour weight |  | weak hw |
|---|---|---|---|---|---|---|---|
| (0,0) | 2 | 1 | 2 | -3 | 0 | 0 | 1 |
| (0,1) | 3 | 3 | 1 | 2 | 1 | 0 | 0 |
| (1,0) | 3 | 3 | 1 | -4 | 1 | 0 | 0 |
| (1,1) | 6 | 3 | 2 | 1 | 0 | 1 | 1 |
| (1,2) | 1 | 1 | 1 | 6 | 0 | 0 | 0 |
| (2,1) | 1 | 1 | 1 | 0 | 0 | 0 | 0 |

Orientation 1:

| cell (i,j) | dim | colour | weak | 6Y | colour weight |  | weak hw |
|---|---|---|---|---|---|---|---|
| (0,0) | 2 | 1 | 2 | -3 | 0 | 0 | 1 |
| (0,1) | 3 | 3 | 1 | 2 | 1 | 0 | 0 |
| (1,0) | 3 | 3 | 1 | -4 | 1 | 0 | 0 |
| (1,1) | 6 | 3 | 2 | 1 | 0 | 1 | 1 |
| (1,2) | 1 | 1 | 1 | 6 | 0 | 0 | 0 |
| (2,1) | 1 | 1 | 1 | 0 | 0 | 0 | 0 |

Cartan matrices: A2 [[2,−1],[−1,2]] and A1 [2] in both orientations (rows 36331). Anomalies (grav, Y³, SU3²Y, SU2²Y) vanish for both orientations.

## Independent confirmation
In a combinatorial model (S+ = even subsets of {1..5}, p_x = 1, p_y = e1∧e2), the joint cells have dims 1,1,6,3,3,2, and the cut [1:−5] reproduces the multiset (check_independent89 I4).

## Decision packet
AD-92 (question): should the LOCAL theorem be stated with an explicit orientation datum (ORIENTED_BY[endpoint]) rather than one fixed assignment? Default: YES.
