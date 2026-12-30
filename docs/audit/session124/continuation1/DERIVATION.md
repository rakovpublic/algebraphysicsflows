# S124c1 — generated source first jets and a scoped nonabelian scalar obstruction

## T15663 — the actual source-incidence first-jet domain

Let `V=S+`, `p_v` be the actual native spinors, `W=span(p_v)`, and `P_label=W_p A` their S118 split in actual pivot coordinates. Here `W_p` is a basis matrix, `A` has the pivot identity block, and `V^n` is in labelled-site order. All tangent claims are over Gaussian rationals, extended to C; they are first-order statements over dual numbers, not the existence of an integrated local flow. The finite exact-label arrows are not physical transitions with a time law.

Use precisely the S110 cone and A1 incidence equations. At every vertex, linearized purity is `β(p_v,u_v)=0`. Along an edge `xy`, its S110 mixed polarization equation has derivative `β(u_x,p_y)+β(p_x,u_y)=0`. For the determinantal equation, let `M=[L_x L_y]` be the two annihilator frames together. The actual edge has rank seven. In a neighbourhood where the rank-seven pivot minor is invertible, `rank≤7` is the vanishing of the complement Schur block, whose differential is equivalent to `C δM K=0` with bases of the left and right kernels `C,K`. A pure-cone tangent gives the frame variation by `c(δℓ)p=−c(ℓ)u`; solving modulo the annihilator is legitimate because the frame-dependent ambiguity adds a term `MZ`, killed on the left by `C`. These are the actual constraints assembled by `Session110Deformation`, not a replacement by only cross polarizations. Extending its local edge rows off the cone with any left inverse to the local cone frame gives the same **joint** affine tangent because the pure cone constraints remain included. The verifier separately reconstructs the Clifford wedges, dual polarization and frame derivatives from the original charts, then checks rank and equality conditions.

Write `E` for the assembled first-jet equations and `G=ker E ∩ {U=C A}` for the actual affine generated profile (spinors are columns). The deformed label matrix is `P_label+εU`, `ε²=0`; the fixed source relations remain exactly when `U=C A`, since the pivot block of `A` is an identity. No condition here varies the seed relations. Define `R=⊕_v Cp_v`, `H=⊕_v p_v^⊥` and `h=⊕_v(1-P_v)`. The following three spaces must not be conflated:

- Full projective configuration jets: `h(ker E)`.
- Projectivization of **admitted affine generated** jets: `B=h(G)=(G+R)∩H`.
- Jets that are simultaneously horizontal and in the generated affine profile: `B_s=G∩H`.

Every vertex and mixed edge condition comes from homogeneous equations, so independent label rescalings preserve the unconstrained profile and `R⊂ker E`. For annihilators, scaling does not change the base annihilator or its variation under its own radial direction. Thus `h` maps the affine incidence tangent into itself. Its restriction to `G` has kernel `G∩R`. It need not preserve `G`: the test is not whether some radial decomposition exists in the ambient field, but whether each component still annihilates the fixed seed relations. Explicitly

```
B/B_s ≅ G / ((G∩H) + (G∩R)).
```

This follows by taking the preimage of `B_s` under `h|_G`. A projective jet in `B` has an admitted affine lift; the horizontal chart may itself be outside the coefficient profile. No off-profile vector is accepted *as* an affine generated jet. This refines the earlier strict S124 construction; that earlier intersection was a different, valid domain, not a complete projectivization.

## T15664 — exact orbit quotient and restriction

Let `O=h({(Xp_v)_v : X∈spin(10)_C})`. Before horizontalization, every orbit velocity satisfies the full incidence equations by equivariance and lies in the fixed affine profile because `X P_label=X W_p A`. Consequently `O⊂B`, even when `O` is not contained in `B_s`. The quotient `Q=B/O` is a **complexified common-Spin orbit quotient**, not a claim that those orbits are a physical gauge redundancy. Its functorial class representatives are well-defined even though a pivot complement need not be canonical.

For a compact labelled-ray stabilizer element `g`, its projective action at the fixed tuple is `u_v↦c_v(g)^{-1}g u_v` where `gp_v=c_v(g)p_v`. The diagonal Spin action preserves incidence and the rescalings preserve edge equations. The actual Gram graph on all 16 sources is connected; for a unitary stabilizer, equality of inner products on every nonorthogonal pair forces a common character. Thus the action preserves `G` and hence `B`, `B_s`, and `O`. In particular it acts on `Q`. Infinitesimally this is the actual `X−λI` action, then exact quotient coordinates in a frame starting with a basis for `O`. The verifier computes matrices and actual brackets on every nonzero quotient; it does not identify a representation from its dimension.

