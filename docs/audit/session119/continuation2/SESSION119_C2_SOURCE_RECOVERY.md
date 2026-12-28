# Session 119 C2 — actual-source recovery and physical-admission boundary

## Finding

**The examined authorized material names a simplicial overlap construction, but does not provide enough represented data to identify the actual `D_src`, its complete off-shell/operator domain, pairing and global boundary realization.** The physical coefficient `K` is consequently not recovered. Actual LEAK119 and C1 variational outputs are **NOT COMPUTED**, not zero.

One genuine normal-profile restriction is recoverable: the source-conditional orbifold parity. Its local smooth-jet consequences have now been proved and implemented without selecting any normal operator or discarding higher normal derivatives. This does **not** establish physical admission, family three, scalar exclusivity or the same-object SM theorem.

This is a bounded source-recovery result, not a fixed-law independence theorem, an impossibility theorem, or a claim that every completion of the source fails. No new physical premise or adoption is made. AD224–237 remain effective; no AD238 is allocated.

## 1. Source evidence and limits

Primary inputs are `uploads/Synthesis_v3_9_EN(3).docx` and `uploads/CCDR_v7_10_EN(1).docx`. The accompanying source-evidence JSON binds their complete SHA-256 values, relevant document parts, exact paragraph text and paragraph-text hashes. Paragraph numbers below are **one-based XML paragraph ordinals**, not page numbers. The navigational keyword index does not prove absence or independence.

The full XML inventories contain 852 and 865 main-document paragraphs respectively. They disclose no OMML equations, drawings, embedded objects, tracked additions/deletions or nested paragraphs; foot/endnotes and comments were inventoried too. This checks that the relevant equations were not silently omitted as embedded objects. It is not itself a mathematical proof of source underdetermination.

The ten-page uploaded derivation manuscript was also read as a historical supplemental audit, not promoted into a new source axiom or independent authority. It did not recover the missing actual operator/domain packet.

### 1.1 The most explicit operator instruction is a construction programme

Synthesis §21.2.7, paragraph 597, says:

> Construct the lattice Dirac operator D_CDT on T using the overlap operator (Neuberger 1998) adapted to simplicial geometry (Becher–Joos 1982).

This specifies a programme and references, not the particular adapted represented operator. The examined passage does not supply the simplicial spinor carrier, kernel stencil, geometric weights, spin transports, overlap parameters and sign prescription, nor a map from those data to the labelled P7 source fibres used in S119. Citing overlap and simplicial geometry does not perform that adaptation or identify its field domain.

Synthesis §21.2, paragraph 577, expressly says:

> The stages below summarise the architectural commitment; full derivations are kept out of the main synthesis body and live in a companion technical document.

That referenced full construction was not recovered from the examined authorized inputs. This is the concrete next source to recover, rather than a licence to choose an operator that preserves `U`.

### 1.2 A schematic spectral action does not identify the represented coefficient

Synthesis §21.2.4, paragraph 588, displays `S = Tr(f(D/Λ)) + ⟨Jψ,Dψ⟩`, with the proposed substitution `D → D_CDT` in paragraph 589. Paragraph 589 identifies `J` as charge conjugation and `ψ` as the fermion multiplet, and asserts the desired spectral-action interpretation. It does not give the represented antilinear map, pairing matrix/measure, admissible field space, or integration-by-parts/operator-domain data needed to turn the notation into this continuation's coefficient `K`.

Synthesis §21.5, paragraph 637, explicitly treats `F = C ⊕ H ⊕ M₃(C)` as an input. An algebra name alone is not its full physical Hilbert representation, real structure, field domain or finite/spacetime operator.

The propagator notation in §21.2.6, paragraph 593, does not remedy these missing definitions. The UV “boundary conditions” in §21.2.5, paragraph 591, are conditions for running gravitational/gauge couplings, **not spatial fermion boundary conditions**.

### 1.3 The source itself excludes identifying the prototype graph with the actual overlap law

CCDR §20.5, paragraph 671, labels the 96-node graph construction `PROTOTYPE_ONLY` and distinguishes its symmetric graph approximation from the required full anti-Hermitian Dirac structure and CDT C-phase/Neuberger-overlap calculation. The exact paragraph is retained in the evidence JSON.

