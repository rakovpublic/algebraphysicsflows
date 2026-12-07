# Task061–065 — six independent paths and dependency-aware substitution contracts

This updates, but does not erase, Task060's contracts. Status vocabulary is exactly: NOT_STARTED, IN_PROGRESS, EXACT_COMPUTATION, PROVED, CONDITIONAL, OBSTRUCTED, FALSIFIED, NOT_APPLICABLE. A conditional defining equation is **not** an implemented map, a continuum theorem or a positive physical derivation. The canonical restriction inventory is `TASK061_SYNTHESIS_CONSTRAINTS.md`; new proofs/source mapping are in `TASK061_MATHEMATICAL_RESULTS.md`.

## 1. Dependency graph

```
foundation CDT | CST | CFS
       + local asynchronous χ→1 law (retained)
       + independently reconstructed geometry/spin/transport
                    ↓
quantum-geometric dynamics: supplied GFT kernel [possibly EPRL or other amplitude]
                    ↓  explicit coarse graining + scale/observable map
RG: TGFT-RG | compatible AS boundary formulation (not automatic equivalence)
       ↘ encoding: TN | HaPPY | another code (separate isometry/covariance map)
                    ↓
gravity realisation: CDT+TN (CDT only as named) | independently derived EG
                    ↔
internal actual O | actual rational128D Two-Tier
       + selected represented associative spectral subalgebra/module/J/Γ/D
                    ↓
SSM / other effective action → matter, gauge, Higgs, Yukawa → RG/continuum matching
                    ↓
LGT tests (regularisation, not foundation) → QCD → optional AQN
                    ↓
RVM + reservoirs → evaporation | eternal attractor
       + optional independently stable DCNk>4 | Dark-Cone | none
```

Arrows are obligations unless an explicit transfer below is proved. χ is not redefined. Oscillating-crystallisation is excluded at every layer.

## 2. Substitution matrix: what changes, invariants, map and status

| Layer/substitution | Invariant to preserve | Required mathematical map/equations | New assumptions and actual session status |
|---|---|---|---|
| CDT↔CST↔CFS foundation | causal observables, physical χ and matter dynamics if transferring a result | ensemble reconstruction/refinement or order/operator-measure functor with spin/transport and expectation-value control | No general transfer. Finite native actions exist separately; physical continuum reconstruction IN_PROGRESS/NOT_STARTED as recorded per path. |
| DA/O↔Two-Tier internal algebra | only structures actually proved preserved | product/unit/associator/intertwining equations, not additive parity fold | No multiplicative identification. Exact native products retained independently. |
| GFT kernel / EPRL / other amplitudes | boundary observable algebra and chosen simplicity/gauge constraints | derive amplitudes from field-theory Feynman weights or reconstruct kernel; explicit group, valence, measure and boundary data | CONDITIONAL contract. GFT is a field-theoretic formulation; EPRL a particular amplitude. No selected kernel or amplitude derived here. |
| TGFT-RG↔AS / other RG | physical observables and continuum scaling | regulator/Hessian, scale map and beta-vector-field pushforward | CONDITIONAL equations; no common field coordinates, beta functions, fixed point or relevant spectrum derived. |
| TN↔HaPPY↔other encoding | inner product, selected gauge covariance, recoverable observable algebra | V†V=I, VU_bulk(g)=U_boundary(g)V, algebra-specific reconstruction under specified erasures | CONDITIONAL on supplied tensors/representation. Does not select the gauge group. |
| CDT+TN↔EG gravity | stress conservation, low-energy metric/response, χ boundary law | effective metric/stress/entropy map and Einstein/higher-curvature coefficients | Named CDT+TN only applies to CDT paths; CST/CFS relabelling NOT_APPLICABLE. Actual EG construction NOT_STARTED. |
| Conditional control↔selected SSM | represented real-even spectral axioms and covariance | derive A_F,H_F,J,Γ,D and self-adjoint fluctuations; continuum heat expansion | Supplied C⊕C control remains CONDITIONAL. Full M64(C) on native C64 is newly OBSTRUCTED by order zero; proper subalgebra/enlarged module open. |
| Continuum→LGT regulator | supplied gauge symmetry and anomaly content | links U_xy→g_x U_xy g_y^−1, closed-loop trace invariance, continuum/chiral measure limit | CONDITIONAL; no confinement or scaling computation conducted this session. |
| Vacuum law→RVM/reservoir evolution | covariant total stress conservation and χ mechanism | dotρ_total+3H(ρ_total+p_total)=0 including exchange Q_i and derivative of ρ_vac(H,χ) | CONDITIONAL; fitted ν is not derived. No selected physical exchange law. |
| QCD→AQN | actually derived gauge/charge sectors | formation kinetics and fixed-charge stability plus decay/fragmentation bounds | CONDITIONAL optional contract; no physical formation law or abundance computed. |
| Evaporation↔eternal attractor | same retained core, not identical endpoint trajectory | distinct f(H,χ,reservoirs) and boundary data; fixed-point/Jacobian stability | CONDITIONAL alternative laws, neither selected. |
| None↔DCNk>4 / Dark-Cone | explicit conserved charges, stability, causal ordering and weak coupling | a conserved charge functional; energy/decay inequality; common time function for all propagation cones | NOT_STARTED physical construction. Optional, not an SM repair mechanism. |
| Geometry completion↔anisotropic selector | fixed physical constraints, χ law, causal gluing | derive coefficients in F, admissible shape variations, occupancy/fold-address-to-field map | Weighted-box theorem PROVED only with supplied tensions. Actual physical tensions/axis selection IN_PROGRESS. |

