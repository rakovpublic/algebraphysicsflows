# PR-NATSRC-1 — native-source inventory for stratum selection

Operation: `CCDRFinitePath.native-sources-80`; tasks: T4703, T4705, T4740, T4741, T4742, T4743.

Session 80 pre-registration (S80-PREREG; same provenance and disclosure as PR-SELP-1). This file fixes **the procedure and the candidate list** before any Session 80 evaluation. The evaluation (which source distinguishes the line stratum, and whether that use is circular) is a result and is written to `docs/audit/evidence/session80/NATSRC_EVALUATION.json` in the results commit; this file is never edited.

## Inventory procedure (exhaustive relative to the repository at the S80-PREREG commit)

1. **Registered operations.** Every row of `groupimp/src/test/resources/mathematics/concrete-catalog.tsv` whose operation id begins with `CCDRFinitePath.` is a native operation candidate. Each is classified by its input/output type and by whether its output depends on a choice of stratum (a label, a star, a line, a subspace). Operations that consume a chosen line / frame are *downstream* of selection and cannot select (they presuppose it).
2. **Concrete builders.** Every class under `groupimp/src/main/java/algebra/concrete/` registering a builder is listed; builders that construct W, A0, k, q, B, the pure cone or simplicial complexes are the native objects a selection rule could use.
3. **Native constraints.** The constraints already in the repository: hard core (local χ_D-saturation, AD-26), A1 (rank-one labels; PROVISIONAL, AD-25), X23a (author definition, AD-2), N-DIST (premise), X10 (convention), q / B purity, Peirce grading, the K-action, the refinement map.
4. **Symmetry principles.** K-equivariance, Peirce grading, scalar U(1), triality-type automorphisms if any builder exposes them.

## Decision rule per source

For each source s: (a) does s take the same value on every stratum of U80 (then it cannot select)? (b) if not, is the set of strata it singles out equal to Σ_SM? (c) if (b), does its definition use the line, the frame e1/e2, g'' or any comparator datum (then the use is circular / TARGET_SHAPED by R3)? A source is a *non-circular native selector* only if (b) holds and (c) fails.

## Fermionic builder grammar (Block D)

The same inventory is filtered for fermionic carriers and multiplicity creation: Grassmann / odd-graded builders, tensor-power builders and any operation that creates copies. The declared grammar is: the registered builders and operations at S80-PREREG, composed with direct sums and tensor products of bounded degree d ≤ 3 over the native modules (W, W*, A0, k). Any statement "no native operation fixes dim F" is scoped to this grammar.

## Competing outcomes

* NS-a: some non-circular native source selects Σ_SM (the selection is native).
* NS-b: no native source does; every source either is constant on U80, or picks a set different from Σ_SM, or presupposes the line.
