# D-STRAT final closure (Block E, T5771–T5785)

**Session 86 (T5681–T5850), structural mode, gate v21 (2026-12-18):** **SST-86 = `SM_STRUCT_CONDITIONAL[P*]`**; [SEL] `NO_GO_SCOPED[I86^{≤3}]`; [FAM] `NO_GO_SCOPED[I86^{≤3} × AD-62]`; X_GAUGE `NO_GO_SCOPED[U86-BLD × FL86]`; SEL_B filtration only; X_TENSOR `NO_GO_SCOPED`, Lorentz BLOCKED; SM NOT_DERIVED natively; 0/54 N-gates; HC unchanged; AD-64 NOT YET.

| object | result | label |
|---|---|---|
| Z_W(w), k = 5 | order 600, 48 reflections, degrees 20, 30 | MODULO[Springer–Vinberg] |
| k = 4 dual certificate | rank 12, y·h = 6 | PROVEN_COMPUTER_ASSISTED |
| k = 5 nilpotent | 70 characteristics, 259550 W0-classes, 114 pass filter, 106 certified, 0 ambiguous | MODULO[Vinberg] |
| k = 5 mixed orbits / component groups | not computed | BLOCKED_WITH_EXACT_REASON |
| closure order | necessary order: 106 classes / 5274 pairs / 248 covers / 33 unseparated | BLOCKED (sufficiency) |

## Task verdicts

| task | ★ | title | verdict | evidence |
|---|---|---|---|---|
| 5771 | ★ | k=5 native normaliser | `PROVEN_COMPUTER_ASSISTED_MODULO[Springer-Vinberg (realisation of Z_W(w) as N_G0(c)/Z_G0(c))]` | theta-normaliser-86 row 5771: 600 stored elements, closed, inverses, root-preserving, commuting with w; 48 reflections; degrees 20, 30 (20 x 30 = 600). Python I5 re-derives 600 / 48 / (20, 30). |
| 5772 | ★ | k=4 dual certificate | `PROVEN_COMPUTER_ASSISTED` | theta-dual-cert-86 row 5772: exact rank 12, left-null y with y M = 0 and y . h = 6 (non-zero): the ambiguous S84 k = 4 candidate is rejected by an exact dual certificate. |
| 5773 | ★ | k=5 nilpotent orbits | `PROVEN_COMPUTER_ASSISTED_MODULO[Vinberg (graded nilpotent orbits via characteristics)]` | theta-nilp-86 row 5773: 70 E8 characteristics, 259550 W0-classes, 114 pass the Z/5 sl2 filter, 106 certified by exact triples, 7 + 1 rejected, 0 ambiguous, complete. |
| 5774 | ★ | k=5 mixed orbits and j-invariant separation | `BLOCKED_WITH_EXACT_REASON` | theta-mixed-86 row 5774: nilpotent part complete; mixed orbits and j-invariant separation not computed: no native algorithm for Z_G0(s)-orbits on graded centralisers over the strata of c/W. |
| 5775 | ★ | Closure-order operation | `BLOCKED_WITH_EXACT_REASON` | orbit-closure-86 rows 5775: necessary-condition order computed (k = 5: 106 classes, 5274 pairs, 248 covers, 33 equal-invariant pairs); sufficiency not certified: no native orbit-closure membership test. |
| 5776 |  | Component groups | `BLOCKED_WITH_EXACT_REASON` | theta-mixed-86 row 5776: component groups not computed (status 3); same missing algorithm as T5774. |
| 5777 |  | Sigma_SM on closed universe | `BLOCKED_WITH_EXACT_REASON` | Sigma_SM on the closed universe depends on the mixed-orbit classification (T5774, blocked). |
| 5778 |  | Realisability on U85-CX/U86-CX | `BLOCKED_WITH_EXACT_REASON` | Realisability on U85-CX / U86-CX needs a native map from complexes to theta-group strata; none exists in I86. |
| 5779 |  | X.CITED_GR_CLASS retirement | `BLOCKED_WITH_EXACT_REASON` | X.CITED_GR_CLASS not retired: the nilpotent part is native modulo Vinberg; the mixed part (T5774) still needs the cited classification. |
| 5780 |  | Register Block E operations | `PROVEN_AND_IMPLEMENTED` | 5 Block E operations registered (theta-normaliser-86, theta-dual-cert-86, theta-nilp-86, theta-mixed-86, orbit-closure-86). |
| 5781 |  | Independent Python cross-check of Block E | `PROVEN_COMPUTER_ASSISTED` | check_independent86 I5 (E8 normaliser from an independent root system): 12/12 PASS (2.8 s). |
| 5782 |  | Typed-graph update for Block E | `PROVEN_AND_IMPLEMENTED` | Typed graph v21: DSTRAT86 (nilpotent) PROVED, DSTRAT86_FULL BLOCKED. |
| 5783 |  | Falsification and comparator isolation for Block E | `PROVEN_AND_IMPLEMENTED` | No SM data in Block E builders; theta-dual-cert-86 hashes e and y (row 15772). |
| 5784 |  | Literature provenance for Block E | `PROVEN_AND_IMPLEMENTED` | Literature: Vinberg (1976), Springer (1974), Levy (2009), Reeder-Levy-Yu-Gross (2012); MODULO labels applied. |
| 5785 | ★ | Block E summary | `PROVEN_AND_IMPLEMENTED` | Block E summary: normaliser MODULO[Springer-Vinberg]; k = 4 dual certificate exact; k = 5 nilpotent complete MODULO[Vinberg]; mixed / closure sufficiency / component groups BLOCKED. |
