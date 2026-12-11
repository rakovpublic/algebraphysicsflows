# Next-session checkpoint after Tasks114–118

Resume at **Task119** (Task116 still pending). Input HEAD `d4fa528c1b65fd9d64ba6c039a52ab5bfc40c2d4` on `ccdr-derivation-audit` (Tasks108–112 committed). Task113 + Tasks114–118 are **UNCOMMITTED**, delivered as one patch against `d4fa528`. First run `git ls-remote`; if HEAD moved, compare against `evidence/task114/tested-source-manifest.json` before re-applying.

Read: `TASK114_PLUS_MATHEMATICAL_RESULTS.md`, `TASK114_PLUS_VERIFICATION_SUMMARY.json`, then `TASK108_PLUS_MATHEMATICAL_RESULTS.md`.

## Established (do not rediscover)
- T114.1: any Gamma-odd D on a parity-graded finite complex has ker_ev-ker_odd = dim W * chi, for ANY transport (flat or not).
- T114.2/C114.3: on-site compact symmetry => Ind = chi [W] in R(G). CDT cylinder (chi=0): all indices vanish. Disk: index = inserted fibre.
- C114.4: in the Dirac convention (D J-linear, [J,Gamma]=0) the SM mixed-sign virtual index cannot arise from a uniform fibre.
- Native: non-flat Cayley colour transport lifts the triplet kernel on cylinders in pairs: (8,8)->(2,2); disk (8,0) = singlet 2 + triplet 6, same sign.
- T115.1: index refinement-stable on CDT strips iff m0=m1=m2; fibre (3,1,0) gives boundary-growing index chi*3+E_bd.
- T117.1: ordinal sums of 2-antichains (2D orders) give S^{k-1}. T117.2: E[chi]=1-L_N(1). Numerical: SD(chi) grows with N.
- T118.1: CFS action/B/T and all scalar jets are invariant under complex conjugation; Im tr(xyz) is odd; certified minimisers are achiral.

## Highest-value next tasks
1. **Task116**: exact parametrisation of the 13-dim nine-frame manifold; SDP/SOS for Q(M-M0) >= -<Z,M>.
2. **Task119 (P1 escape b)**: Kähler–Dirac / staggered identification of cochains on CDT strips with taste x spinor; is there a LOCAL operator Gamma_5 (not cochain parity) anticommuting with d+d^T up to O(a)? Compute the exact obstruction on the native strips.
3. **Task120 (P1 escape a)**: classify complex structures J' on C(x)O that are Gamma-odd-compatible and native (built from R_u, L_u and cochain Hodge star); recompute the virtual index.
4. **Task121 (P2/P5)**: variance of chi for random 2D orders — exact second moment via pairs of chains; prove non-self-averaging.
5. **Task122 (P3/P6)**: is there a CFS measure with LOWER action that is chiral (spontaneous Z2 breaking)? Search rank-one supports with nonzero triple-product spectrum at fixed (V,T).
6. Layers/directions not advanced this session (GFT/EPRL, TGFT-RG, TN, SSM/LGT overlap, RVM, AQN, Dark-Cone, geometry; Directions 1–9).

## Commands
```
export JAVA_HOME=/tmp/ccdr-java-toolchain/jdk; export PATH=$JAVA_HOME/bin:/tmp/ccdr-java-toolchain/maven/bin:$PATH
mvn -o -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify
OPENBLAS_NUM_THREADS=1 python3 -m unittest discover -s tools -p 'test_*.py'
python3 tools/sync_native_catalog.py --check && python3 tools/coverage.py --check
python3 tools/task117_sprinkling_euler_stats.py --output /tmp/stats.json
```
