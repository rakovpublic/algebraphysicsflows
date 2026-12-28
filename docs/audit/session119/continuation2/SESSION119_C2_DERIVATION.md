# Session 119 C2 — source-conditional local normal jets

## 1. Scope and actual parent data

This continuation uses the parity rule quoted in Synthesis §21.9.3 / CCDR §3.7.3, **conditional on the retained orbifold sector**. It does not identify an orbifold model with the native P7 fold, select the OP20 sign, or infer a normal Dirac operator from the source's zero-mode assertion.

Let `S=C⁴` be the ordinary spin representation dictionary and `Γ=γ⁵`, with `Γ²=1` and two-dimensional ± eigenspaces. Let `E` be any untouched complex coefficient vector space. It is **not** declared to be the physical family space, raw P7 cochains, a Spin closure, a single-seed module, or the multiplier algebra. Put `S_h=ker(1−hΓ)`.

In a local normal coordinate around one fixed point, the smooth retained parity condition is

`ψ(y)=ε Γψ(−y)`, where `ε∈{+1,−1}`.

This uses the written ordinary parity in a fixed local spin dictionary; it does not identify its projectors with the unrecovered overlap/Ginsparg–Wilson field projectors or operator domain. This is a local statement. A global second endpoint, periodicity/twist, radius, physical regularity/operator domain, represented pairing and a normal evolution/zero-mode law are not supplied by this equation.

## 2. D87 — complete allowed finite jets, not just a boundary value

Differentiating `k` times and evaluating at zero gives

`Γ ξ_k = ε(−1)^k ξ_k`, with `ξ_k=∂_y^kψ(0)`.

Consequently the order-`q` retained jet space is exactly

`J^q_ε(E) = ⊕_{k=0}^q (S_{ε(−1)^k} ⊗ E)`.

**Necessity** follows directly from the chain rule; the sign comes from differentiating `ψ(−y)`.

**Sufficiency for every finite jet** is constructive. For any tuple satisfying those equations, set

`ψ_q(y)=Σ_{k=0}^q (y^k/k!) ξ_k`.

Its derivatives at zero are precisely the prescribed `ξ_k`, and

`εΓψ_q(−y)=Σ (y^k/k!) ε(−1)^kΓξ_k=ψ_q(y)`.

Thus no further finite-order local smooth constraint follows from the parity rule alone. This is a local polynomial realization, not a claim that an arbitrary polynomial satisfies an unknown global physical boundary problem or source field equation.

For finite-dimensional `E` of dimension `m`,

- `dim J^q_ε(E)=2(q+1)m`;
- value trace `tr₀(ξ)=ξ₀` maps onto `S_ε⊗E`;
- `ker tr₀=⊕_{k=1}^q S_{ε(−1)^k}⊗E`, of dimension `2qm`.

The exact kernel is exhibited, not inferred merely from subtracting dimensions. Choose arbitrary higher components and set `ξ₀=0`; every zero-trace tuple has exactly this form.

At the fixed point, the opposite-chirality **value** vanishes. For a smooth parity extension the retained-chirality **first derivative** vanishes, while the other first-derivative chirality remains free. These are consequences about smooth local jets. They do not establish an `H¹` Neumann trace, a self-adjoint extension, a physical mass gap, or elimination of the higher normal tower.

In particular, zero boundary value does not mean zero field, and a single chirality at the value trace does not prove a single surviving full off-shell field.

## 3. D88 — normal derivative, exact splitting and truncation

For `q≥1`, ordinary differentiation induces

`δ: J^q_ε(E) → J^{q−1}_{−ε}(E)`,

`δ(ξ₀,ξ₁,…,ξ_q)=(ξ₁,…,ξ_q)`.

The target sign is forced: `ε(−1)^{k+1}=(−ε)(−1)^k`. There is **no factorial multiplier**, because the tuple stores derivatives, not Taylor coefficients.

The unique zero-value lift of a derivative jet is

`ι₀(η₀,…,η_{q−1})=(0,η₀,…,η_{q−1})`.

It has the required original parity and satisfies `δι₀=1`. Conversely,

`ι₀δξ=ξ−j₀tr₀ξ`,

where `j₀` inserts the value as a constant jet. This proves both surjectivity and the complete kernel description:

`0 → S_ε⊗E --j₀→ J^q_ε(E) --δ→ J^{q−1}_{−ε}(E) → 0`.

Moreover `δ` restricts to an isomorphism from `ker tr₀` to the opposite-parity jet space, with inverse `ι₀`. The maps are local finite-jet maps, **not** an inverse of any asserted source Dirac operator or a global integration prescription.

