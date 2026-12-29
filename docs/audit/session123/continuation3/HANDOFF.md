# Session123 continuation3 — source-generated projector operators

**Scoped result: verified mathematical/implementation continuation, not a full structural SM derivation.**

T15657–T15659 continue the SAME owned `session123-sol61` project from delivery `4262fd7afe29f5a7916aadc8c55cba15a333199f`. Production uses Algebra → SAME `CCDRSession120Operations.Structural` → MathTool → existing typed flow, Qi, ExactLieAlgebra and the single S121 law evaluator. There is no new production kernel/selection engine or physical adoption.

## What is now implemented

1. **Actual source-generated operators.** From each actual native spinor label, construct `P_v=p_v p_v†/(p_v†p_v)` and the positive regularized moment `Q_w=1+Σ w_v P_v`. The projectors are invariant under nonzero complex rescaling and covariant under unitary changes of basis. No target SM charge/group table supplies them. Identity regularization and weights are explicit mathematical recipe choices, not uniquely selected physics.
2. **Fresh ambient stabilizers.** Solve both tuple and aggregate commutants inside all 45 existing ambient Spin generators, before comparing the tuple answer to the old native ray stabilizer. Here ambient means the common diagonal compact Spin action across source sites—not independent local Spin copies or unrestricted local GL fields.
3. **Actual affine actions.** Build `D_0=1+Σ P_v`, `D_(v+1)=P_v`, transport their mathematical metric/J through the actual coefficient/inclusion frames, and retain their complete generated profiles. Use actual OPERATOR conjugate completion, including the minus-sign nondegenerate base odd Hessian in full fields and on the split profile.
4. **Maximal joint kernels in that ambient model.** Keep all `45+n²` real native/scalar parameters and solve the completed strict problem through the existing six-law theorem/shared evaluator. RADIAL_QUARTIC and LABEL_QUARTIC remain explicit comparison policies. The latter forces every scalar generator to zero by its monomial equations; none is frozen by hand. Whole-field, scalar, bracket and reject-not-project coordinate APIs are available.
5. **Actual native arrows and retained defects.** Construct weighted moment identities, completed field/profile/J squares, scalar push `L^T`, kinetic defect `1-LL^T`, and full/profile-restricted unweighted operator defects. These are canonical minus-completion geometry arrows, not general equipped-action or physical P7 arrows.

Three registered operations and five typed carriers were added in the SAME owner. `Session123SourceProjectorOperators` is the new production class.

## Concrete results

- All **16 existing source configurations** have fresh projector tuple/aggregate solves. Every tuple recovers its native ray algebra; their dimensions range from **1 to 12**. This does not select a unique physical source.
- The aggregate is strictly coarser in **9 of 16** cases. Source0 has tuple dimension **12**, aggregate dimension **13**, and projector-span rank **3**. Source15 has tuple **1** versus aggregate **11**. A moment sum cannot be substituted for the labelled tuple on dimension grounds.
- Two pencils were executed on **source0**: radial quartic in identity coordinates and label quartic in complex moved coordinates. Both retain all **16 scalar endomorphism unknowns**. Each gives joint dimension **12**, native-image dimension **12**, fixed-scalar dimension **12**, and pure-scalar dimension **0**. This is not a claim that all 16 source pencils were executed.
- The source0 scalar coordinates are neutral under the recovered ray algebra. Four real coordinates are **not a derived Higgs doublet**. More generally the radial recipe has pure-scalar algebra `so(ker[phi↦Σ phi_v P_v])`; dependent labels can produce uncoupled scalar rotations.
- Actual arrows **0→6** and **1→9** fail unweighted moment/operator naturality, including after profile restriction; both scalar pushes are isometric. The **0→0** identity is natural. Count-weighted target moments satisfy the exact transport identity. Those weights are arrow-relative, not a uniquely selected physical action on the unweighted catalog.

## Executed verification

**Maven M1: PASS — 148 tests, 25 classes, 0 failures, 0 errors, 0 skips.**

This was the default affected-suite Maven test lifecycle with a retained external build, not manual javac, a clean build, the full module suite or CI. M0 compiled five production and two test sources; the repair rerun compiled the one changed shared source. Toolchain: Java **17.0.21.1+2**, Maven **3.9.11**, compiler target **1.8**; no Java8-runtime claim. Test heap remained **1800m**.

