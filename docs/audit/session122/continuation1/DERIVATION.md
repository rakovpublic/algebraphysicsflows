# S122 continuation1 — source-edge assembly and holonomy

Parent release: `9e3a0cdf078dc290dab8a4de0e510000f9771db9`.
This is an algebraic construction on the actual retained S109/S118/S119 graph.
It supplies no target gauge algebra, particle list, family count or full Wilson
matrix. It is **conditional on additional link, metric, grading and odd-edge
equipment**; these data are not identified with native CCDR comparisons or an
adopted physical law. Core-relative structural results and physical source
identification remain distinct. Verification epochs are recorded separately.

## 1. Data and construction (T15642)

For every actual source vertex v let V_v = Q(i)^q, with supplied positive Hermitian
G_v, G_v-self-adjoint involution gamma_v, represented antilinear M_v conjugation,
and invertible profile frame X_v. Here q means only coefficientDimension, not
q_source, a spin/internal rank or a physical family count. The existing S120 request checks J-square and
anti-isometry. Its operator slot is constructed internally as zero equipment;
**the new request has no full-operator argument**.

For each actual directed edge e=(s,t) supply:

- U_e: V_t -> V_s with U_e^dagger G_s U_e=G_t and gamma_s U_e=U_e gamma_t;
- C_e: V_s -> V_s, G_s-self-adjoint and gamma_s-odd;
- a strictly positive rational weight w_e.

No edge is deleted by assigning a zero weight. C_e=0 is a retained, legitimate
coefficient stratum. Let G=diag(G_v), Gamma=diag(gamma_v), and define

```text
(B psi)_e = psi_s - U_e psi_t
W_e       = w_e G_s
L         = G^-1 B^dagger W B
Q_st     += w_e C_e U_e
Q_ts     -= G_t^-1 (w_e C_e U_e)^dagger G_s
D_W       = Q + r L,   r >= 0.
```

All contributions are added, so parallel edges and loops would retain their full
equations. Current controls use actual existing source graphs, not invented
subgraphs. All source coefficient slots remain off-shell fields; there is no
profile or zero-mode restriction in operator assembly.

**Theorem 1.** L is G-self-adjoint, positive semidefinite and Gamma-even; Q is
G-skew-adjoint and Gamma-odd. Consequently D_W^sharp=Gamma D_W Gamma, where
A^sharp=G^-1 A^dagger G. For real m, H=Gamma(D_W-mI) is G-self-adjoint.

*Proof.* G L=B^dagger W B is Hermitian positive semidefinite. The edge grading
intertwiner gives B Gamma=Gamma_edge B and W respects Gamma_edge; taking the
weighted adjoint proves evenness of L. The paired off-diagonal contributions to
Q are precisely opposite weighted adjoints, including loops by addition. The
odd C and graded U give Gamma Q=-Q Gamma. Combining these identities proves the
last two statements. No Clifford relation, continuum symbol or physical signature
is inferred from the weaker odd-coefficient hypothesis.

The general square is **not** obtained by assuming commuting kinetic and Wilson
pieces. With R=rL-mI,

```text
H^2 = (R-Q)(R+Q) = R^2 - Q^2 + [R,Q].
```

The r[L,Q] term is retained and a nonzero control exercises it. This theorem does
not prove a spectral gap, give a sign on a zero stratum, choose r/m or adopt a
physical regulator/action coefficient.

## 2. Complete parallel kernel, not an assigned multiplicity (T15642)

**Theorem 2.** ker(L)=ker(B). Choose any computational spanning forest, and let
F_v: V_root(v) -> V_v be its ordered link product, F_root=I. Define

```text
A_e = F_s^-1 U_e F_t
E a |_v = F_v a_component(v)
Z a |_e = (A_e-I) a_component(s).
```

Then `ker(L) = E ker(Z)` and
`dim ker(L) = sum_components dim intersection_e ker(A_e-I)`.

