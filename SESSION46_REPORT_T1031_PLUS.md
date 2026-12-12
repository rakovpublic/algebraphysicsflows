# Session 46 report — T1031–T1060 (CCDR derivation audit)

**Branch** `ccdr-derivation-audit` · **input HEAD** `1985d7a4a66b2cef7e751e7444fd6b0cb26dcb37` · **date** 2026-12-12 · **SM: NOT_DERIVED** · **P1–P6: OPEN** · **gates 0/36** · **next T1061**

## Summary

* Two native CDT carriers glued across a rational face give commuting colour su(3) and weak su(2) with no supplied structure, but the module is vector-like (T1031).
* Gluing the two chiral sectors with the native parity isomorphism gives a chiral four-copy module. Its anomaly-free charges form three planes. With the supplied
  Majorana condition d₁ = 0 and a ≠ 0, the only rays are the one-generation SM hypercharge ratios (1, −3, 4, −2, 0, −6), up to an up/down swap (T1043, **CONDITIONAL**).
* Wick-compatible transport needs Q(√6) on the 16 type-changing faces (α = 3/4). The CDT combinatorics gives no global fold datum. Spinor transport is covariant on all faces.
* Two-Tier has a canonical central chirality R_u, but central charges cannot give a hypercharge on P4.
* CFS-A: certified global bracket 0.96066 ≤ min S ≤ 1.03767 at (a, b) = (1, 1/3). Separated, uniform and octahedral measures are excluded.
  On P6 with b = 0, the minimisers are correlated by one global O(3).
* Causal sets: Pfaffian P-label, time-reversal anti-isomorphism and the 2D-order census. Curved BD stays BLOCKED.

## Provenance correction

The Session 45 source **is on the remote** as `1985d7a` (parent `bb3d3f5`, placeholder author, message "upd"). It differs from the Session 45 local
commit `84399be` only in three generated reports. Those reports were stale: `coverage.py --check` failed on `1985d7a`. Session 46 regenerates them.
The Session 45 phrase "committed locally / not pushed" is therefore stale.

## Task status (T1031–T1060)