**Independent E1: PASS** in **505.92s**, with unchanged executed verifier bytes:

- **16** fresh source-projector geometry solves;
- **2** completed pencil comparisons, independently solving **all nine** ambient laws with every scalar unknown;
- **3** actual native-arrow comparisons;
- **12** corruption controls rejected; **1** legitimate basis rebasing accepted;
- **8** inherited exact-zero primitive checks and **5** direct legacy-kernel normalization checks.

Actual full source/equipment/profile/affine/Hessian matrices are checked first. The independent nine-law solve uses the proved faithful repeated coefficient representation, not the Java six-law answer as a premise. Per-law comparisons are complete parameter-kernel comparisons under that reduction, not byte equality of redundant full-field equation rows. Original native geometry is full-object/SHA pinned to its earlier independent receipt; it is **not freshly re-derived** here.

The fresh current C2, C1 and S121 Java exports are byte-identical to their previously independently certified exports, and their verifier sources are unchanged. Those three receipts are **inherited certificate rebindings, not fresh independent executions**.

### Failed epochs are preserved

- **M0:** all 148 tests executed, 0 assertion failures and **3 errors**: heap exhaustion in the two new pencil constructions, followed by a secondary null fixture reference. The shared restricted assembler retained dense rectangles of separately allocated exact zeros.
- Repair `760936bf4b2c82a5f0244d4c20ff481e21b19c93` retains only nonzero indexed rows and restores original flat-row order. Law formulas, arithmetic, trim/join/kernel/bracket engine and assertions are unchanged. M1 passed at the same heap.
- **Independent E0:** exceeded its **1200s** bound after reaching the second pencil; no accepted final receipt. Verifier-only repair `e546f960f31a124b15e502f47ca79e9d9b2cc865` reuses the EXISTING exact monic/proportional real-row normalizer before the UNCHANGED legacy Gaussian kernel. All laws/parameters remain; complex matrices use the original path. Fresh E1 passed without changing Java or tests.

See `VERIFICATION.json`, `DERIVATION.md`, `REPRODUCE.md`, `DEPENDENCIES.json`, `TASK_LEDGER.json` and `evidence/` for exact receipts, failures, hypotheses and matrices.

## Delivery and source identity

The bound code epoch is **e546f960f31a124b15e502f47ca79e9d9b2cc865**; the accepted Maven Java/POM map equals that epoch exactly. The subsequent delivery commit is audit-only; its final hash/tree are in the external release binding, avoiding a self-referential report hash.

The source map covers **2,243 files: 1,643 Java + 599 Python + 1 POM**. Unchanged sources inherit prior SHA256 only through unchanged immutable Git blobs; changed/new blobs are freshly hashed and the complete current path set is checked. Packaging additionally verifies every selected Git-archive file blob/mode and all 2,243 source hashes. ZIP/patch/report hashes and the clean-worktree result are in the external release binding. The patch starts at continuation2; its reverse dry-run does not apply it. No push or fresh remote-head observation is claimed. Previous deliveries remain untouched.

The four external files are `Session123_continuation3_HANDOFF.md`, `Session123_continuation3_source.zip`, `Session123_continuation3_changes.patch.txt`, and `Session123_continuation3_RELEASE_BINDING.json`. The source ZIP excludes build/cache/compiled/JUnit-report directories and unrelated peer worktrees.

## What remains open

The raw-source ray algebra is **not automatically the marked SM embedding**: the existing marked/raw defects and central-moment distinction persist. Neither a desired dimension nor conjugate completion selects the physical hypercharge embedding, source, Dirac/kinetic law, J sign, potential, charged Higgs module, chirality, family number, interactions or spacetime gauging. No author adoption is implied.

Original accounting remains **4,096 obligations / 2,207 references**: 192 partial, 3 scientific/original-unproved, 3,901 not executed; **0 new full original physical closures**. The asynchronous one-dimension saturation core, P7 **UNREPAIRED 15:0 / DNT**, original AD150, native AD229 and completed-S-only gate are unchanged.

**Next unused task: T15660.** A useful next structural step is the actual charged source-polarization/tangent fluctuation module and its marked-embedding comparison—not relabelling the neutral vertex coefficients as a Higgs doublet. Full structural SM remains open.
