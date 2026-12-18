# Errata to Session 85, issued in Session 86 (T5686–T5689)

The Session 85 record (tags S85-PREREG … S85-FINAL, tree of 2989e8b7) is not changed. These errata take precedence over it from Session 86 on.

## F1: NPU, the moment-map row and A3 (T5686)

**Source.** `Session85Selection.momentMap85` (`moment-map-85`). For each frozen form (0 = H-STD, 1 = H-DIAG12345) and each of the 84 U83 T_nat stars, it sets `eq := (tr μ² = (6/5) r²)`, which is equality in the triangle bound. It then counts agreements of `eq` with `s.v.a3` (S83 A3), `s.v.line` (LINE) and `equalPlanes` (all projectors P_i equal).

**Summary rows (OPS_ROWS_S85.json, verbatim):**

| row | form | #stars | eq = A3 | eq = LINE | eq = equal planes | norms 6/5 | #μ = 0 |
|---|---|---|---|---|---|---|---|
| 15562 | 0 | 84 | 84 | 84 | 84 | 84 | 0 |
| 15562 | 1 | 84 | 84 | 84 | 84 | 84 | 0 |

The witness row `35562` (form 0) is: tr(P₁P₂) = 1, ‖μ‖² = 14/5, bound 24/5, rank{p, y₁, y₂} = 3.

**Withdrawn.** SELECTION_U85CX_S85.md said: "The equality locus (equal planes) is strictly smaller than the S83 rank-2 A3 locus; the two differ". This contradicts rows 15562 and is withdrawn.

**What the witness shows.** u₁ = e₁∧e₂, u₂ = e₁∧e₃ has two distinct planes and rank 3. It is non-A3 and non-equality at once, so it is consistent with the equivalence and is not a counterexample.

**What the rows show.** On each of the two frozen forms, the four predicates (triangle equality, equal planes, A3, LINE) agree on all 84 tested stars. This is census evidence only. It is not a proof for arbitrary r, for other stars, or for other Hermitian forms. The all-r symbolic proof is the obligation of T5696, and the moment-map equivalence stays conditional on each frozen positive H.

## F2: Stream T frame (T5687)

`TT_DERIVED[S-FRAME]` (CCDR_DIMENSIONAL_TRANSITION_S85.md, TT-3 row S-FRAME) is relabelled `TT_CONDITIONAL[frame]`, because the predating text does not fix the frame. Stream T overall stays `N_PRESCRIBED_ONLY`. The frame reading is not a selector, and HC is unchanged.

## F3 / F10: X_GAUGE scope and the ISO_CARRIER label (T5688)

- **X_GAUGE.** The S85 no-go is relabelled `NO_GO_SCOPED[U85-CX × TR85]`. The assignment-dependent rows (ASSIGN-0 / ASSIGN-BETA) are kept. Tits-building projections are a new candidate route, tested in Block D.
- **ISO_CARRIER.** It has one stable label from Session 86 on: `NO_GO_SCOPED[CM-ISO]` (not derived). The countermodel CM-ISO is the native non-isotypic Clifford-module carrier S⁺ ⊕ S⁻ (`iso-carrier-85`). Never adopted (AD-64 NOT YET). The S85 phrasings "NO_GO_SCOPED[U85-CX]", "conditional" and "open" are replaced by this label.
- **Closure.** Where the S85 closure was "blocked" only because an operation was missing, this is reclassified as an implementation gap. Session 86 implements the frozen finite I86^{≤3} closure (PR-CL86).
- **G_min.** The unbounded raw G_min k = 7 search is retired.

## F4 / F5 / F8 (T5689)

- **F4.** The S85 k = 5 little Weyl group result is relabelled `PROVEN_COMPUTER_ASSISTED_MODULO[Springer–Vinberg]`. It was |Z_W(w)| = 600 with 48 reflections, identified with G16 by citation. The label stays until the normaliser and reflection action are realised natively (T5771).
- **F5.** The S85 rejection of the ambiguous k = 4 candidate rested on modular rank screens. It is suspended. T5772 either supplies an exact left-null certificate or reopens the candidate.
- **F8.** Three-column counting is recomputed from the rows: evidence change (new proof or data), scope change (same evidence, different universe) and relabel (same evidence and scope, different status word). Inventory renaming is none of these. The S85 claim of "0 evidence changes" is repeated only after the R85 rows have been reproduced (T5813).

## F9: OG⁺ (record)

PR-I85 already made the base OG⁺(5,10) = Spin(10)/P5 native. AD-62 promotes only the PR-FAM86 bundle list, not arbitrary twists.