| task | original | path | status | result |
|---|---|---|---|---|
| T1031 | 4, 16, 20, 26 | P1 | PROVEN_AND_IMPLEMENTED (scoped: module vector-like) | Phi: O^sigma_eps -> O^tau_{-eps} across face 5 is an algebra isomorphism; colour (8, compact) through Phi and carrier-index weak e_i (squares -12,-1,-12) close to su3 + su2, commute, Comm(colour, weak, J) = 4; no weak singlets: the 16-dim module is vector-like. |
| T1032 | 16, 26 | P1 | PROVEN_AND_IMPLEMENTED | alternatives: unglued colours generate a 16-dim Lie algebra (extra factor); O (x) O carries non-(1,3) colour irreps (4 Casimir values, 6 invariants); glued colour Phi D Phi^-1 is a derivation of O^tau. |
| T1033 | 15, 42 | P1 | PROVEN_AND_IMPLEMENTED | census 45 faces = 20 same-type + 9 mirror + 16 type-changing; all h^2 rational squares at alpha = 3/4; lambda^2 square class 6 on type-changing faces (face 0: 3/2): Wick-compatible transport needs Q(sqrt 6); 29 faces rational. |
| T1034 | 22, 24 | P1 | PROVEN_AND_IMPLEMENTED (scoped no-go: no native global fold datum) | (1|4): 3 orthogonal axes permuted transitively by A4; (2|3): one axis up to sign; (2|3) axes coherent under T_E on 8 of 17 faces only. |
| T1035 | 15, 42 | P1 | PROVEN_AND_IMPLEMENTED | Regge T preserves the foliation only on the 9 mirror faces; T_E is a G- and g_E-isometry on all 45 faces and maps n_sigma to a positive multiple of n_tau. |
| T1036 | 38, 40 | P1 | PROVEN_AND_IMPLEMENTED | spinor transport U = Ad_TE (+) Ad_TE: Clifford covariance, isometry and Gamma-commutation on 45/45 faces over Q(sqrt 6); coherent orientation (consistent Z2 cocycle). |
| T1037 | 41, 42 | P1 | PROVEN_AND_IMPLEMENTED | 40 closed timelike hinges: Regge holonomies det 1, fix hinge, 10 traces, none trivial; Wick holonomies g_E-isometries never fixing the hinge, field Q(sqrt 6). |
| T1038 | 40, 42 | P1 | PARTIALLY_PROVEN | geometric Dirac blocks compatible only on the 9 mirror faces; tr Gamma = 0 on the 160-dim spinor space: finite index 0 structurally; continuum Dirac OPEN. |
| T1039 | 23, 5 | P1/P3/P4 | PROVEN_AND_IMPLEMENTED (no-go) | degree-3 multilinear identity dims H 6, O 5, T 0; zero and regular bimodules always admitted: the Eilenberg criterion cannot fix singlet multiplicity. |
| T1040 | 24, 38 | P1 | PROVEN_AND_IMPLEMENTED | even relabellings induce O_eps automorphisms fixing l (colour-group elements); 0 commute with colour: no native flavour symmetry from the fold frame. |
| T1041 | 27, 29, 38 | P1 | PROVEN_AND_IMPLEMENTED | four-copy module with native parity isomorphisms Psi = Ad_P: isomorphisms, commuting square, blocks 12,4,6,6,2,2; Comm(colour,weak,J,Gamma,Pi3,Pi4) = 12 = centre. |
| T1042 | 28, 32 | P1 | PROVEN_AND_IMPLEMENTED (scoped: universal Yukawa) | D0 chiral (Gamma-odd, colour/J-commuting, not weak-invariant); fluctuations = one weak doublet (8 real), weak-covariant; D0^2 = 1: no hierarchy. |
| T1043 | 31, 33, 34 | P1 | CONDITIONAL | anomaly-free set = three planes (cubic -18 a(x^2-y^2)); with Majorana d1 = 0 and a != 0: (b,c1,c2,d1,d2)/a = (-3,4,-2,0,-6) or c1<->c2 = SM one-generation ratios; a = 0 ray remains; central-only family vector-like. |
| T1044 | 12, 13 | P4 | PROVEN_AND_IMPLEMENTED | Comm(L_TT) = 16 = span R_{N_R}, centre 4; unique central symmetric involution z = +-R_u (tier swap): canonical chirality, rank e+ = 64. |
| T1045 | 11, 13 | P4 | PROVEN_AND_IMPLEMENTED | C(D) breaks z; D (+) D commutes with z, J, L_H (derivation subspace 4); W = L_H e+ chiral su(2); content 16/48 on each sector. |
| T1046 | 14, 31, 34 | P4 | PROVEN_AND_IMPLEMENTED (no-go: no hypercharge on P4) | classifier 17/6/69, colour^3 0, 16 doublets; Majorana slice 2-dim lepton-neutral, cubic identically 0; 4 triplets share one central charge in e- (u_R, d_R inseparable). |
| T1047 | CFS-A | P3 | PARTIALLY_PROVEN | certified bracket 0.96066 <= min S <= 1.03767 (a,b) = (1,1/3): exact 30-point rational witness and Delsarte-Yudin witness verified by Sturm sequences; Dirac, uniform, octahedron and all separated configurations excluded. |
| T1048 | CFS-B | P3 | PROVEN_AND_IMPLEMENTED | L is C^0 with a kink at c*: slopes 0 and 32ab(a+b)^2; Lipschitz 16(a^2+b^2)(a+b)^2; separated configurations have 2N flat directions; minimiser has interacting pairs. |
| T1049 | CFS-E | P6 | PROVEN_AND_IMPLEMENTED (b = 0); PARTIALLY_PROVEN (0 < b < a) | L_TT = L+ + L- + (s+ - s-)^2/128 on actual 128x128 chains; b = 0: minimisers = correlated 2-design pairs, locked by one global O(3) (32a^4/3); 0<b<a separated configurations decouple. |
| T1050 | CFS-F | P3/P6 | PARTIALLY_PROVEN | Legendre coefficients f5,f6,f7 < 0 (kernel indefinite; uniform not minimal); Lipschitz control of finite approximations; continuum/regularisation limit OPEN. |
| T1051 | 30 | P1 | CONDITIONAL | antifield-dependent sector: abelian ghosts pair with conserved currents; global flavour symmetry of the four-copy kinetic term has dim 20 (centre 8); H^{1,4} contributions follow BBH (cited), not re-proved. |
| T1052 | 47 | P2 | BLOCKED_WITH_EXACT_REASON | exact finite BD ensembles exist only for the flat diamond (S45 T1014); a curved comparison requires rho -> infinity asymptotics, not an exact finite statement. |
| T1053 | 44 | P2 | PROVEN_AND_IMPLEMENTED | |Pf(C - C^T)| order-invariant; spatially labelled Pf_mirror = (-1)^{n(n-1)/2} Pf: P-odd only for n = 2,3 mod 4; sign is a labelling artefact. |
| T1054 | 45 | P2 | PROVEN_AND_IMPLEMENTED | transpose is an anti-isomorphism I(C) -> I(C^op); Moebius(C^op) = Moebius(C)^T; T-blind iff self-dual. |
| T1055 | 47, 44 | P2 | PROVEN_AND_IMPLEMENTED | 2D orders n = 1..6: 1, 2, 5, 16, 63, 315 classes; self-dual 1, 2, 3, 8, 15, 49; P class-preserving; duals 2D. |
| T1056 | 8, 9, CFS-A..F | all | BLOCKED_WITH_EXACT_REASON (source gap) | verbatim text of original Tasks 8, 9 and CFS-A..F searched in all 256 commits: earliest mention is an OPEN placeholder (7c523e2 TASK969 records); source-gap label kept. |
| T1057 | 13, CFS-E | P3/P4/P6 | PROVEN_AND_IMPLEMENTED | P4 chirality is central and choice-free (R_u); P3 chirality needs a polarisation point of S^2; the P6 variety S^2 x S^2 is the non-central part of Comm(L_TT). |
| T1058 | 33 | P1 | PROVEN_AND_IMPLEMENTED (no-go) | antilinear colour-commuting maps on the four-copy module: 32-dim space, generic rank 8 < 32: no real structure. |
| T1059 | 31 | P1 | PROVEN_AND_IMPLEMENTED | colour^3 anomaly 0, 4 doublets (Witten parity even), linear anomaly rank 3, cubic = three planes on the four-copy module. |
| T1060 | SM gates | all | OPEN (SM NOT_DERIVED) | 0/36 gates passed; new CONDITIONAL: P1 hypercharge ratios; new no-gos: global fold datum, P4 hypercharge, Eilenberg singlet criterion, four-copy real structure. |

