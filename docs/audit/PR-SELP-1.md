# PR-SELP-1 — preregistered selection panel SP-1 … SP-9 (AD-27)

Operation: `CCDRFinitePath.selection-panel-80`; tasks: T4672, T4673, T4705, T4721, T4722, T4723, T4724, T4725, T4726, T4727, T4728, T4729, T4771.

Session 80 pre-registration (S80-PREREG commit, strict ancestor of every Session 80 result commit; first parent `f34352b9` = live public HEAD of `ccdr-derivation-audit`, second parent `bb9e8c57` = verified Session 79 bundle tip). Written before any Session 80 implementation code exists and before any Session 80 statistic is evaluated. Never edited after a result is known: corrections are new files with new identifiers (errata), never edits of this file.

**Disclosure (what was known when this was written).** Session 69–79 objects and results (W = C^16 with covector-valued q and polarisation B; k = so(10)+u(1); frame e1, e2; line l; g'' (12); the S79 pure-plane moment-curve countermodel to A1 + N-DIST ⇒ A3; A3 line constancy; X16 TARGET_SHAPED; S6 ν = 1 in the S79 carrier class) and the author-revised Session 80 prompt, including its cautions for each SP. While planning, I formed expectations that are recorded here so that they can be falsified: (E1) SP-2 restricted to N-DIST-admissible stars coincides with A3; (E2) SP-6 excludes the line stratum; (E3) SP-9 holds on every stratum whose stabiliser lies in so(10). No Session 80 computation had been run when this file was committed.

## Common domain and quantifiers

* **Universe U80** (fixed in PR-DSTRAT-1): vertex stars (x_v, S_v) of A1-labelled simplicial complexes with arbitrary finite links (cycles, paths, pinched links; no bound on link size), S_v = span of the star labels, x_v the vertex label; strata = orbit types of ([x_v], S_v) under K = Spin(10) × U(1) (complexified where orbit dimensions are concerned).
* **Generic (G, V) schema** used for portability: G a compact connected Lie group, V a finite-dimensional representation, C_V ⊂ V the cone over the closed orbit of the highest weight line (the "minimal / rank-one cone"). Every SP below is first stated for (G, V, C_V) and only then instantiated at (K, W, pure cone).
* **Selection.** A principle *selects* a set Σ_SP of strata. It *selects Σ_SM* iff Σ_SP is non-empty and every member of Σ_SP is in Σ_SM (PR-DSTRAT-1). It is *non-selective* if Σ_SP contains a stratum outside Σ_SM, and *excluding* if Σ_SP ∩ Σ_SM = ∅.

## Principles (exact statements)

| ID | Statement for (G, V, C_V) | Instantiation at (K, W) | Proposed class (default) |
|---|---|---|---|
| SP-1 | Among admissible strata choose those whose stabiliser Stab_G([x], S) has maximal dimension. | over U80, with and without the N-DIST admissibility (star rank ≥ 2) | TARGET_SHAPED (default; R1 check against X-MAXISO, AD-15) |
| SP-2 | Among admissible strata choose those of minimal star rank dim S. | over U80, with and without N-DIST | TARGET_SHAPED (default; R1 check against A3) |
| SP-3 | The set of strata realised by a configuration is closed under every admissible refinement (barycentric subdivision with X23a labels). | refinement map of S79 (`subdivide`) on the witness configurations | TARGET_SHAPED (default) |
| SP-4 | Every realised stratum is infinitesimally rigid: its G-orbit has dimension equal to the Zariski tangent dimension of the variety of admissible spans at that point. | Fano varieties of pure k-subspaces, k = 1 … 5 | TARGET_SHAPED (default) |
| SP-5 | All vertices of a connected configuration lie in the same stratum. | witness configurations | TARGET_SHAPED (default) |
| SP-6 | Generic face non-degeneracy: every 2-simplex has labels of rank 3 (the open condition on triangle labels). | witness configurations | TARGET_SHAPED (default) |
| SP-7 | Chirality: the stabiliser module V is not isomorphic to its dual (Hom_h(V, V*) = 0). | per stratum stabiliser h acting on W | TARGET_SHAPED (default) |
| SP-8 | Complete invariant coupling: every h-irreducible sector of the carrier enters a non-zero h-invariant cubic coupling with the normal carrier. | evaluated where the normal carrier is defined | TARGET_SHAPED (default) |
| SP-9 | Anomaly freedom: Tr_V(X) = 0 and Tr_V(X^3) = 0 for all X in the stabiliser algebra h. | per stratum | TARGET_SHAPED (default) |

## Class tests (PR-TS-1, verbatim criteria, operationalised here before evaluation)

* G1: the statement in the left column is well defined for every compact (G, V) without reference to W, so(10) or the line.
* G2: the statement contains no SM datum (no group dimension, charge, multiplicity, the number 3, or orbit chosen by stabiliser type).
* G3: the statement above is fixed in this preregistration before the comparator is evaluated on Session 80 strata.
* G4: the same statement applied to (SU(5), C^5), (SO(10), R^10), (E6, 27), (Spin(8), 8_s), (SU(3), C^3) is well defined and returns that group's own data. A panel entry that cannot be computed with repository builders is reported `BLOCKED_WITH_EXACT_REASON`, and G4 then counts as not evidenced.
* G5: the choice rule contains no stabiliser-type-dependent clause, no threshold tuned to the target, and no exceptional case.
* G6 (operational): the principle, as a constraint on configurations, is documented in the repository in a session earlier than Session 74 (the first session whose objective was the line-in-cone selection), with a quoted source line; otherwise it counts as introduced after, and because of, the failed selection derivation.
* A principle is GENERIC only if G1–G6 are all evidenced; otherwise TARGET_SHAPED. R1 (relabelling): if SP-x, possibly together with already-classified premises, is proved equivalent on U80 to a TARGET_SHAPED premise, SP-x inherits TARGET_SHAPED. R2: the conjunction of all SPs classified GENERIC is evaluated jointly; if it selects Σ_SM but fails G4 jointly it is JOINTLY_TARGET_SHAPED. R3: hidden data through alphabets, representatives or cut-offs make a principle TARGET_SHAPED. R4: classes are recomputed by `tools/session80/check_independent80.py` from these written criteria. R5: author ratification cannot convert TARGET_SHAPED into GENERIC.

## Counterfactual panel computations (fixed now)

For SP-1, SP-2 and SP-9 the panel output is: (SP-1) the dimension of the stabiliser of a highest-weight vector and of a generic vector; (SP-2) the dimension of the minimal cone and its projective dimension; (SP-9) the cubic anomaly Tr_V(X^3) on an explicit element. For SP-3 … SP-8 the panel output is the well-definedness of the statement (needs only (G, V, C_V) and a simplicial complex).

## Falsifiers

* F1: a GENERIC SP selects Σ_SM (then the selection-irreducibility theorem fails and a complete generic route is reported).
* F2: SP-2 ∧ N-DIST is not equivalent to A3 on U80 (falsifies expectation E1).
* F3: SP-6 holds on a line-stratum configuration (falsifies E2).
* F4: some stratum with stabiliser in so(10) has a non-zero cubic anomaly on W (falsifies E3).

## Competing outcomes

* SEL-a: some conjunction of GENERIC / CONVENTION / AUTHOR_DEFINITION principles of this panel together with the native sources (PR-NATSRC-1) selects Σ_SM: a non-target-shaped selection route exists.
* SEL-b: every principle or conjunction that selects Σ_SM contains a TARGET_SHAPED premise; the irreducible premise is named with independence countermodels (scoped to U80, PR-NATSRC-1, PR-SELP-1 and PR-TS-1).
