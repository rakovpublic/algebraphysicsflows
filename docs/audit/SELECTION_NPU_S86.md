# [SEL] — neighbour-plane uniformity (Block B, T5696–T5720)

**Session 86 (T5681–T5850), structural mode, gate v21 (2026-12-18):** **SST-86 = `SM_STRUCT_CONDITIONAL[P*]`**; [SEL] `NO_GO_SCOPED[I86^{≤3}]`; [FAM] `NO_GO_SCOPED[I86^{≤3} × AD-62]`; X_GAUGE `NO_GO_SCOPED[U86-BLD × FL86]`; SEL_B filtration only; X_TENSOR `NO_GO_SCOPED`, Lorentz BLOCKED; SM NOT_DERIVED natively; 0/54 N-gates; HC unchanged; AD-64 NOT YET.

## NPU theorem (T5696)

NPU(x) :⇔ all edge planes N_xy = L_x ∩ L_y at x are equal (r ≤ 1 vacuous). Symbolic steps (npu-86 rows 25696): step 1 verified 1; step 2 verified 1; step 3 verified 1; step 4 verified 1. Census row 15696: 84 stars, 13 NPU, NPU = A3 on 84, NPU = LINE on 84.

## DEG theorem (T5698)

| k | #subsets | max |χ_I|²/k² | theorem flag |
|---|---|---|---|
| 1 | 10 | 6/5 | 1 |
| 2 | 45 | 7/10 | 1 |
| 3 | 120 | 8/15 | 1 |
| 4 | 210 | 9/20 | 1 |
| 5 | 252 | 6/25 | 1 |
| 6 | 210 | 1/5 | 1 |
| 7 | 120 | 24/245 | 1 |
| 8 | 45 | 7/160 | 1 |
| 9 | 10 | 2/135 | 1 |
| 10 | 1 | 0 | 1 |

DEG_T countermodel (row 35698): DEG_T(e1∧(e2+e3)) = 7/10 ≠ DEG_T(e1∧e2) = 6/5 on an NPU one-label star.

## Moment map (H-conditional, T5705)

| form | NPU class | #stars | #values | min | max |
|---|---|---|---|---|---|
| 0 | 0 | 71 | 32 | 1/80 | 3809/3400 |
| 0 | 1 | 13 | 1 | 6/5 | 6/5 |
| 1 | 0 | 71 | 38 | 1/80 | 501327/451360 |
| 1 | 1 | 13 | 1 | 6/5 | 6/5 |

## FSB (T5699) — CONDITIONAL_ON_PRINCIPLE[FSB] only

Row 15699: FSB-FREE ⇒ NPU 1; FSB-SFRAME ⇒ NPU 1; NPU ⇒ FSB-FREE 1; countermodels (NPU everywhere, FSB-SFRAME fails) 1 (complex 10).

## Text-ready statements (T5711)

- **NPU.** For every vertex x of an A1-incidence complex with label planes L_y, all intersections L_x ∩ L_y (y ~ x) coincide.
- **FSB-FREE.** Every fold address determines one edge plane per star. **FSB-SFRAME.** One plane for all edges of a complex. Both are CONDITIONAL principles, not adopted (AD-60, AD-64).

## [SEL] terminal

sel-terminal-86 row 5703 = ['2', '0', '1', '1', '1', '0', '0'] → `NO_GO_SCOPED[I86^{≤3}]`.

## Task verdicts

