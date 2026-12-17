# PR-CLF-1 — Clifford multiplication, reflections, Pin/Spin lifts and X-CLIFFOLD (AD-29)

Operation: `CCDRFinitePath.clifford-fold-81`, `CCDRFinitePath.native-map-81`; tasks: T4852, T4853, T4854, T4856, T4860, T4863, T4865, T4866, T4867, T4956, T4958.

Session 81 pre-registration (disclosure as in PR-CA-1).

## Four distinct notions (no aliasing)
1. Clifford multiplication `c(n) = M(n) : S⁺ → S⁻` — a linear spinor map.
2. Vector reflection `r_n(v) = v − 2 g(v,n) n / g(n,n)`, defined only for `g(n,n) ≠ 0`.
3. Pin element: invertible product of non-isotropic vectors; an isotropic `n` (`g(n,n) = 0`) gives nilpotent `c(n)` (`N(n)M(n) = 0`) and is never called a reflection.
4. Spin element: even product; two-reflection lift `∝ c(n₂)c(n₁)` acting on `S⁺` by `N(n₂)M(n₁)`.
Norm/unit condition for `α + β n₂n₁`: `(α + β n₂n₁)(α + β n₁n₂) = α² + 2αβ g(n₁,n₂) + β² g(n₁,n₁) g(n₂,n₂)` — to be verified exactly as matrices; a vanishing norm gives a non-invertible element (counterexample to “every scalar-plus-bivector is Spin”).

## Tests
* T4852: for every A1 edge (all pairs, via orbit argument + exact representatives + random Spin conjugates) construct non-isotropic `n₁,n₂` with `N(n₂)M(n₁) x ∝ y`; classify the realising family and its non-uniqueness; test the same for `B ≠ 0` pairs (expected obstruction).
* T4853: for every valid realisation, `N_vu = L_x ∩ Π^⊥` with `Π = span(n₁,n₂)` non-degenerate; converse `N → Π` multivalued (dimension of the family recorded).
* X-CLIFFOLD (`X.CLIFFOLD.P7`) and the separate premise `X.FOLDNORMAL.A0` (“fold normal ∈ A₀”): G1–G6 vectors and R1–R5; default TARGET_SHAPED; adoption NONE (AD-29).
* Pre-Session-74 provenance search of CCDR v7.10 §1.1, §1.2, §3.7 in the repository history (first commit containing each cited text, its date and blob).

## Competing outcomes
Native map (registered operation from native data to A₀ / L_x / N_vu) / external identification only / conditional bridge / refuted.
