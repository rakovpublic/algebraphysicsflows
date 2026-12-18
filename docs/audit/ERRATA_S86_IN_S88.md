# Session 86 errata carried into Session 88 (E1–E8)

Session 86 records (code, evidence, notes, tags S86-*) are immutable. These errata qualify how they are read; they do not rewrite any historical result.

## E1 — the S86 PMT was graph-relative (T6026)
`mathematics.topology.Session86StructGate.ok` (S86-FINAL 0475028a) is, verbatim:

```java
static boolean ok(int mask) { Session71TypedGraph g = Session86TypedGraph.spec(); return g.eval(enabled(mask)).status(GATE) <= 1; }
```

`enabled(mask)` switches graph nodes `X.<atom>.P7` on and adds D_NATIVE = {X10, X22, X23b}. The 2^20 enumeration (45,864 entailing, 20 minimal sets, min card 6) is therefore **L1 graph entailment** only: no atom (field, principle, numerical constraint) was given a typed meaning or interpreted in a model. Session 88 relabels it L1 and adds L2 (typed rule kernel, PR-GATE-23), L3 (common model, PR-SEM88) and L4 (exhaustive minimality).

## E2 — fixed-coordinate flow (T6026)
`Session86Flow` builds every one of its 8 outputs from `BiCayleyStandardModelChain.get()` (`static BiCayleyStandardModelChain C() { return BiCayleyStandardModelChain.get(); }`), i.e. the fixed pair e1 = halfIdempotent(1, …), e2 = halfIdempotent(1, …) in hard-coded coordinates. The P* sets of the PMT were never consumed: the flow output hashes are identical whether the gate is open or blocked (the blocked-gate same-output observation). Session 88 replaces this by `Session88Flow` (P*-driven, PR-FLOW88); `get()` survives only as a post-hash regression oracle.

## E3 — permissive comparator (T6026)
`Session86Comparator.smComparator86` labels ideals by dimension (`idealDims.indexOf(8)` = colour, `indexOf(3)` = weak), accepts the sector match up to a global sign search, sets `m2 = I(ch[5]) == 1` (any unpaired sector counts as SM chirality), sets `m6 = m1` ("doublet / triplet labels are part of the sector-label match"), and counts Yukawa pairs among W-internal trilinears with no scalar doublet field. These are inclusion/dimension checks, not exact comparisons. Comparator v2 (PR-CMP88) replaces them; S86 verdicts are kept as a regression row only.

## E4 — X23a is not the A1 clause (T6027)
X23a is the AD-2 **definition**: the Whitney 0-cochain with affine extension, the domain on which the selector field is interpreted. A1 (every edge cone-valued) is a **predicate**, equivalent to X22 + X23b by the polarisation identity of T4166 (graph node P7.L4.a1_77). Any S86 sentence describing X23a as "the A1 clause" is superseded by this reading; Session 88 runs Variant A (X23a in base as definition, AD-76 default) and Variant B (legacy pool atom).

## E5 — bounded family search (carried)
S86 [FAM] search was bounded (box). Session 88 Block F classifies symbolically over the full P5-dominant lattice with direct-sum safeguards (PR-FAM88).

## E6 — no invariant complement ≠ no graded structure (carried)
Non-splitting of 0 → N → L_x → L_x/N → 0 over the Borel-type stabiliser does not exclude a native associated graded; Session 88 computes gr and Ext^1 in the frozen category PR-GR88.

## E7 — X_TENSOR labels (T6027)
Session 88 uses exactly two labels: `X_TENSOR^alg` (matter carrier with internal factor W, one copy) and `X_TENSOR^Lorentz` (fermionic, S_L ⊗ W). The pool atom `X_TENSOR` of U_PM86 is read as X_TENSOR^alg + field content (AD-66); X_TENSOR^Lorentz is outside the structural conclusion.

## E8 — archive omission and four-terminal bug (T6027)
The public squash (29d5e559) dropped `.gitattributes`, five theorem notes (NATIVE_CLOSURE_I86, PMT86, SST85, SST86, …) and `CLOSURE_MATRIX_S86.tsv.gz`, and added `pax_global_header`; the session88 branch restores the S86 tree by an `-s ours` merge (dfdd1e40). `Session86StructGate` decided the terminal with the rule "DERIVED if the empty set entails; else CONDITIONAL[P*] if some P* entails; else OBSTRUCTED …": the OBSTRUCTED branch was never exercised by a test. Session 88 packages with `git archive` plus a tree/ZIP equality check and tests all four terminals on synthetic inputs.
