# Erratum ER-DSTRAT-1a (prospective)

- Id: ER-DSTRAT-1a. Date: 2026-12-17. Parent: S80-PREREG `3d2e84f1`. Scope: evaluation algebra of the PR-DSTRAT-1 comparator package; no class, adoption or preregistered outcome is changed.

## Corrections

1. P7 compares the stratum stabiliser with h(e1, l) (dim 14, the stabiliser of the marked line including the e1-fixing scalar), not with g'' (dim 12). The full stabiliser is the native object; g'' is its e1-fixing reductive part.
2. P4, P5 and P6 are evaluated on h0 = h ∩ so(10); P6 additionally records the anomaly of the full h (the scalar u(1) acts on W by the identity, so Tr_W ≠ 0 on every h containing it).
3. Chirality (Hom_h0(W, W*) = 0) and h0 anomaly freedom hold on every torus-containing stratum (no two weights of S+ are negatives; the so(10) anomaly of S+ vanishes); these properties are recorded as shared, not line-exclusive.

## Effect

The package computed in `CCDRFinitePath.sigma-sm-80` (rows 14698) uses these definitions. With them the joint package is shared by 6 torus-stable types (Sigma_SM multiple). The PR-DSTRAT-1 file is unchanged; this erratum is the only correction.