Original-47 leading-status counts: PROVEN_AND_IMPLEMENTED 40, PARTIALLY_PROVEN 6, CONDITIONAL 1. Residuals addressed: Tasks 4, 5, 9, 15, 16, 20, 22, 24, 26, 30, 38, 40, 42, 47 and CFS-A/B/E/F.
Source gap: the verbatim text of Tasks 8/9 and CFS A–F is still not recoverable (T1056).

## Key theorems

Full statements and proofs: `docs/audit/TASK1031_PLUS_MATHEMATICAL_RESULTS.md` §1–§11.

## Falsifications (new; F45-1..8 and earlier preserved)

* **F46-1** Wick-compatible transport across every face of the alpha = 3/4 slab is Q-rational — FALSIFIED (16 type-changing faces need Q(sqrt 6) (T1033))
* **F46-2** the CDT combinatorics fixes the fold datum u globally — FALSIFIED (scoped) (A4-transitive axes; (2|3) axes coherent on 8/17 faces (T1034))
* **F46-3** a fully separated configuration (e.g. icosahedron) minimises the CFS polarisation action for 0<b<a — FALSIFIED (exact witness 1.03767 < 256/243 (T1047))
* **F46-4** the uniform measure minimises the CFS polarisation action — FALSIFIED (352/243 > witness; Legendre f5..f7 < 0 (T1047, T1050))
* **F46-5** the central Two-Tier chirality with anomaly freedom and Majorana neutrality selects a hypercharge — FALSIFIED (2-dim lepton-neutral family, cubic identically 0 (T1046))
* **F46-6** the Eilenberg bimodule criterion fixes the number of weak singlets — FALSIFIED (zero bimodules always admitted; T has no degree-3 identity (T1039))
* **F46-7** the C(D) colour lift is compatible with the TT central chirality — FALSIFIED (C(D) does not commute with R_u (T1045))
* **F46-8** the native four-copy module carries a real structure — FALSIFIED (antilinear colour-commuting maps have rank <= 8 < 32 (T1058))
* **F46-9** the spatially labelled Pauli-Jordan Pfaffian sign detects P for every n — FALSIFIED (P-even for n = 0,1 mod 4 (T1053))
* **F46-10** geometric face normals give compatible Dirac blocks on every face — FALSIFIED (9/45 faces (T1038))

