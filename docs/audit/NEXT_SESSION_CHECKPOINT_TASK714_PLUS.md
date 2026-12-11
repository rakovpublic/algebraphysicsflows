# Next-session checkpoint: Task 714 onward

## Start procedure

1. Clone the `ccdr-derivation-audit` branch. Confirm whether HEAD is still `f89f617` or whether `session21.patch` has been committed.
   - Compare trees: f89f617 + session21.patch must reproduce the S21 tree.
   - Do not re-apply session19, session20 or session21 patches if they are already committed.
2. Set up the toolchain: Temurin 17 and Maven 3.9.11, offline. The previous sandbox had them at `/tmp/ccdr-java-toolchain/{jdk,maven}`.
3. Run the baseline before changing anything:
   ```
   mvn -o -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify
   OPENBLAS_NUM_THREADS=1 python3 -m unittest discover -s tools -p 'test_*.py'
   python3 tools/sync_native_catalog.py --check
   python3 tools/coverage.py --check
   ```
   Expected counts are in `TASK440_PLUS_VERIFICATION_SUMMARY.json`.

## State of the six paths

No SM is derived and no gate passes.

**P1** (≈55% of S21):
- The complex-structure orbit is selected by least G₂-breaking (T441′).
- The point is gauge (T442′).
- Orientation is a convention (T443, no-go).
- Chiral protection gives the SM doublet pattern (T460).
- There are three anomaly-free planes (T507).
- The Majorana channel plus "not left-blind" gives Y_SM up to convention, with KO 6 (T509/T660).
- Order zero needs a split bimodule (T476). First order on the split bimodule has gauge plane Π_SM (T478/T665).
- N_g is not selected (T525).
- The CDT-layer pairwise identity holds in d = 2 and 4 (T491).
- The conditional synthesis is T680, under H1–H8.

**Other paths:**
- **P2/P5:** a CST grading exists iff height ≤ 2 (T551); U(2) fibres lift it (T552); the index is counting only (T553).
- **P3/P6:** CFS orientation no-go (T571).
- **P4:** full Der = 26, no su(3) (T590–T592).
- **Swaps:** SJ correction (T612); CDT→CFS D_ov reconstruction (T615).

## Priority queue (Task 714 onward)

1. **P1, N1 critical.** Extend T491 to the native simplicial carrier. This needs a bound on the deficit/holonomy curvature terms. Then prove a uniform-in-refinement gap.
2. **P1.**
   - Replace the hypotheses H1–H8 one at a time by native statements.
   - First, H6 (Majorana channel): is it implied by a minimality or spectral-action argument on the split bimodule?
   - Second, H8 (split bimodule): is it forced by order zero plus the 𝕆 module (T476) for some canonical ρ ≠ σ?
3. **P1, N_g.** Test the J₃(𝕆)/triality conjecture as a finite native certificate. Look for a generation-distinguishing structure that is not N_g-homogeneous. Do not hardcode 3.
4. **P1, optimal constant.** Prove or refute 2 + √2 per pair for the T491 pairwise term on the native carriers.
5. **P2/P5.** Build an overlap-type CST operator: T553 shows that counting indices are trivial. Look for a nontrivial index under a non-flat U(2) fibre.
6. **P3/P6.** CFS→CST weaker reconstruction (order up to time reversal from unlabelled data).
7. **P4.** Classify non-derivation su(3) actions on the crossed product that are compatible with α̂, keeping them separate from DA/O.
8. **Layer swaps.** All remain open or partial.

## Rules to keep

- Native framework only.
- DA/O and Two-Tier stay separate.
- CFS ≠ CFT.
- No oscillating-crystallisation swap.
- ν = 0.00508 ± 0.0012.
- No placeholder-identity commits; no push.