### Exact RG compatibility test

For a supplied real-bosonic/superfield parametrisation, the Wetterich contract is

`∂t Γ_k = (1/2) STr[(Γ_k^(2)+R_k)^−1 ∂t R_k]`,

with field conventions/factors fixed explicitly. If g_AS=Φ(g_TGFT) and t_AS=h(t_TGFT), compatibility requires

`β_AS(Φ(g)) = DΦ(g) β_TGFT(g) / h'(t)`

on the common truncation/domain, **plus** matching observables and controlled discarded directions. Merely naming two fixed points or comparing critical exponents in unrelated truncations is not this map. No such Φ,h or Hessian was derived.

### Encoding contract is not gauge selection

A supplied isometry V and intertwining equation preserve norm and the already specified gauge representation: `<Vψ,Vφ>=<ψ,φ>`, `V U(g)ψ=U'(g)Vψ`. This proves an encoding property under those hypotheses only. Selecting V after selecting SU3×SU2×U1 does not derive that group. HaPPY adds a particular code/reconstruction structure, not a synonym for these identities.

### Vacuum/endpoints and optional sectors

For supplied matter/reservoir exchanges, impose

`dotρ_m+3H(ρ_m+p_m)=Q_m`,
`dotρ_r+3H(ρ_r+p_r)=Q_r`,
`dotρ_vac=−Q_m−Q_r`, with p_vac=−ρ_vac.

If ρ_vac=ρ_vac(H,χ), its full H and χ derivatives must satisfy these equations. An evaporation solution H→0 and a positive attractor H→H*>0 require different basin/parameter/boundary data; in a scalar autonomous reduction f(H*)=0, f'(H*)<0 gives local attraction, while coupled systems require the full Jacobian. These are criteria, not derived CCDR laws.

A generic supplied nugget energy `E(R,Q)=a Q^(4/3)/R+4πσR²+(4π/3)B R³` would require E_R=0,E_RR>0 at fixed conserved Q. Even that does not prove stability against fragmentation, quantum decay or cosmological formation. Here a,σ,B and QCD/PQ matching are not derived, so no physical AQN/DCN claim is made.

A Dark-Cone construction needs a common future time function τ with timelike gradient for every effective metric/cone and dτ>0 on every allowed future trajectory; then a closed future causal loop is impossible because τ would strictly increase around it. This conditional causal theorem does not construct the metrics, energy budget or dark residue.

## 3. Six-path components — independent physical obligations

The common internal calculation is applied separately to identical specified internal objects; no causal foundation is transferred. Every row has **physical_SM=IN_PROGRESS** and all physical continuum limits remain open.

