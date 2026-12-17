# PR-THETA-82 — θ-group identification and special D-STRAT loci (AD-36)

Operations: `CCDRFinitePath.root-grading-82`, `CCDRFinitePath.theta-identify-82`, `CCDRFinitePath.dstrat-orbits-82`. Tasks T5016–T5040.



* **Identification criterion (AD-36).** A θ-group method counts for P7 only after an explicit equivariant intertwiner between the actual P7 action of Stab_C([p]) on K_p/p and the θ-representation is built from native builders and checked on every Lie-algebra generator. Candidate intertwiner: Ψ(ā∧b̄) = (N(a)M(b) − N(b)M(a))p mod p, Λ²(A0/L_p) ⊗ χ_p → K_p/p (Clifford maps of Session 81). Dimension matches alone do not count.
* **Gradings.** Root data D5, E6, E7, E8 built exactly (Cartan matrix → positive roots); Z-gradings by the coefficient of one simple root; E8 Z/5 grading by a Kac coordinate vector. Cross-check dimension lists of prompt §3.7 (E8 list read as j = ±1..±5 pieces with g0 separate). G16 (order 600, degrees 20/30) checked independently by exact group generation.
* **Orbit lists.** For each k, representatives found by an exhaustive search over a declared finite pool of coordinate subspaces (mod-p screening), then certified exactly over Q by a GL5-invariant fingerprint (stabiliser dimension, derived/central series of the stabiliser, common radical, support, U∧U, V∧U, U∧U-radical, Pfaffian-quadric span and Hilbert function, stabiliser image on U). Distinct fingerprints ⇒ distinct orbits (proved). 
* **Completeness criterion.** k = 0, 1, 10, 9: rank theorem; k = 2, 8: Kronecker–Weierstrass theorem for skew pencils with the block list enumerated; k = 3, 4, 6, 7: complete only if a proof covers every point; a literature count is a label (AD-36 default) — matching it gives CONDITIONAL completeness on the cited classification, not PROVEN. k = 5: generic modulus via G16 invariants; special strata need an implemented enumeration or are BLOCKED_WITH_EXACT_REASON. Duality k ↔ 10 − k only via a proved ρ(A)* = ρ(Aᵀ) argument plus computed fingerprints.
* **Outcome if not closed:** strongest scoped theorem + BLOCKED_WITH_EXACT_REASON naming the unclassified locus.
