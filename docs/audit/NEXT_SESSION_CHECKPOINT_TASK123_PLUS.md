# Next-session checkpoint after session 15 (Tasks116, 119–122)

Resume at **Task123**. The input HEAD was `c094ed498ddd9b2cc9def0eb90d1dd3c99cf2015` on `ccdr-derivation-audit`. The session-15 work is an **UNCOMMITTED** patch against `c094ed4`, delivered as `.patch.txt`.

First run `git ls-remote`. If the HEAD moved, compare it against `evidence/task119/tested-source-manifest.json` before re-applying the patch.

Read `TASK119_PLUS_MATHEMATICAL_RESULTS.md` and `TASK119_PLUS_VERIFICATION_SUMMARY.json`.

## Established (do not rediscover)
- **T116:**
  - The nine-frame σ-form is PSD on the 539-dim cone, with rank 526 and kernel 13.
  - The kernel consists of 13 exact frame great circles.
  - Compositions of these circles leave the frame set.
- **T119:**
  - On native strips the only range-≤1 anticommuting involution is ±parity (staggered ε).
  - Ind = tr Γ′ for any anticommuting involution.
  - Grade reversal needs V = F.
  - A Hodge Γ gives index 0.
  - Overlap on parity gives χ·rank W.
- **T120:**
  - L_x+R_y is a complex structure only on two S⁶ families, which conjugation exchanges.
  - No native selector exists. The stabiliser is su(3).
  - The spectrum is χ(1+3) with no doublets.
  - A Γ-odd J′ gives index 0.
- **T121:**
  - Exact E[χ²] generating function.
  - E[χ²] = L_N(2−√5)/√5 + O(1).
  - The index is not self-averaging (proved).
- **T122:**
  - ∭Im tr(xyz) ≡ 0.
  - The n=1 minimiser set is convex and conjugation-invariant.
  - An exact chiral minimiser exists.
  - There is no energetic SSB.
  - The Task118 achiral flag was basis-dependent and has been corrected.
- **Pachner:** Ind = χ(M)·m₀ for Pachner-invariant fibres in every dimension.

## Highest-value next tasks
1. **Task123 (P1):** build the primal+dual doubled Kähler–Dirac complex on CDT strips. Test whether a Hodge-star (taste-singlet) γ5 admits a Ginsparg–Wilson/overlap D with a nonzero, gauge-sensitive index. Compute the locality decay exactly.
2. **Task124 (P1/J4):** restrict to CDT foliation-preserving moves in 3D and 4D. Is the invariant fibre subspace larger than the Pachner one?
3. **Task125 (Two-Tier):** prove or refute that the nine-frame minimiser set is a 13-manifold (fourth-order terms along kernel directions), and attempt the all-rank SOS bound.
4. **Task126 (P3/P6):** n ≥ 2 CFS and the regime C ≥ 7T⁴/(12V²). Is the minimiser set still convex? Is there energetic chirality?
5. **Task127 (P2/P5):** a CST non-parity operator (e.g. a Johnston-type retarded propagator). Determine the index distribution.
6. Layers and directions not advanced in session 15: GFT/EPRL, TGFT-RG/AS, TN/HaPPY, entanglement/CDT+TN, geometry/endpoint, RVM/AQN/DCN/Dark-Cone; Directions 4, 5, 6, 8 and 9.

## Commands
```
export JAVA_HOME=/tmp/ccdr-java-toolchain/jdk; export PATH=$JAVA_HOME/bin:/tmp/ccdr-java-toolchain/maven/bin:$PATH
mvn -o -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify
OPENBLAS_NUM_THREADS=1 python3 -m unittest discover -s tools -p 'test_*.py'
python3 tools/sync_native_catalog.py --check && python3 tools/coverage.py --check
```
