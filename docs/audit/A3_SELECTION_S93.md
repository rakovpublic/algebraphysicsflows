# A3_SELECTION_S93 — GIT / Hilbert–Mumford, closed orbits, gluing (T6946–T6970)

Group SL5 acts on the full unselected star-configuration space (Rule 102); linearisation is the Plücker O(1) from the P7 label (no inserted character). GIT is EXTERNAL_COMPARATOR (MODULO).

**Terminal (T6970): A3_PREMISE[GIT polarity mismatch; closed orbit = maximum isotropy (Rule 90); gluing countermodel]**

Catalogue: 13 one-line + 71 multi-line stars. One-line locus unstable for every k: 13/13.
Multi-line destabilised by a family witness: 68/71; uncertified 3.

## Verdicts
| task | ★ | class | provenance | verdict |
|---|---|---|---|---|
| T6946 | ★ | PROVEN | FINITE_COMPUTATION | CATALOGUE[84 stars: 13 one-line (NPU), 71 multi-line, 9 S77 degree-six; S83 two-patch (4 labels) included] |
| T6947 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[SL5 acts diagonally through the Levi of the unselected stabiliser; fixed before any line selection; realisation / relabelling invariance 28/28] |
| T6948 | ★ | PROVEN | FINITE_COMPUTATION | INCIDENCE_INVARIANTS[58 multi-line stars with meeting label planes, 13 pairwise disjoint]; SL5 bracket-ring generators NOT_COMPUTED |
| T6949 | ★ | PROVEN | THEOREM | NATIVE_LINEARISATION_DERIVED[Plucker O(1) from the P7 label; S_k forces symmetric weights; SL5 has no characters; no inserted coefficient] |
| T6950 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[Hilbert-Mumford excess on all 84 stars (worst one-parameter subgroup of the family)] |
| T6951 | ★ | PROVEN | THEOREM | GIT_LOCUS[one-line locus unstable for every k (excess 6k at W = U; 13/13); multi-line destabilised 68/71, 3 without a family witness] |
| T6952 | ★ | PROVEN | THEOREM | PROVEN[no one-line star is polystable] |
| T6953 | ★ | CONDITIONAL | FINITE_COMPUTATION | PARTIAL[multi-line excluded 68/71; the rest not certified] |
| T6954 | ★ | PATH_DEPENDENT_OR_NO_GO | THEOREM | GIT_LOCUS_MISMATCH[the A3 (one-line) locus is unstable: semistable 0/13] |
| T6955 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[stability closed under realisation and relabelling 28/28] |
| T6956 | ★ | PROVEN | THEOREM | PROVEN[VGIT: for every positive weight vector the one-line locus is unstable (39/39)] |
| T6957 | ★ | PATH_DEPENDENT_OR_NO_GO | THEOREM | GIT_LOCUS[mismatch: Route A does not select A3] |
| T6958 | ★ | PROVEN | FINITE_COMPUTATION | TYPED_INCIDENCE[84 points, 360 label planes, 360 incidences] |
| T6959 | ★ | PROVEN | FINITE_COMPUTATION | REGRESSION[S83 two-patch (fold-pair-83 mode 3) carried: 4 labels] |
| T6960 | ★ | PROVEN | THEOREM | PROVEN[unique closed SL5-orbit in Gr(2,5)^k is the diagonal: Borel-fixed configurations all diagonal (k = 1..3)] |
| T6961 | ★ | NOT_DERIVED | THEOREM | CLASSIFICATION_ONLY[closed orbit = one-line locus = maximum isotropy (S78 selector, Rule 90); not forced] |
| T6962 | ★ | PROVEN | THEOREM | PROVEN[local A3 condition: equal N(y) on a patch; on a label-free overlap the compatibility conditions are vacuous] |
| T6963 | ★ | PROVEN | FINITE_COMPUTATION | COUNTERMODEL[S83 two-patch: both patches A3, union not A3, dim N1 cap N2 = 1, overlap carries no label] |
| T6964 | ★ | PROVEN | THEOREM | PROVEN[gluing: equality of N is transitive, label-sharing patches glue (66/66); the native cover does not force label-sharing overlaps] |
| T6965 | ★ | NOT_DERIVED | FINITE_COMPUTATION | A3_PREMISE[countermodel: S83 two-patch] |
| T6966 |  | UNDERDETERMINED | FINITE_COMPUTATION | CROSS_ROUTE[GIT: one-line unstable; closed orbit: selects one-line by classification only; gluing: only along label-sharing overlaps; no common forcing] |
| T6967 |  | UNDERDETERMINED | FINITE_COMPUTATION | P7_UNCHANGED[A3 remains a premise; P* unchanged] |
| T6968 |  | PROVEN | THEOREM | PROVEN[Lean (version 4.15.0) core certificates (gate, E8 grading); A3 rows not independently recomputed (A3 star catalogue (84 stars, 13 one-line / 71 multi-line), Hilbert-Mumford excess, closed-orbit and gluing rows)] |
| T6969 |  | PROVEN | FINITE_COMPUTATION | PROVEN[23 Block E verdicts carry provenance codes] |
| T6970 | ★ | NOT_DERIVED | FINITE_COMPUTATION | A3_PREMISE[GIT polarity mismatch; closed orbit = maximum isotropy (Rule 90); gluing countermodel] |
