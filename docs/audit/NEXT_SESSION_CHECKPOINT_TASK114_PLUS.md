# Next-session checkpoint after Tasks108–113

Resume at **Task114**. The input HEAD is `a4642d093af903b55ae975acf5c7db7ad3d61bab` on `ccdr-derivation-audit` (parent `447e285a`, which holds the committed Tasks100–107). The Tasks108–113 work is **UNCOMMITTED** and is delivered as a patch plus a ZIP. First verify the live HEAD with `git ls-remote`. If it has moved, reconcile the new commits against `evidence/task113/tested-source-manifest.json` before reapplying anything.

Read these first: `TASK108_PLUS_MATHEMATICAL_RESULTS.md`, then `TASK108_PLUS_VERIFICATION_SUMMARY.json`.

## Established (do not rediscover)

- **P1:** Spin(7) transport ≠ G2 product transport. Lift signs give 2^β graph sectors, which are not spacetime spin structures. Holonomy fixed spaces for C, C+A and C+A+F are 3, 1 and 0. The constrained axis Hessian is positive but not a Higgs. The real colour commutant on O has dimension 6, and its J-linear part dimension 4. The compact colour/J commutant in so(8) is u(1)⊕u(1) (single-carrier weak obstruction).
- **Task113 / P1:** periodic-slice CDT S¹×I has b=(1,1,0) and χ=0. Exact lemma: symmetries commuting with D and Γ are vector-like off ker D. Native flat CDT has (b_ev,b_odd)=(1,0) on disks and (1,1) on cylinders, so no one-chirality nonabelian colour-commuting symmetry exists. Cell-local symmetries form an abelian u(1)⊕u(1). Site-multiplicity u(m) comes only from triangulation symmetry.
- **P2/P5:** an order with a global minimum or maximum has a contractible order complex. Crown gives (1,1); crown + two maxima gives S², with b_ev=2.
- **Task108:** Q ≥ 4/r, so the 4/9 bound holds for rank ≤9. At all ranks: exact KKT with strict complementarity, Z diagonal with spectrum {0⁹,(16/9)³⁰,(32/9)¹⁸,(48/9)⁶,(64/9)¹}, and the identity Q(M)=4/9+⟨Z,M⟩+Q(M−M₀). There are exactly 13 first-order deformations. Numerically there is a 13-dimensional Morse–Bott minimiser manifold; only 7 of its directions come from isometric derivations. The unrestricted global bound is OPEN; the certified unrestricted lower bound is 1/16.
- **Task109:** m_{≤9}(λ)=2λ−9λ²/4 for λ≤4/9, and 4/9 above. This is exact on rank ≤9 and attained by the native nucleus-conjugation family.
- **Task110:** the compatibility functional is 72‖u‖² on O and 1792‖u‖²+128u₄² on Dixon. It is a failed selector, and it disfavours e4.
- **Task111:** no tenth operator extends the old nine. Different native Cl(10,0)/Cl(11,0) frames exist via γ₉R_{i_C q_j}. Their centralisers are A1³⊕u1, A1⁴⊕u1 and A1³⊕u1, with no colour. The grading is incompatible with R_e4 (norms 256/256).
- **Task112:** for the supplied (V9,R_e4), the global compact centraliser is (SU(3)×SU(2)×U(1))/Z6, connected. It is vector-like: 4[(3,2)₁⊕(1,2)₋₃⊕c.c.].
- **CFS (P3/P6):** a conjugate-support triple trace 81/625 ± 144i/625 is lost by the scalar Hessian. H⊗I has trace 384, so it admits no invertible odd grading.

## Highest-value next tasks

1. **Task114 (P1):** add non-flat colour transport to the chiral-kernel certificate (twisted cochain Hodge–Dirac). Ask whether holonomy can create a degenerate **one-parity** kernel, and whether locality survives.
2. **Task115 (P1):** enlarge the fibre (O⊕O endpoint/bimodule, or the O⊗C Clifford module) with a derived, not supplied, grading. Then re-run the chiral-kernel and locality certificates.
3. **Task116 (Task108):** an exact parametrisation of the 13-dimensional nine-frame manifold, which would give an exact local theorem, and an SDP/SOS attack on Q(M−M₀) ≥ −⟨Z,M⟩.
4. **Task117 (P2/P5):** order complexes of sprinkled causal sets. Find which orders have b_ev ≥ 2, and what the CST-native Dirac operator is.
5. **Task118 (P3/P6):** an oriented CFS triple-trace invariant as a native complex structure / chirality datum.

## Commands

```
export JAVA_HOME=/tmp/ccdr-java-toolchain/jdk; export PATH=$JAVA_HOME/bin:/tmp/ccdr-java-toolchain/maven/bin:$PATH
mvn -o -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify
OPENBLAS_NUM_THREADS=1 python3 -m unittest discover -s tools -p 'test_*.py'
python3 tools/sync_native_catalog.py --check && python3 tools/coverage.py --check
OPENBLAS_NUM_THREADS=4 python3 tools/task113_second_order_evidence.py --output /tmp/so.json
```