## Blockers

* **B46-1** (P1) Majorana / pairing selection: SM ratios follow only with supplied d1 = 0, a != 0 and an up/down pairing (T1043)
* **B46-2** (P1) global fold datum u: A4-transitive axes on (1|4), sign-ambiguous incoherent axes on (2|3) (T1034)
* **B46-3** (P1) rational Lorentzian transport: type-changing faces need Q(sqrt 6) for alpha = 3/4 (T1033)
* **B46-4** (P1) continuum Dirac: geometric Dirac blocks compatible only on mirror faces (T1038)
* **B46-5** (P4) hypercharge on TT: central charges cannot separate u_R/d_R; Majorana slice 2-dim lepton-neutral (T1046)
* **B46-6** (P3/P6) CFS-A gap / CFS-F: bracket width 0.077; no continuum control (T1047, T1050)
* **B46-7** (P2) curved BD: no exact finite statement for curved sprinklings (T1052)
* **B46-8** (all) source gap: Task 8/9 and CFS-A..F verbatim text absent from repository history (T1056)
* **B45-*** (P1-P6) carried over: as in TASK1022_PLUS_BLOCKER_REGISTER.json (B45-4 two-carrier colour x weak now RESOLVED (vector-like) by T1031; B45-7 partly addressed by T1047/T1049)

## Six paths

| path | status | Session 46 progress | remaining |
|---|---|---|---|
| P1 CDT-DA/O | OPEN | glued native carriers: commuting colour x weak (vector-like); native parity gives a chiral four-copy module; SM hypercharge ratios CONDITIONAL on Majorana d1 = 0; transport over Q(sqrt 6); spinor transport covariant. | native Majorana/pairing selection; fold datum; continuum Dirac; generations. |
| P2 CST-DA/O | OPEN | P/T on causal sets: Pfaffian label, incidence anti-isomorphism, census. | curved BD; CST spin connection |
| P3 CFS-DA/O | OPEN | certified global bracket; kink/flat directions; kernel indefinite. | close the bracket; continuum |
| P4 CDT-Two-Tier | OPEN | canonical central chirality R_u; chiral weak W = L_H e+. | hypercharge (no-go with central charges) |
| P5 CST-Two-Tier | OPEN | no Session46 change | geometric reflection-to-Dixon map |
| P6 CFS-Two-Tier | OPEN | P6 action on S^2 x S^2: b = 0 correlated minimisers (global O(3) lock). | 0<b<a global minimum |

## Implementation

13 registered operations in `CCDRFinitePathAlgebra` (3644 ops / 142 builders), 13 typed `DAOModuleFlow` flows, 6 new classes, JUnit
`Task1031PlusSession46Test` (11 tests), independent Python controls (9 tests). See `docs/audit/TASK1031_PLUS_INDEPENDENT_VERIFICATION.md`.

## Verification

Final clean verify on 1985d7a+Session46: Maven 2040 tests / 279 suites, 0 failures, 0 errors, 0 skipped (51:45 min, JDK 17.0.21.1, Maven 3.9.11); Python 538 OK (1463 s; Session45 529 + 9 new); catalog (3644 ops / 142 builders) / coverage / probe (63) / fixtures (104) checks pass; git diff --check clean; CI_NOT_RUN.

## Next (T1061)

Find a native reason for d₁ = 0 and the up/down pairing on P1. Carry the glued carrier over Q(√6) through refinement. Find a dynamical fold datum.
Close the CFS-A bracket. Solve the P6 minimum for 0 < b < a. Compute the explicit H^{1,4}(s|d). Address curved BD and generations.