| Path | Geometry/algebra actually available | Spinor/Clifford/grading/real structure | Gauge/matter/chirality/interactions |
|---|---|---|---|
| CDT–DA/O | Finite causal-strip action; actual O product | CONDITIONAL internal32-real graded complex double and new endpoint projector. Need simplicial Spin lifts, continuum Lorentzian spinor and γ5 intertwiner. | Selected-unit internal colour retained; full gauge/global group,Y,matter,chirality NOT_DERIVED. |
| CST–DA/O | Finite order-link action; actual O product | Same internal identities only. Need independent order-to-spinor/holonomy and continuum/domain reconstruction. | Same internal constraints, no physical CDT result imported. All physical acceptance items remain open. |
| CFS–DA/O | Full Hermitian finite-measure action and ten-point cap bound; actual O | Same internal identities only. Need selected vacuum, CFS spin spaces/transport and continuum/endpoint map. | New base KKT/competitors do not select an O-valued physical fermion representation. |
| CDT–Two-Tier | Finite causal-strip action; actual rational128D crossed product | Internal modules/envelope exact; need CDT spin representation compatible with selected spectral bimodule. | Mixed Der+nuclear colour OBSTRUCTED. Supplied envelope su3 exists but fails Leibniz, has cubic invariant16; full matrix algebra/native module spectral order zero OBSTRUCTED. |
| CST–Two-Tier | Finite order-link action; same actual internal product | Need independent CST transport/spinor map and admissible spectral module. | Same narrowly scoped internal obstructions, no physical foundation transfer or colour selection. |
| CFS–Two-Tier | Base CFS ten-point bound and actual internal product | Need selected CFS vacuum/continuum and actual Two-Tier coupling. | Base action independent of internal algebra; it does not resolve matter,Y,chirality or spectral selection. |

### Layer statuses per path

`C` below expands to CONDITIONAL **contract under the data in §2**, not implemented positive compatibility. `N`=NOT_STARTED, `NA`=NOT_APPLICABLE.

| Path | GFT/EPRL/other amplitudes | TGFT-RG | TN/HaPPY | CDT+TN | EG | SSM | AS | LGT |
|---|---|---|---|---|---|---|---|---|
| CDT–DA/O | C | C | C | C | N | C | C | C |
| CST–DA/O | C | C | C | NA | N | C | C | C |
| CFS–DA/O | C | C | C | NA | N | C | C | C |
| CDT–Two-Tier | C | C | C | C | N | C; full-envelope/native-module route OBSTRUCTED | C | C |
| CST–Two-Tier | C | C | C | NA | N | C; same scoped obstruction | C | C |
| CFS–Two-Tier | C | C | C | NA | N | C; same scoped obstruction | C | C |

| Path | RVM | AQN | Evaporation | Eternal attractor | DCNk>4 | Dark-Cone | Geometry |
|---|---|---|---|---|---|---|---|
| CDT–DA/O | C | C | C | C | N | N | C supplied-tension theorem |
| CST–DA/O | C | C | C | C | N | N | C supplied-tension theorem |
| CFS–DA/O | C | C | C | C | N | N | C supplied-tension theorem |
| CDT–Two-Tier | C | C | C | C | N | N | C supplied-tension theorem |
| CST–Two-Tier | C | C | C | C | N | N | C supplied-tension theorem |
| CFS–Two-Tier | C | C | C | C | N | N | C supplied-tension theorem |

## 4. All nine resolution directions — equations, missing lemmas and separate foundation applicability

The same conditional formula is not six physical derivations. Each path keeps a separate status entry and must construct its own primitives/observables before these contracts can be used.

| Direction | Mathematical investigation / exact missing input | Applicability and current result |
|---|---|---|
| 1 Swampland/cascade timing | Need scalar configuration-space metric, potential, appropriate EFT validity and a derived dotχ. A proposed gradient/distance inequality alone gives no reduction time without a trajectory/kinetic law. | CONDITIONAL for all six. CDT requires refinement/scale map; CST order-to-EFT map; CFS selected-measure-to-EFT map. Neither internal algebra supplies these. |
| 2 Neutrino hierarchy | For supplied invertible heavy M_R and mass coupling m_D, integrate out to m_ν=−m_D M_R^−1 m_D^T. Need actually selected neutral states, flavour action, matrices and scale. | CONDITIONAL all six. New charge theorem shows n is not fixed by anomalies. No hierarchy or PMNS derived. |
| 3 Cosmological constant | Sorkin ΔN~sqrtN needs counting statistics and Λ–volume conjugacy; HH needs contour/state and normalisation; unimodular integration constant needs selection. These are distinct inputs, not equivalent predictions. | Physical endpoint/Λ construction NOT_STARTED all six. CST cardinality is a candidate primitive, not proof of Poisson statistics; CDT four-volume and CFS operator-measure volume need separate maps. |
| 4 Strong CP | An overlap/GW operator obeys {D,γ5}=aDγ5D and defines an index; the allowed term θ·index(D) is not forbidden. Need actual anomaly-compatible mass determinant, CP/PQ or another protecting mechanism. | CONDITIONAL regulator contract all six; overlap⇒θ=0 inference rejected, not SM strong-CP solution. Each foundation needs a continuum/regulated Dirac map and physical gauge module. |
| 5 Measurement/DP | τ=ℏ/E_G needs a derived mass-density difference and gravitational self-energy. P=1−exp(−t/τ) additionally assumes a memoryless hazard; neither the Born rule nor χ trigger follows from τ alone. | CONDITIONAL all six; no χ↔E_G/hazard map. CDT/CST/CFS supply different geometric observables. |
| 6 EPRL/TGFT blocking | An exact coarse action requires an explicit integration/pushforward over fine variables and boundary observables. Compare induced flow to the supplied TGFT kernel/regulator only after matching state spaces and scales. | Actual map NOT_STARTED all six. EPRL is not assumed uniquely preferred; other amplitudes remain permitted. |
| 7 CDT IR universality/bootstrap | Need a continuum positive operator algebra, scaling limit and any conformal/Wick/reflection-positivity assumptions before crossing equations. A finite CDT heat trace does not give a CFT. | Actual continuum construction NOT_STARTED for the two CDT paths. CST/CFS transfers separately NOT_STARTED, not relabelled CDT. |
| 8 Quantum simulators | For a finite connected graph, P(t)=N^−1Tr exp(−tL)→1/N and d_s=−2 dlogP/dlogt→0 even without dimensional reduction. Need N-scaling and an intermediate window surviving N→∞. | Finite-size false-positive obstruction retained from Task060 (not new); actual simulator NOT_STARTED all six. Internal O/Two-Tier choice does not remove the test. |
| 9 Reducing-volume probabilities | Independent coherence cells would give P_none=(1−p)^(V/V_coh), or exp(−ΓVt) under a homogeneous Poisson limit. Need a derivation of V_coh, independence/hazard and χ dependence; coherent amplitudes do not factor like probabilities. | CONDITIONAL all six; foundation-specific volume/coherence observables missing, not fitted into a law. |

