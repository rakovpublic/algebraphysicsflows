# Cascade-history selection route (Block C, T5206–T5235)

**Terminal (T5235): CONDITIONAL_A3 on D_FOLD + H_UNIQUE; no native A3; dictionary NO_GO_SCOPED; unique history NO_GO_SCOPED under locality.**

## Fold geometry (native, exact over Q(i))

- Single fold: M(n)p is pure of the opposite chirality with annihilator r_n L; dim(L ∩ r_n L) = 4 — never an A1 edge (6/6).
- Two folds: N(m)M(n)p = g(m,n)p + ½Ψ(m,n); dim(L ∩ r_m r_n L) = 3 iff Π ∩ L = 0, Π = span(m, n), and then N = L ∩ Π^⊥ (9/9 configurations D0–D4).
- Fold-plane star: 7 pairs in one plane: all A1, one N, labels on one line (A3), 7 distinct labels. Different planes: different N (10 distinct planes in the many-to-one test).
- Π ↦ [m̄ ∧ n̄] is many-to-one and Session81Fold.realise is endpoint-adaptive (λ = 1, 2, 3 give different planes): no canonical fold plane of an edge.
- One-fold star: rank 5 incl. p, span mod p of dim 4: not A3, not Σ.
- Patching: two patches with different fold planes at one vertex: union not A3 (dim N1 ∩ N2 = 0).

## Readings CHR-a..f

| Reading | Compatible with A1 edges | A3 | Needs D_FOLD | Needs H_UNIQUE | Text supplies content (G6) |
|---|---|---|---|---|---|
| CHR-a single folds | 0 | countermodel | 1 | 0 | 0 |
| CHR-b fold sequence, free planes | 1 | countermodel | 1 | 0 | 0 |
| CHR-c descent (common annihilator) | 1 | by definition (R1 of A3) | 0 | 0 | 0 |
| CHR-d cascade history (D_FOLD + H_UNIQUE) | 1 | CONDITIONAL on D_FOLD + H_UNIQUE | 1 | 1 | 0 |
| CHR-e local asynchronous patches | 1 | countermodel | 0 | 0 | 1 |
| CHR-f least-occupancy order | 1 | countermodel | 0 | 0 | 1 |

## Dictionary search (predating texts)

| Source | Paragraphs | fold | A0 | both | map-verb candidates |
|---|---|---|---|---|---|
| CCDR v7.10 | 865 | 50 | 26 | 2 | 1 |
| Synthesis v3.9 | 852 | 41 | 22 | 0 | 0 |

The only map-verb co-occurrence (CCDR paragraph 9) is the idiom 'folded into the reshape'. CCDR 134 (4+1D Clifford non-chirality) mentions Clifford and folds but states no map. Quotes: PREDATING_QUOTES_S83.json.

## Premises

- **X.D_FOLD.P7** (TARGET_SHAPED, G = 110100): a canonical equivariant map from fold addresses to non-isotropic vectors of A0.
- **X.H_UNIQUE.P7** (TARGET_SHAPED, G = 110100): one cascade history (one fold plane) per locality.
- Jointly sufficient for A3 (fold-plane + line-span theorems), separately not (mutation tests). Adoption NONE (AD-45 NOT YET).

## AD-45 decision packet (T5233)

- YES to both: selection becomes CONDITIONAL on two adopted TARGET_SHAPED premises; G6 still fails (no predating source); [SEL] containment necessity unchanged.
- NO: the chr route is removed; [SEL] containment necessity would then hold (52 → 52 of 52 packages) if EXT_SEDS3 / flux remain for [FAM] only.
- NOT YET (current): both premises remain EXT, adoption NONE.