*Proof.* The exact equality
`psi^dagger G L psi = sum_e w_e ||psi_s-U_e psi_t||^2_(G_s)`
implies ker(L)=ker(B), because every G_s and w_e is positive. Tree-edge equations
uniquely express each psi_v as F_v a_root. Every remaining edge imposes exactly
(A_e-I)a=0; tree edges contribute zero equations. E is injective because its root
blocks are identities. This proves both inclusions, completeness and dimension,
including disconnected graphs and isolated vertices. With no edges the common
fixed space is the full root space, not an empty physical state.

The implementation reconstructs the full kernel, compares its dimension with
N-rank(L), and checks every generated vector. The independent verifier also uses
an opposite root/edge-order forest and a direct exact Laplacian kernel. The
forest is only a computation; **no universal physical transporter is selected**.
Positive weights affect L but not this kernel for fixed links.

This is the graph-connection H0/parallel-section space, not a theorem identifying
zero modes with the complete physical off-shell fields, particle generations or
an eligible family functor. Cyclic holonomies are not automatically spacetime
curvature or a full P7 connection, and no face-flatness relation is silently added.

## 3. Actual endomorphism algebra (T15643)

**Theorem 3.** The algebra of block-local connection endomorphisms
`X_s U_e = U_e X_t` is isomorphic, by root restriction, to the direct sum of
simultaneous commutants of the A_e. Its inverse is
`X_v=F_v X_root F_v^-1`.

*Proof.* Tree equations force this unique extension. Substitution on a non-tree
edge is exactly `[X_root,A_e]=0`. The two maps are inverse and preserve products
and identities, so this is an associative-algebra isomorphism, not merely a
matching of dimensions. Unitarity of links makes the algebra closed under the
weighted adjoint; the root adjoint uses G_root. Every such endomorphism commutes
with L: diagonal L-blocks are scalar and each off-diagonal link or inverse
intertwines X. Equivalently, both X and its weighted adjoint intertwine B.

Production computes the entire complex commutant as an exact linear kernel and
reconstructs every basis element, checking actual edge squares and [X,L]=0.
Failed root matrices reject; none is projected into the kernel. The independent
verifier also solves the FULL vertex-by-vertex edge-intertwiner system, verifying
that no additional solutions are lost in root coordinates.

This is **not** a gauge-group or gauge-Lie-algebra classification. These
endomorphisms need not preserve Gamma, the odd C_e, J, the source profile or the
complete action. The real compact/even/action-compatible intersection remains a
separate question, for which the existing S121 engine is retained. In particular,
zero parallel sections can coexist with a nonzero or full endomorphism algebra.
No desired SM dimension is used in any kernel construction.

## 4. All-equipment naturality (T15643)

For arbitrary invertible complex T_v, use old coordinates psi=T psi' and move
all equipment:

```text
G'_v     = T_v^dagger G_v T_v
M'_v     = T_v^-1 M_v conjugate(T_v)
X'_v     = T_v^-1 X_v
gamma'_v = T_v^-1 gamma_v T_v
U'_e     = T_s^-1 U_e T_t
C'_e     = T_s^-1 C_e T_s.
```

Let S_edge=diag(T_s). Then B'=S_edge^-1 B T, W'=S_edge^dagger W S_edge, whence
L'=T^-1 L T. Moving weighted adjoints gives Q'=T^-1 Q T and D'_W=T^-1 D_W T.
The same forest gives F'_v=T_v^-1 F_v T_root and
A'_e=T_root^-1 A_e T_root. Hence both parallel and endomorphism dimensions, and
the respective geometric subspaces/algebras, are coordinate invariant. The
existing overlap functional-calculus theorem then applies in the moved frame.

Link compatibility with represented reality is NOT assumed from an isometry.
The actual defect
`R_e=U_e M_t - M_s conjugate(U_e)`
is retained. It transforms as `T_s^-1 R_e conjugate(T_t)` and is nonzero in a
complex-link control. No unresolved real/KO/measure condition is silently passed.

## 5. Composition into the existing overlap and full odd action (T15644)

A registered adapter consumes the actual assembled result and returns the
existing S122 request with the **identical** derived S120 Wilson request as
parent. The original unique-sign verification, full overlap and M-dagger-G-D odd
action engines are reused unchanged. Invalid/gapless sign certificates still fail
there; the adapter does not assert their validity or insert an identity map.

