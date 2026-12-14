# T1301+ Six-path geometry matrix (Session 55)

**SM: NOT_DERIVED. Gates: 0/36. P1–P6: OPEN. CI: CI_NOT_RUN.** The paths are kept independent, and nothing is transferred between them.

| Question | P1 CDT–DA/O | P2 CST–DA/O | P3 CFS–DA/O | P4 CDT Two-Tier | P5 CST Two-Tier | P6 CFS Two-Tier |
|---|---|---|---|---|---|---|
| Curved extension on R×S³ constructed | yes, as a product (D_tot² = D_M²⊗1 + 1⊗D_F² exact) | no — OPEN | no — OPEN | no — OPEN | no — OPEN | no — OPEN |
| Finite carrier / representation depends on curvature | no (curvature only in D_M) | — | — | — | — | — |
| Bundle realisation | trivial bundle S³×W (any connected G), scalars forced to R | — | — | — | — | — |
| OP20 / hypercharge datum from geometry | NO_GO (scoped, extended): 330 odd words, 0 traces | — | — | — | — | — |
| Weak premise from isotropy | CONDITIONAL (external so(4), not carrier; circle) | — | — | — | — | — |
| Higgs degeneracy lifted by curvature | NO_GO (scoped) | — | — | — | — | — |
| Generations from Hopf index | native 1; 3 supplied | — | — | — | — | — |
| Radion (curved internal fibre + flux) | CONDITIONAL (radion-only) | — | — | — | — | — |
| Status | OPEN | OPEN | OPEN | OPEN | OPEN | OPEN |

**Shared, path-independent theorem.** Every principal bundle with connected structure group over S³ is trivial, and S³ is parallelizable. Each path could use this fact, but it produces no path-specific result.

## §OP20

The sign of the normal and every curvature or spectral invariant of S³ act as scalars on the finite factor. Because S acts only on the finite factor, Tr(A⊗B) = TrA·TrB, so every S-odd product word has a vanishing trace.
This is computed exactly at face 5, α = 3/4, with an independent mod-p check of all 330 odd words of the 128-dim product. In addition, η(S³) = 0 and H¹(S³;Z₂) = 0.
A physical ambient orientation would still be a global Z₂ that multiplies S-odd traces, which vanish (B55-13).
