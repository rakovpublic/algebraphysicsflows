# Next-session checkpoint — Task 197+

Input for the next session: the Session 17 tree = f78de6d + `session17.patch` (commit it first; record the new SHA).
Verify: `mvn -o -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify`; `OPENBLAS_NUM_THREADS=1 python3 -m unittest discover -s tools -p 'test_*.py'`;
both `--check`s. Toolchain at /tmp/ccdr-java-toolchain (jdk/bin, maven/bin) if provisioned.

## Highest-value open problems
1. (P1) Orientation-odd, local, gauge-covariant W on a closed oriented carrier: is any index C-odd and refinement-stable? (T169 extension)
2. (P1) Isotropisation of the μ_f-weighted Wilson action under ordering/triangulation averages; heat-kernel regime (T170/T172).
3. (P1) Prove rank ⌊d²/4⌋ for all d and the ergodicity of the generated foliated moves (T166/167).
4. (P1) Range r = 4 on [3,5,4] (needs a faster exact kernel; r = 3 took ~4.5 min).
5. (P2) Bijective proof of #invertible = C_k(k!)² (2/(N+2)).
6. (P2/P5) Refinement/large-N behaviour of the U(1) Pfaffian parity det(iK_U).
7. (P3) Global higher-rank CFS minimisers with Q < 0 (none found for n = 2, f = 4).
8. (P1) Non-canonical module multiplicity: what is the smallest justified extension giving a lepton doublet, and is it chiral?

Do not repeat: T164–T196 results in `TASK161_PLUS_MATHEMATICAL_RESULTS.md`.
