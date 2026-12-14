# Session54 errata and superseded claims

Historical texts are kept unchanged; these entries supersede them. Machine-readable copy: `TASK1271_PLUS_FALSIFICATIONS.json`.

| Id | Origin | Claim | Finding | Action | Registry |
|---|---|---|---|---|---|
| F54-1 | T1268 | Higgs potential along Phi = sum Phi_i; 'symmetry breaking iff f2 > f0' | the ray is not self-adjoint for the invariant form; on the full self-adjoint space V = V(rho) with a degenerate vacuum containing the unbroken point | WITHDRAWN | R54-T1295 |
| F54-2 | T1242/T1270 | every DAG status recomputed from operations | 13 of 29 computed, 16 constants; node 8 merged derived and conditional statements | CORRECTED | R54-T1298 |
| F54-3 | T1245/T1246 | rational bridge NO_GO 'for every alpha > 0' | valid for alpha in Q_{>0} over Q (and Q(sqrt d), d != 2 resp. 3); fails over Q(sqrt 2)/Q(sqrt 3); square classes undefined for real alpha | SCOPE CORRECTED | R54-T1277 |
| F54-4 | Session52-53 class doc | DixonMinimalLeftIdeal: 'sixteen charge eigenstates inside the principal left ideal' | H16 lies in A e (not a left ideal) and is not itself a left ideal; charges are supplied labels | CORRECTED | R54-T1276 |
| F54-5 | T1267 | independent anomaly control | used the copied Session53 block table; replaced by an operator-level recomputation | DOWNGRADED/REPLACED | R54-T1283 |
| F54-6 | T1259 | exact equivariant-index control | Python used floating complex characters; replaced by exact cyclotomic arithmetic | CORRECTED | R54-T1290 |
| F54-7 | T1270 control | independent DAG control | Python used a hard-coded status vector; now reads the canonical JSON record | REPLACED | R54-T1298 |
| F54-8 | T1265 | 4c23fdd absent from every reachable commit and from the GitHub API | the commit exists in rakovpublic/CCDR_claude_test; 422 was for a short hash on another repository | FALSIFIED | R54-T1297 |
| F54-9 | T1269 | 9 remaining parameters (as computed output) | declared constant; Session53 did not enumerate them | PROVENANCE CORRECTED | R54-T1296 |
| F54-10 | T1251 | OP20 BLOCKED (155 words searched) | an all-orders theorem shows every S-odd native trace vanishes: NO_GO scoped | UPGRADED | R54-T1284 |
| F54-11 | S53 report | Session53 committed locally / not pushed | on the remote as b891e98 (+ pax_global_header) | STALE | R54-T1271 |

## Classification of Session53 results

- **Independently confirmed:** T1243 (carrier), T1244, T1249 (operator level), T1257, T1259 (exact), T1262, T1263, T1267 (operator level).
- **Confirmed by audit, cross-check only:** T1247, T1248, T1252, T1253, T1254–T1256, T1258, T1260, T1261, T1264, T1266, T1269.
- **Corrected:** T1242/T1270 (graph), T1245/T1246 (field scope), T1265 (OP11 trace), class doc of DixonMinimalLeftIdeal.
- **Upgraded:** T1251 (BLOCKED → NO_GO scoped).
- **Withdrawn:** the T1268 conclusion 'symmetry breaking iff f2 > f0'.
- **Still conditional or blocked:** weak premise, ray, Higgs breaking, generations flux, N, BV, RVM fibre, OP11 refit.
