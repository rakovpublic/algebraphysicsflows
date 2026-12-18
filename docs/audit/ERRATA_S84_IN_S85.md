# Errata to Session 84, issued in Session 85 (T5516–T5519, R7 in T5515/T5672)

The Session 84 records (commit 1bb59aba, `SST84_RESIDUE_REDUCTION_THEOREM.md`, `TASK5341_PLUS_*`) stay immutable. These errata relabel; they add no new premise and change no hard-core statement (AD-54).

## R1 — X_GAUGE (T5516)
**Finding.** The S84 holonomy no-go (holonomy-84, universe U84-GAU) used transporters `g_xy = exp(ω_y − ω_x)` inside one chart, the big cell of the centre p, where ω ranges over the abelian group Λ²L_p. Around any closed loop x₀ → x₁ → … → x₀ the product is `exp(Σ (ω_{i+1} − ω_i)) = exp(0) = 1`. Trivial holonomy and commutation of transporters therefore hold by construction: the transporter field is a coboundary of the 0-cochain `x ↦ exp(ω_x)`. The edge ambiguity (choice of transporter among those mapping p_x to p_y, modulo the chart) has dimension 9 as recorded by S84.
**Relabel.** X_GAUGE: `NO_GO_SCOPED[U84-GAU]` → `BLOCKED_WITH_EXACT_REASON` (no multi-chart universe in S84). Rule 20 applies from S85 on. Re-decided on U85-CX in Block E (T5606–T5614).

## R2 — ISO_CARRIER (T5517)
**Class theorem.** Let F be any finite-dimensional complex vector space and W = S⁺ ⊗ F with so(10) acting on the first factor only (an so(10)-isotypic carrier). Then (i) the S⁺-isotypic multiplicity space is F, so d₀ = dim Hom_{so(10)}(S⁺, W) = dim F = m; (ii) for every Levi l ⊂ so(10) and every l-irreducible summand λ of S⁺, the λ-multiplicity space of W is (multiplicity space of λ in S⁺) ⊗ F, so the family spaces F_λ are all canonically identified with F (aligned); (iii) W contains no S⁻ summand, so m̄ = 0.
*Proof.* Hom_{so(10)}(S⁺, S⁺ ⊗ F) = End_{so(10)}(S⁺) ⊗ F = C ⊗ F by Schur's lemma (S⁺ irreducible); restriction to l commutes with ⊗F because l acts trivially on F; S⁺ ⊗ F is a direct sum of dim F copies of S⁺ and S⁻ ≄ S⁺. ∎
**Consequence.** D0_EQ_M, F_ALIGN and SPINZ4 (S84 `DERIVED_OVER[I84]`) hold for every carrier of this class, including F = C^V (vertex sites, S84 U_fer). They are restated as `DERIVED_OVER[I85 | ISO_CARRIER]`. The hypothesis "family multiplicity enters as S⁺ ⊗ F" is registered as the Λ_gen atom **ISO_CARRIER** (to be decided in T5588). Rule 4 applies: dim F = |V| counts sites, not families.

## R3 — P_KN_DEG (T5518)
**Finding.** The S84 KN DEG rate is the S_n-symmetric product linearisation on configurations; its maximal instability is the equality case of the triangle inequality ‖Σ μ(u_i)‖ ≤ Σ ‖μ(u_i)‖ for the moment map. With equal-norm summands the equality case forces all μ(u_i) equal, i.e. all Plücker points equal, which is the A3 condition (R1 relabelling).
**Relabel.** P_KN_DEG: `TARGET_SHAPED` candidate → R1 to A3 + `CONDITIONAL_ON_PRINCIPLE[max-instability]`. Not adopted (AD-57). The exact theorem and its two-directional comparison with the S83 rank-2 A3 criterion are T5562 (moment-map-85).

## R4 — three-column counting of S84 (T5519)
Columns: **E** evidence change (new mathematics that changes what is proved), **S** scope change (same mathematics, the scope/universe of a claim changes), **R** relabel (same evidence and scope, label vocabulary changes).

| atom | S83 | S84 | E | S | R | note |
|---|---|---|---|---|---|---|
| X22 | BLOCKED | DERIVED_OVER[I84] | ✔ | | | A1 clause derivation (S84) |
| X23b | BLOCKED | DERIVED_OVER[I84] | ✔ | | | A1 clause derivation (S84) |
| D0_EQ_M | INDEPENDENT[Ufam] | DERIVED_OVER[I84] | | ✔ | | holds on the ISO_CARRIER class only (R2) |
| F_ALIGN | INDEPENDENT[Ufam] | DERIVED_OVER[I84] | | ✔ | | ISO_CARRIER (R2) |
| SPINZ4 | ELIMINABLE | DERIVED_OVER[I84] | | ✔ | | ISO_CARRIER (R2) |
| X10 | ELIMINABLE | DERIVED_OVER[I84] | | | ✔ | convention atom |
| A1 | INDEPENDENT[U83] | NO_GO_SCOPED[U83] | | | ✔ | same U83 evidence |
| N_DIST | INDEPENDENT[U83] | NO_GO_SCOPED[U83] | | | ✔ | same U83 evidence |
| X23a | INDEPENDENT[U83] | NO_GO_SCOPED[U83] | | | ✔ | same U83 evidence |
| X_GAUGE | BLOCKED | NO_GO_SCOPED[U84-GAU] | | | ✔ | vacuous single-chart (R1); reverted to BLOCKED |
| X_TENSOR | INDEPENDENT[Ufam] | BLOCKED | | ✔ | | AD-49 restricts to the algebraic part |
| P_KN_DEG | — | TARGET_SHAPED (new) | | | ✔ | R1 to A3 (R3) |
| all other atoms | unchanged | unchanged | | | | |

Only X22 and X23b are evidence changes. Totals: E 2, S 4, R 6.

## R7 — reproduction set and no-hardcode list (T5515, T5672)
`reproduce84.sh` ran `Session84CriticalDerivationTest` plus the coverage test, whereas the S84 report quoted "Session70–84 critical tests + coverage". From S85 the reproduction script and the report use one generated list (`tools/session85/focused_tests85.txt`, generated from the test sources), and the no-hardcode audit list is generated from the operation registry (`tools/session85/ops85.tsv` → implementing classes) instead of a static list.