For `0≤r≤q`, let `τ_r` discard derivative components above degree `r`. It preserves `ε`. Whenever both sides are defined,

`δ τ_r = τ_{r−1} δ`.

Two derivatives restore the original parity and shift by two components. The kernel of value trace need not be preserved by one derivative: a zero-value jet with `ξ₁≠0` has derivative value `ξ₁`.

These facts explain why a demand that every normal operator preserve the *same* parity sector, or a replacement of all profiles by their boundary value, would require extra physical justification. They do not determine which composed Dirac/pairing law the source actually uses.

## 4. Exact concrete construction in the existing architecture

New production class: `groupimp/src/main/java/mathematics/jordan/Session119SourceFoldJets.java`.

Integration remains in the existing `CCDRSession119Operations.Structural` owner, attached through the existing `ConcreteMathematics.localCarrierDescent` chain. Typed input/output carriers are `SourceOrbifoldParityJetInputS119C2` and `SourceOrbifoldParityJetsS119C2`. The single registered operation is `source-orbifold-parity-jets-s119-c2`; normal Session105 MathTool/AlgebraFlow transfer and Session107 typedgraph discovery are used.

The ordinary matrix convention reuses `Session96Chirality.g5()` with `γ⁵_L=−γ⁵_E`, exactly the ordinary convention used by S113. No Clifford engine is rebuilt. The unrelated conditional internal frozen-lift/background premises of S113's *assembled* Weyl object are not imposed on this local spin-dictionary calculation. No physical Weyl bundle is thereby claimed.

At each derivative degree the builder computes

`C_k=1−ε(−1)^k Γ`, `I_k=ker(C_k)`,

`R_k=(I_k†I_k)⁻¹I_k†`, `Π_k=I_kR_k=(1+ε(−1)^kΓ)/2`.

These are ordinary dictionary coordinate maps. Their adjoint/projector uses that dictionary, not a recovered physical kinetic pairing. Raw-jet `project` is explicitly a **mathematical parity projection**, not a physical-admission operation.

`Result` and `Jet` constructors are private. The builder validates the sign/order, every actual matrix shape and every derivative constraint. Jets retain their exact parent identity. Inclusion/coordinate recovery, trace, differentiation, zero-trace lift and truncation have checked actual source and target parents/parities/orders. Returned matrices and derivative lists are defensive; invalid input tuples are rejected rather than silently repaired by projection.

Only the two alternating spin-degree matrix sets are stored, independently of `q`. Dimension arithmetic is `long`; construction does not allocate a matrix of size proportional to a chosen tower cutoff. A complete tuple is stored only when a caller supplies its actual finite derivative data. No physical cutoff is selected.

All operations act columnwise on arbitrary coefficient data. The finite controls use 1, 2 and 5 columns to avoid confusing a diagnostic column count with an adopted physical family three.

## 5. Frozen affected acceptance contract

New controls are in `Session119SourceFoldJetsTest`; they construct a fresh `ConcreteMathematics`, but do not call predecessor fixtures, tests, `run` or `main`. Borrowing the old stateless JSON string formatter does not replay a mathematical acceptance.

The controls cover both parity signs and orders 0, 1 and 4; complete per-degree kernels/retractions/projectors; arbitrary coefficient columns; inclusion and recovery; derivative codomain and absence of factorial multipliers; repeated derivatives; constant/zero-value splitting and inverse maps; truncation commutation; positive nonzero higher jets with zero value; local realizing-polynomial samples; actual bad parity, parent, order and shape rejections; discovery/private constructors/defensive data; and a factored large-order descriptor without order-sized allocation.

The independent driver imports no predecessor acceptance. It reconstructs the ordinary chirality representative, degree selectors, matrices, tuple maps, split inverse and polynomial values using only Python exact fractions. Parent-dictionary comparisons, new mathematical comparisons and administrative checks are counted separately. The general claims in §§2–3 are proved analytically; finite controls are not extrapolated into universal physical results.

Static construction precedes a distinct `S119C2K0` freeze. Its as-used manifest binds source, integration, controls, driver, proof, source evidence, records and unchanged authority. There is then one new selected Maven class and one combined independent invocation, with no automatic retry. Original S119K0, accepted S119C1K0 and predecessor cohorts are not rerun. Runtime outcomes belong to `VERIFICATION_S119_C2.json`, not to an edited post-acceptance version of this frozen proof.

## 6. Physical conclusion remains open

D87 and D88 are source-conditional local normal-parity results. They do not recover `D_CDT`, identify the source coefficient `K`, compute actual leakage or variation, prove either physical admission inclusion, select a physical scalar coefficient domain, or discharge global same-object closure. Their positive mathematical content must not be used to bypass the priority order in the accompanying source-recovery report.