A genuinely non-site-diagonal exact control has only one active odd edge, r=0
and m=3/4. This is not a claim of arbitrary-distance propagation or continuum locality.
Then H^2 is 25/16 on its incident coefficient slots and 9/16 elsewhere. The
polynomial

```text
p(H) = (49/30) H - (8/15) H^3
```

is a candidate certificate and is checked by the existing strict-positivity sign
engine, not adopted as a premise. The resulting off-diagonal overlap, original gamma,
represented J, pairing, normalization, full source/profile frames and actual odd
Hessian are independently reconstructed from the graph/local inputs. The full
coefficient carrier is retained, including zero-mode and nonzero-mode slots.

## 6. Architecture and status boundaries

New production mathematics is only `Session122ConnectionWilson`, registered on
the SAME S120 owner via three operations:

- `source-edge-wilson-s122-c1`
- `source-edge-wilson-frame-s122-c1`
- `source-edge-overlap-input-s122-c1`

Existing exact Q(i), inertia, source/domain, action and overlap engines are reused.
No second registry, arithmetic, spectral, action-isotropy or anomaly engine exists.
Every positive control executes the actual registered MathTool/typed-flow route.
The exact typed-graph inventory is extended, not weakened.

This is controlled structural extension under AD233/234, not new author adoption.
AD230–232 and AD237 keep their effective non-adoption/provenance scopes. STRICT
remains governing and AD85's Lorentz/SPLIT_ALL clause is pending. AD238 is unused.
The local asynchronous one-dimension-at-a-time saturation rule and the operational
interpretation of q_source are unchanged. The core working assumptions are not being subjected to independent physics tests;
additional link/odd-edge equipment is simply not misreported as a core consequence.

P7 stays `UNREPAIRED 15:0 / DNT`; fixed-(A,J) AD150 remains
`12n <= rank_C(L+R-LR) <= 24n < 32n` for n>0; native AD229 induction and
completed-S-only equipment elimination remain unproved. No family-three, complete
Higgs/Yukawa selection, Lorentz construction, mirror removal, global anomaly,
physical source comparison or full Standard Model conclusion is promoted.

Original 4,096 obligations and 2,207 inherited references remain intact, with zero
new full original physical closures. The new theorems are positive conditional
structural progress; the physical terminal status remains
`UNRESOLVED_ACTUAL_SOURCE[PHYSICAL_GEOMETRY_WILSON_DOMAIN_FIELDS_J_GLOBAL_SOURCE_COMPARISON]`.

## 7. Reproduce the actual continuation gate

From the repository root, using the provisioned tools/cache (environment-specific):

```sh
export JAVA_HOME=/tmp/ccdr-java-toolchain/jdk
export PATH="$JAVA_HOME/bin:/tmp/ccdr-java-toolchain/maven/bin:$PATH"
export MAVEN_OPTS=-Xmx768m
export PYTHONPYCACHEPREFIX=/tmp/s122-c1-recheck-pycache
python3 tools/session122/verify122_c1.py \
  --evidence /tmp/s122-c1-recheck \
  --build /tmp/s122-baseline-build \
  --m2 /tmp/ccdr-java-toolchain/m2
```

Choose a NEW evidence directory. This explicitly reuses a build cache, not a clean
build; the current run recompiled three production and two test source files.
The wrapper reuses the tracked Maven runner and then executes the new independent
reconstruction, 17 corruption controls and fresh S120/S120-C1/S121/S122 replays on
that run's native exports. Every source hash is checked at launch/finish; original
authority pins remain required for the inherited verifiers. Those source bindings
are subsequently checked against actual committed blob bytes, not presumed from
matching file names. No CI, Lean, Java 8 runtime or full-module pass is claimed.

The standalone new independent reconstruction needs only its exported mathematical
input/output JSON and the tracked Python verifiers:

```sh
python3 tools/session122/independent122_c1.py \
  --export /tmp/s122-c1-recheck/maven/exports/S122_CONNECTIONS.json \
  --receipt /tmp/s122-c1-independent-new.json
```