| task | ★ | title | verdict | evidence |
|---|---|---|---|---|
| 5696 | ★ | NPU all-r equivalence theorem | `PROVEN_COMPUTER_ASSISTED` | npu-86: symbolic certificate rows 25696 steps 1-4 verified exactly (L_vac = 0 + V*; L_vac cap L_y = 0 + M(u)^0; M(u) = M(u') iff u ~ u'; r = 0, 1 boundary), giving NPU <=> dim span{u_i} = 1 <=> A3 <=> LINE for every r; census row 15696: 84/84 stars agree with A3 and LINE, 13 NPU. Lean: DEG86.lean (DEG part) Lean 4.15.0: 3/3 files FINITE_CERTIFICATE_CHECKED (native_decide), 0 PROVEN_FORMALLY_CHECKED. |
| 5697 | ★ | Reduction of prior selection routes to NPU | `PROVEN_COMPUTER_ASSISTED` | npu-routes-86 rows 5697: routes 0-6 agree with NPU on 84/84 stars (status 0, symbolic equivalence); route 7 (DEG_T = 6/5) one direction only (status 1; representative-dependent, countermodel npu-deg-86 row 35698); route 8 (clique) not equivalent (68/84, 16 clique-not-NPU). |
| 5698 | ★ | NPU over native closure | `NO_GO_SCOPED[I86^{<=3}]` | residue-matrix-86 row 5798 residue NPU: 257078 FAILS, 0 DERIVES over the complete I86^{<=3} (closure-86 row 5797 complete); DEG_G theorem (npu-deg-86 rows 5698/15698: max |chi_I|^2/k^2 = 6/5 only at k = 1, exact over all 1023 subsets; Python I4; Lean DEG86.lean). |
| 5699 | ★ | Fold-to-star bridge (FSB) | `CONDITIONAL` | CONDITIONAL_ON_PRINCIPLE[FSB] (fsb-86 row 15699): FSB-FREE => NPU and FSB-SFRAME => NPU on all 16 complexes of U85-CX + U86-CX; NPU => FSB-FREE holds; NPU-everywhere with FSB-SFRAME failing: 1 countermodel (complex 10). FSB not adopted (AD-60). |
| 5700 | ★ | Building form of NPU | `PROVEN_COMPUTER_ASSISTED` | npu-building-86 rows 5700: on all 16 complexes NPU at a vertex <=> all neighbours lie in the residue of one isotropic 3-space (agreement column = #vertices on every complex); scope U86-BLD. |
| 5701 | ★ | NPU propagation on complexes | `PROVEN_COMPUTER_ASSISTED` | npu-propagation-86 rows 5701 + lemma row 15701 = 1: on every complex, NPU everywhere implies one edge plane per component; local NPU without global NPU occurs (rows with flag 1). Scope U85-CX + U86-CX. |
| 5702 | ★ | Predating-text form of NPU | `NO_GO_SCOPED[CCDR_v7_10, Synthesis_v3_9]` | npu-text-86 rows 15702/25702: 865 + 852 paragraphs searched, 0 NPU-equivalent statements in the predating texts (flag 0). |
| 5703 | ★ | [SEL] terminal | `NO_GO_SCOPED[I86^{<=3}]` | sel-terminal-86 row 5703: code 2 NO_GO_SCOPED[I86^{<=3}] (0 closure terms derive NPU; A3 <=> NPU, DEG_G and FSB => NPU certified; FSB adopted 0; predating text 0). The FSB route is recorded as CONDITIONAL_ON_PRINCIPLE[FSB], never the terminal. |
| 5704 |  | U86-CX extension | `PROVEN_AND_IMPLEMENTED` | fsb-86 rows 5704: U86-CX = 16 complexes registered with vertex / edge / triangle / component / NPU-vertex counts and sha48 per complex. |
| 5705 |  | NPU and moment-map strata | `PROVEN_COMPUTER_ASSISTED` | npu-mm-86: identities rows 5705 verified for both frozen Hermitian forms; strata rows 15705 (NPU class: 13 stars, one value 6/5; non-NPU: 71 stars); H-independence row 25705 = 1. The moment-map statement is H-conditional (F1). |
| 5706 |  | NPU and Stream T fold address | `NO_GO_SCOPED[I86^{<=3}]` | fsb-86 row 5706: 0 of the 12 G86 sorts / constructors take a Stream T fold-address input; the fold address is not reachable from I86^{<=3}. |
| 5707 |  | NPU under refinement and event ordering | `PROVEN_COMPUTER_ASSISTED` | npu-propagation-86 rows 5707 (24 and 6 vertex orders: one final NPU vector each) and 25707 (3 refinements: NPU-everywhere status preserved). |
| 5708 |  | NPU and derived incidence | `OPEN` | No S86 operation for derived incidence (no registered derived-incidence-86); S85 derived-descent-85 remains the only evidence. Not attempted: open. |
| 5709 |  | NPU and deformation complex | `OPEN` | No S86 deformation-complex operation; open. |
| 5710 |  | Minimal non-NPU countermodel catalogue | `PROVEN_AND_IMPLEMENTED` | fsb-86 row 5710: 71 non-NPU T_nat stars, minimal r = 2; 413 two-substars with meeting planes (dim cap 1) and 275 with skew planes. |
| 5711 |  | Text-ready NPU and FSB statements | `PROVEN_AND_IMPLEMENTED` | Text-ready NPU and FSB statements in docs/audit/SELECTION_NPU_S86.md (generated from PR-SEL86 and the certified rows); labelled definitions, not adopted premises. |
| 5712 |  | Register Block B operations | `PROVEN_AND_IMPLEMENTED` | 9 Block B operations registered (ops86.tsv; CCDRFinitePathSession86Operations; coverage manifest test). |
| 5713 |  | Independent Python cross-check of Block B | `PROVEN_COMPUTER_ASSISTED` | check_independent86 I4 (DEG maxima re-enumerated in Python) and I7 (gate re-evaluation): 12/12 PASS (2.8 s). |
| 5714 |  | Typed-graph update for Block B | `PROVEN_AND_IMPLEMENTED` | Typed graph v21: SEL86 nodes (sel_native86 NO_GO_SCOPED, FSB/NPU/MAX_INSTABILITY as EXT, TARGET_SHAPED). |
| 5715 |  | Falsification watch for Block B | `PROVEN_AND_IMPLEMENTED` | Falsification watch: no selector use of A3/NPU in a builder (verifier R7 source audit), no FSB adoption, no symbolic claim from census rows. |
| 5716 |  | Narrative/evidence check for Block B | `PROVEN_AND_IMPLEMENTED` | Rule 24: verifier narrative checks on the Block B rows (28/28 PASS). |
| 5717 |  | Statistics and comparator-isolation audit for Block B | `PROVEN_AND_IMPLEMENTED` | Comparator isolation: no Block B operation reads Session86Comparator (verifier source audit); all counts reported (rows 5697, 5710). |
| 5718 |  | Literature provenance for Block B | `PROVEN_AND_IMPLEMENTED` | Literature: Kempf-Ness (1979), Kirwan (1984), Mumford-Fogarty-Kirwan GIT, Ness (1984); used as context only, no theorem step relies on them (DEG proved by enumeration). |
| 5719 |  | Decision packet for [SEL] | `PROVEN_AND_IMPLEMENTED` | [SEL] decision packet in SELECTION_NPU_S86.md: NPU proved equivalent to A3; not native over I86^{<=3}; FSB conditional only; adoption NOT YET (AD-64). |
| 5720 | ★ | Block B summary | `PROVEN_AND_IMPLEMENTED` | Block B summary: [SEL] = NO_GO_SCOPED[I86^{<=3}] with NPU theorem, DEG theorem, FSB conditional, building form and propagation certified on U86-BLD. |