For an exact-label S109 restriction arrow `f:X→Y`, pullback is `U↦U L_f^T`. All retained edge equations are pulled back, because an actual rank-seven source edge cannot be collapsed to an equal spinor label (that would give rank five), and noncollapsed edges map to edges. The horizontal chart commutes with restriction at equal labels. On affine generated profiles the restriction is precomposition by the actual inclusion of seed spans. A common Spin velocity labeled by `X` restricts to the common Spin velocity labeled by the same `X`; hence the operation descends to `Q`. The matrix multiplication `L_{gf}=L_f L_g` proves strict composition, not just equality of dimensions. These results do not assign a native reset or a dynamical vector to an arrow.

### Verified finite outcome

The exact verifier reconstructs 81 sites, 129 edge constraints (including the determinantal component on every edge), 16 source configurations, 28 catalogue maps and 42 ordered compositions. In **10 of 16** cases `B_s⊊B`. For source0 `dim G=19`, `dim(G∩R)=1`, `dim B=18`, and `dim B_s=16`. There, `dim O=18`: premature horizontal restriction drops two genuine common orbit directions. In every case with a difference, the entire loss is already accounted for by `O`: the computation gives `B=B_s+O` on this catalog, so `B_s/(B_s∩O)→B/O` happens to be an isomorphism, although `B_s→B` is not. This last statement is a finite verified equality, not a general assertion about all sources.

Only sources **4** and **10** have nonzero `Q`; their pairs `(dim B, dim O)` are `(38,37)` and `(34,30)`. These two objects have no nonidentity maps in the reconstructed label/edge category. The other 14 quotients are zero. No nonidentity arrow carries a nonzero class in this catalogue; this does not imply the physical P7 category is exhausted.

## T15665 — complete Lie image of the residual modules and the two actual circles

Source4 has a one-complex-dimensional nontrivial quotient; the actual represented compact Lie image is one-dimensional. Source10 has a four-complex-dimensional quotient whose single raw-ray stabilizer generator acts in the exact pivot-complement basis as `diag(0,−4i,0,−4i)`, so its representation splits into two trivial and two copies of the same nontrivial character. The verifier independently finds the same one-dimensional image rather than assuming a weak dimension. The two displayed nontrivial generators are in the native Clifford bivector indexing `γ_aγ_b`:

- source4: `−γ₀γ₅+γ₁γ₆+γ₄γ₉`;
- source10: `−γ₀γ₅+γ₁γ₆+γ₂γ₇−γ₃γ₈+γ₄γ₉`.

Their summands commute (disjoint orthogonal Clifford planes) and each squares to −1, so the spectra divided by `i` are integers. The exact spectra on the faithful native `S+` are, respectively, `−3:2, −1:6, 1:6, 3:2` and `−3:5, 1:10, 5:1`, with colons giving multiplicities. Each spectrum has greatest common divisor 1; faithfulness makes the period `2π` on the actual Spin circle. It follows that the quotient characters on those circles have weights `−4` for source4 and `0,0,−4,−4` for source10, and circle action kernel of order four. For source10 this circle is the full identity component of the raw ray group because its compact Lie dimension is one. Source4's circle is a subgroup; no disconnected stabilizer or larger global kernel classification for source4 is claimed. These are intrinsic integral weights relative to the displayed primitive circles, not physical hypercharge.

**Scoped no-go.** No quotient `Q` in this finite catalogue can carry a nontrivial action of a connected semisimple group via the given raw-ray stabilizer action. Differentiation into the zero or abelian image annihilates the commutator algebra, and a connected group with zero infinitesimal action acts trivially. In particular, under the specific proposed identification of the physical scalar with this orbit-reduced configuration jet and its inherited stabilizer action, no weak Higgs doublet can arise. Source10's four-complex-dimensional carrier decomposes as above and is not a doublet. The charged lines are mathematical first jets; they do not imply physical scalar dynamics. This does not rule out retaining orbit directions, a different physically admitted source/domain, compensated symmetry, or a separate scalar construction derived from native evolution.

## Boundary of the next native theorem

The previous selected P7 gates are unchanged. `Session110Velocity` consumes a *supplied* admissible velocity; S124c1 computes what such velocities can look like before and after the indicated geometric quotient. Neither operation maps actual CCDR pre/post reset states with local asynchronous one-dimension saturation to one such velocity. A physical selection result must exhibit that parent-stamped map, prove incidence and profile admission, and show whether its scalar channel retains orbit directions or uses a different carrier. If it factors through `Q` with the raw action above, the semisimple no-go applies. No change to the core, matter/family proposal, anomaly-free physical spectrum, or continuum/gauge action is claimed.