Therefore the already useful graph energy, label incidence and graph diagnostics cannot be relabelled as `D_CDT`. Their successful mathematical checks do not authorize that substitution.

### 1.4 The recoverable normal restriction

Synthesis §21.9.3, paragraph 659, gives:

> the orbifold parity P : ψ(y) → ε_5 γ⁵ ψ(−y)

and claims a surviving massless chirality. CCDR §3.7.3, paragraph 136, supplies the corresponding closed/orbifold-fibre discussion. The mathematical restriction used here is explicitly the **retained orbifold sector** `Pψ=ψ`; its relation to native P7 folds remains source-conditional, not newly adopted.

The parity rule constrains smooth local profiles, but by itself does not specify a normal zero-mode equation, a global spin/twist choice at the second fixed point, a complete operator realization, or the physical coefficient-factor domain. Both signs are retained: Synthesis paragraph 670 and CCDR paragraph 151 leave the sign-selection issue as OP20.

## 2. Recovery matrix

| Required datum | Recovered content | Unrecovered identification needed for the user's test |
|---|---|---|
| `D_src` / `D_CDT` | Overlap-on-simplicial-CDT programme | Actual represented adaptation, or a complete symbolic construction with typed inputs and source provenance |
| Spacetime carrier | CDT triangulation named | Site/simplex/cochain spinor realization and source-to-P7/internal-domain map |
| Off-shell field space | Fermion multiplet and orbifold discussion | Complete admissible sections/profiles, coefficient factor and constraints before equations of motion |
| Pairing and `J` | Bracket notation; `J` named charge conjugation | Matrix/measure, actual antilinear map, dual convention and boundary contribution |
| Operator domain `𝒟(D_src)` | No complete realization recovered | Analytic/discrete domain, regularity, endpoints/seams and compatibility with the represented law |
| Boundary data | Local retained orbifold parity | Global endpoint/twist/spin realization; UV running data are not a substitute |
| Normal profiles | Alternating chirality of smooth local normal derivatives | Actual normal operator, its kernel and the justified physical truncation, if any |
| Scalar coefficient domain/arrows | Higgs/spectral-action assertions | Actual off-shell coefficient domain and required physical arrows, not multiplier algebra by assumption |

“Unrecovered” is a finding about the examined material, not an assertion that no suitable operator can exist.

## 3. Existing implementations checked — none silently promoted

- `CDTSimplicialSlab` realizes finite all-degree Kähler–Dirac cochains with supplied weights. Its own scope is not a physical spin-1/2 carrier identification.
- `FiniteAlgebraFieldAction.cdtSimplicialFrameOverlapCertificate` supplies a **2D, closed/time-periodic triangle-spinor** model with supplied geometry, links and spin seam. It is not the missing authorized 4D source adaptation or its identification with P7.
- `NativeFiniteDirac` is a finite Dixon-sector construction, not the spacetime CDT overlap operator. `FiniteDiracSpectralAction` likewise uses supplied finite data, not a recovered physical source domain.
- `SpinDirac` constructs a formal continuum operator from a supplied atlas/equipment; the actual source atlas/domain is not derived by calling it.
- S116's first-jet source-Clifford construction and S117's canonical product/Fourier normal construction retain their supplied-equipment scope. S117's selected normal operator is not substituted for the actual source law.
- S119's labelled P7 vertices encode the algebraic source graph. No authorized identification of those labels with CDT simplicial sites and their fermion fields was recovered.

This inventory preserves useful implementations while preventing a false same-object identification.

## 4. Why `K` is still unidentified

A conditional finite-dimensional type dictionary makes the missing step explicit. If, in a fixed basis, `Jψ=M conjugate(ψ)`, the pairing is `u†Gv`, and the source operator is an actual matrix `D`, then

`⟨Jψ,Dψ⟩ = ψᵀ M† G D ψ`.

Thus the unprojected bilinear coefficient is `L=M†GD`, not `D` by notation. For Grassmann-odd fields the effective coefficient is antisymmetrized, with normalization fixed by the action convention. For a differential operator, the transpose/dual also includes integration by parts and its boundary/domain terms. None of `M`, `G`, the actual represented `D` and the required common domain is recovered here. This dictionary is **not** an identification of the source with any C1 action coefficient.

