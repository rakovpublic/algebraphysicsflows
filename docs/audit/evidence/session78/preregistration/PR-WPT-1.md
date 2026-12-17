# PR-WPT-1 — Whitney-path transport for S10: trace-form complement, decorated path, phase covariance, transport, holonomy

Operation: `CCDRFinitePath.whitney-transport-78`; tasks: T4366, T4367, T4368, T4369, T4370, T4371, T4373, T4375.

Session 78 pre-registration (prompt section 0.9: S78-PREREG commit, strict ancestor of every result commit; first parent f4cdfe22 = live public HEAD, second parent cd82deed = verified Session 77 bundle tip). Written before any Session 78 implementation code exists and before any statistic below is evaluated. Never edited after its result is known: revisions are new files with new ids. Infrastructure known before registration (disclosed): Session 69-77 objects (W = C^16 bi-Cayley Peirce-1/2 triple, k = so(10)+u(1) (46), so(10) (45), g'' (12), Stab_k(p) (13), frame e1, e2 (q-colinear weight pair), f1, A0 = C^10, q (covector-valued, S77), Phi, real structure c, S77 isotropy strata, S77 composite connection and carriers, S77 6Y lattice), the audit findings L1-L10 of the S77 audit, and the expectations written in the prompt. Toolchain probes only reproduced previously certified facts. Provenance (section 0.10): each principle is a test hypothesis and not a native constraint. AD-13 structural mode applies.

## Definitions (fixed before computation)
- h = Stab_k(p) (13), k (46). Forms: B_W(X, Y) = Re Tr_W(XY); B_A0 (A0 representative); B_WA = B_W + B_A0; the Killing form of k (degenerate on the centre). The sign convention (-Re Tr positive) does not affect orthogonality.
- Edge path (X23a, AD-2): x(t) = (1 - t) x_v + t x_w, with decorated projective image [x(t)] in P(l) under A1 + A3.
- Phase test: replace x_w by lambda x_w (lambda in C*). Decide whether [x(t)] changes as a set. Gauge test: does affine interpolation commute with independent vertex gauge transformations x_v -> g_v x_v (g_v in K), or only with global g?
- Connection: the canonical K-invariant connection on K -> K/H with horizontal space m (B_W-orthogonal complement). Transport = horizontal lift. Torsor T_vw = {g : g p_v = p_w}.
- Holonomy: restricted holonomy algebra of loops in P(l) via Ambrose-Singer (span of the curvature [X, Y]_h for X, Y in m tangent to P(l), closed under brackets). Full holonomy algebra of K/H = span [m, m]_h closure. Loop families: plaquettes of A1+A3 configurations on [3,3], [4,3], [4,4] (and [5,4]) with labels on l. Holonomy phases are reported as exact Bargmann invariants; angles are NUMERICAL.

## Competing outcomes
- CP-1: the B_W complement is Ad(h)-invariant, direct and unique for B_W / CP-2: the form is degenerate on h. Comparison: m_W = m_WA = m_Killing / they differ inside the S77 family Hom_h(m, h) = 2.
- PH-1: the projective path is independent of representative phases (up to reparametrisation) / PH-2: it depends on the relative phase arg(lambda), so a representative / phase convention is a non-native premise. GC-1: covariant under local gauge transformations / GC-2: only under global K.
- TR-1: the horizontal lift exists, is unique for fixed path and initial point, and its endpoint lies in T_vw / TR-2: fails. EP-1: endpoint data alone determine the transporter / EP-2: no (the path is an input). S76 U: canonical transvection exp(m) / one torsor representative only.
- Holonomy: H0 trivial / H1 Abelian u(1) (central generator identified) / H2 non-Abelian subalgebra of g'' / H3 leaves h / other. Structure group H (13) is reported separately from the restricted holonomy.
- AD-8: S10 NATIVE (derivation_mode=COMPOSITE) only if (a)-(d), including phase / gauge covariance, all hold. Otherwise the exact conditional object is named.