## 5. Transfer records and forbidden inference list

1. **Internal DA/O result:** source CDT–DA/O, target CST–DA/O and CFS–DA/O, map identity on the explicitly identical O basis and32-real internal Clifford double. Preserves product, G_i,Γ,J_C and endpoint-projector identities. Changes all spacetime variables; proves no spinor/endpoint selection transfer.
2. **Internal Two-Tier result:** source CDT–Two-Tier, target CST–Two-Tier and CFS–Two-Tier, map identity on the actual128D product/complex representation. Preserves the same finite multiplication/closure/Leibniz/commutant equations and spectral obstruction hypotheses. No geometry, D-selection, dynamics or physical matter is transferred.
3. **Base CFS result:** CFS–DA/O↔CFS–Two-Tier, map identity on the finite Hermitian measure and S,B,V,T. Proof: those functionals contain no internal algebra variable. No claim about a coupled physical vacuum.
4. **Algebra change:** DA/O↔Two-Tier has no established multiplicative identification. The historical additive fold is not one. No physical result transferred.
5. **Gravity change:** CDT+TN→CST/CFS+TN is not a proved map; the named construction is NOT_APPLICABLE there until separately reconstructed. EG requires its own metric/stress/limit derivation.
6. **Endpoint change:** evaporation↔attractor changes the flow/boundary-data contract; no same-trajectory transfer under identical autonomous data.
7. **Full-envelope spectral route:** enlarging H or selecting a proper subalgebra explicitly changes the new no-go's hypotheses; it is open, not ruled out by the defining-module obstruction.

## 6. Conditional global-group continuation

The assumed Q,U,D,L,E,N representation family now has an explicit global-kernel theorem, not just a Lie-algebra/anomaly calculation. After selecting an integer U(1) period, its complete kernel is μ_g with `g=gcd(2s,3q+s,n)` for nonzero charges; all-zero charges leave U(1) entirely in the kernel. Primitive generic anomaly-free branches give `g=gcd(6,n)`, allowing1,2,3 or6. This result is CONDITIONAL in each of the six paths under the same explicit supplied representation/normalisation assumptions. No physical matter, charge branch or global CCDR group is selected. The proof and244 exact phase controls are in the main report and `conditional-global-kernel.json`.

## 7. Physical completion checklist

For **each** path independently, the unresolved acceptance list is: selected gauge algebra and global quotient; colour/weak/Y action; foundation spacetime spinor; physical chirality/endpoint sign; matter/generations and conjugation; full derived-spectrum anomalies; continuum gauge fields; selected finite spectral data; genuine Higgs doublet/potential; Yukawa and masses; CKM/PMNS; regulator/scale/threshold matching; gravitational/continuum/low-energy limit. The status JSON contains all these columns rather than inferring completion from a shared internal dimension count.