The graph/counting/intrinsic pairings already available in code are mathematical structures; no source provenance has promoted them to this physical pairing.

## 5. LEAK119: available test, unavailable actual input

Keep the annihilator separate from the Dirac operator: write it as `D_ann`, with `ker(D_ann)=im(I)`. If an actual source law is justified to have the local first-order form `Σ B^μ ∂_μ + C`, its moving-profile comparison is

`D_ann D_src(Iφ) = Σ(D_ann B^μ I)∂_μφ + D_ann[Σ B^μ(∂_μ I)+CI]φ`.

Independent admissible first jets give the familiar necessary-and-sufficient vanishing conditions at that scope. The moving-profile term is not optional. But the named overlap operator is generally nonlocal: an exact first-order local representation cannot be assumed from its name. On an actual discrete site-spin realization one would instead check the actual mixed blocks `D_ann,v (D_src)_{vw} I_w`, with the correct input/output domains. A continuum first-jet replacement requires its own justification.

**No actual `B^μ`, `C`, `D_ann B^μ I`, constant-profile `D_ann CI`, moving-profile coefficient, or C1 variational coefficient is computed in this continuation.** The missing input is not replaced by a diagnostic operator, a graph energy or an operator designed to preserve `U`.

## 6. Positive implementation: exactly what the parity supplies

For smooth retained local profiles and arbitrary untouched coefficient factor `E`, differentiation gives

`[1−ε₅(−1)^k γ⁵] ∂_y^kψ(0)=0`.

The accompanying derivation proves the converse for every finite jet by an explicit realizing polynomial. A complete order-`q` local jet has `2(q+1) dim(E)` coordinates, with a `2q dim(E)` zero-value-trace kernel. Normal differentiation maps it to the **opposite-parity** order-`q−1` jet space. It is not a chosen normal Dirac law.

The registered `source-orbifold-parity-jets-s119-c2` operation constructs these exact constraints, inclusion/retraction maps, derivative and truncation maps in the existing Algebra → concrete owner → MathTool/AlgebraFlow/typedgraph architecture. No physical family factor is selected and no normal tower is deleted. Its finite verification is reported separately from the source-recovery finding.

## 7. Five-priority reconciliation

1. **Actual source recovery:** examined and recorded; actual operator/domain/pairing packet remains unrecovered. Local parity recovered at source-conditional scope.
2. **Actual leakage and variation:** **NOT COMPUTED**. No zero-leakage, nonzero-leakage or physical Schur result is claimed without the actual law and coefficient identification.
3. **Physical admission:** neither `V_phys⊆U` nor `U⊆V_phys` is derived. A retained boundary chirality and a local jet space do not supply either internal-family inclusion. Full Spin closure, a single seed and the multiplier algebra remain mathematical alternatives, not adopted physical domains.
4. **ARR119/MOMDOM119 scalar work:** the actual common ambient coefficient tensor space, invisible kernel and whole-action descent are **NOT COMPUTED**, because the physical coefficient domain and required physical arrows are unrecovered. Raw cochains and multiplier moments are not substituted.
5. **Same-object assembly:** not attempted ahead of admission. Rank-three/common-`[B]`, scalar exclusivity and global physical assembly remain open; `T10688=UNRESOLVED_FAMILY_SELECTION`.

Original P7 `UNREPAIRED 15:0`/DNT, the fixed-`(A,J)` AD150 obstruction, native AD229 status and equipped-completion caveats are unchanged. No full `S`, `S[E]` or `physical A_source` is asserted.

## 8. Exact next source obligation

Recover the referenced technical construction or an equivalently authorized implementation **independent of the desired invariant space**: the represented simplicial overlap rule and its typed geometric inputs; the full source fermion/configuration space and its P7 comparison; pairing/`J`; boundary/spin and normal-domain restrictions; and the source coefficient-to-`K` identification. These are structural definitions, not numerical/cosmological gates.

Only then can the already implemented leakage, variational, scalar-arrow and same-object machinery answer the user's physical question rather than a substitute one.
