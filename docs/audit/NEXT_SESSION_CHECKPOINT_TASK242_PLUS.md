# Next-session checkpoint — Task 242+ (written at the end of Session 18)

> **Session 19 provenance correction (2026-12-08).** The statement below that Session 18 is an uncommitted delta is superseded. The live branch
> head `b57e61f86faaa5bd1d844f915c2f9c46e594f4ff` (tree `0f50791b4111fc7ea25eb505cfff9cd2d7247409`, parent `420f1939`, author placeholder
> `Your Name <you@example.com>`, unsigned, message "upd") contains the Session 18 delta. Applying `session18.patch` to `420f1939` reproduces
> tree `0f50791…` **byte-for-byte**, so the patch was committed verbatim and contains nothing that is not committed; it must not be re-applied.
> No remote CI run or status check exists for either commit; all verification figures are local. Session 18 mathematical errata are listed in
> `docs/audit/TASK242_PLUS_MATHEMATICAL_RESULTS.md` (T242: Theorem 216.1(iv), modular-lift range, Wilson variance comment, overlap charge status).

> Superseded by `NEXT_SESSION_CHECKPOINT_TASK306_PLUS.md`.


## State
- Committed HEAD: `420f1939f7266b68e659792dd1e22cb531b5556b` (branch `ccdr-derivation-audit`). Session 18 did **not** commit: the only available
  identity is the placeholder `Your Name <you@example.com>`. The Session 18 work is the uncommitted delta delivered as `session18.patch`
  (base 420f1939; see `TASK197_PLUS_CHANGED_FILES.txt`).
- Start: fetch the branch, record HEAD. If HEAD is still 420f1939 and the patch is not applied: `git apply --index session18.patch`,
  then commit with a **real** identity and record the SHA. If HEAD already contains the Session 18 files, do not re-apply.
- Verify: `mvn -o -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify` (expect 1 624 tests, 0 failures);
  `OPENBLAS_NUM_THREADS=1 python3 -m unittest discover -s tools -p 'test_*.py'` (expect 275); `python3 tools/sync_native_catalog.py --check`;
  `python3 tools/coverage.py --check` (2 182 ops / 83 builders; 2 672 concepts / 112 domains / 9 extensions).
  Manifest regeneration: `java -cp groupimp/target/classes:<deps> mathematics.examples.ConcreteAlgebrasExample --catalog > groupimp/src/test/resources/mathematics/concrete-catalog.tsv`.
- Toolchain (if provisioned): `/tmp/ccdr-java-toolchain/{jdk,maven}/bin`.

## Completed in Session 18 (do not repeat)
T197 (P4), T198/T200/T202 (P5 2D, P1 4D), T199 (P4), T201 (P4 bound, P3 uniformity), T203/T204 (P4/P5), T207/T208 (P4/P5),
T209 type level (P2), T211 r = 4 (P2), T212 (P3), T213 twin lemma (P4), T214 (P2), T215/T216 (P5/P4), T218 + C2 Q_B = 2Q_S (P4/P5),
T222 classification (P4), T224 (P4/P5), T231/T232/T234 (P4 restricted). Details: `TASK197_PLUS_MATHEMATICAL_RESULTS.md`.

## Open (true next incomplete work, in priority order)
1. T213 — general proof of #invertible = C_k(k!)² (twin lemma reduces to twin-free permutations; find the bijection/transfer matrix).
2. T212/T210 — native construction of the spin/frame structure on foliated CDT carriers (minimal added structure); exact 4D overlap index
   (currently P1 float) with a certified gap.
3. T209 — configuration-level ergodicity of the generated moves on a precisely stated class.
4. T219/T220 — native n = 2 (C⁴) CFS support; Q_B vs Q_S identity beyond n = 1; KKT/Hessian certificates.
5. T223 — Task 139 nine-frame higher-order certificate.
6. T217 — controlled large-N ensemble for the U(1) parity.
7. T225–T228 — justified lepton-doublet extension (DA/O vs Two-Tier separately), complete-matter Z₆, anomalies, Yukawa.
8. T205/T206/T235 — heat-kernel regime and continuum limit; T230/T233/T237/T239/T240/T241 — not started.
SM gates N1–N6: none satisfied on any path. Do not perform the oscillating-crystallisation swap.
