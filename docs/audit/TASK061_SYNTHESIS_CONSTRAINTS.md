# Task 061–065 — canonical Synthesis constraint extraction

## Pinned sources and reading scope

The live CCDR `master` checked in this session is `1f8f97f1b5c89d5d915ea157be382336b7720f2e`, not the algebra repository HEAD. The **complete root `Synthesis_v3_9_EN.docx`** was extracted with `pandoc --track-changes=all` and read, including §§1–24, the new §21.9 and both appendices. The `research_program/` copy is byte-identical. SHA256: `b43628060d0424a3b23e2f2ab3dbef61764e1f04440d269044b3b79e385108a6`. The root `CCDR_v7_10_EN.docx` was separately verified (SHA256 `05dd5f3569c885081d1551796230becc92326ac17eb03e27a04f8df7ef489bdb`); its §§1 and 3.6–3.7 were used directly for the trigger, geometry and oriented-fold definitions. No older Synthesis is substituted. The Synthesis itself retains older v3.5/v7.5 prose and an explicit §21.5 scope qualification; those are internal revision layers, not evidence that the file is v3.5.

Source hashes, file sizes and theory HEAD are in `evidence/task061/canonical-sources.json`. This is an extraction/audit, not an endorsement of the documents' empirical status labels. No cosmological likelihood or external-paper claim was independently re-tested here.

**Classification:** H = retained physical hard core; A = additional structural assumption; C = conditional mathematical construction; P = proposed identification requiring a map; E = empirical/fitted input; F = literal mathematical inference invalid as stated; O = explicitly open. These are not the branch-status vocabulary.

## 1. Complete relevant constraint inventory

| ID | Canonical location | Mathematical condition or claimed link | Classification; derivation consequence |
|---|---|---|---|
| S01 | §1.1; CCDR §§1.1,3.1 | χ_k=4G_k S_total/A_(k−1)→1 triggers local asynchronous reduction | H. Definition and mechanism preserved; no internal-charge selection follows without a coupling. |
| S02 | §1.1; CCDR entropy decomposition | S_total=∫[ρ_matter+(c_W/G_k)W_k]d^kx | A/P. The actual entropy functional, tensor conventions and coefficients must be supplied. No redefinition to force an SM answer. |
| S03 | §§4.1,9; CCDR §§1.2–1.3 | Locality, causal gluing, no visible-sector FTL, future ordering | A/H by adopted branch. A global time function must be proved for each foundation; CST/CFS do not inherit CDT foliation automatically. |
| S04 | §§1.2,2.4,4,17.bis | ρ_vac(H)=C0(t)+νm²H²/M_Pl²; bulk cooling versus constant-C0 endpoint | A/E. ν=5.08e−3±1.2e−3 is a committed fitted working value, not derived gauge data. Require total stress conservation including reservoirs. |
| S05 | §1.3; §21.2.5 | AS fixed point and UV boundary values | C/P. A regulator/truncation, matter content and scale matching are required; numerical continuum-AS coordinates are not universal CDT outputs. |
| S06 | §§1.4,2.1,2.3 | CDT ensemble / CST order / CFS operator measure | A/C, three independent causal foundations. Each needs its own dynamics, spin reconstruction and χ-functional. |
| S07 | §1.5 | TN entropy/area and boundary bond scaling | A/P. Need an actual isometry/state, entropy convention and geometry map. An area law alone selects no internal algebra. |
| S08 | §§1.6–1.7,6 Path6 | GFT condensate, EPRL amplitude, TGFT flow, blocking | A/P. Specify distinct kernels, simplicity map, regulator, boundary observables and coarse-graining map. GFT≠EPRL and TGFT-RG≠TN. |
| S09 | §§1.8,21.2.4 | Almost-commutative real even spectral action | C. Need represented associative A_F, H_F, antiunitary J, Γ, D*=D, adopted order-zero/first-order/KO/domain conditions and self-adjoint fluctuations before a heat-kernel identification. |
| S10 | §§1.9,8,21.4 | AQN at QCD/PQ; optional higher-k nuggets | C/P. Charges, confinement, surface tension, asymmetry, formation and stability must all be derived. Not a prerequisite for SM reconstruction. |
| S11 | §§1.10,21.2.1 | C⊗H⊗O → SM; claimed automorphism cross-check | P/F as a literal universal automorphism statement. The native Two-Tier derivation theorem is incompatible with simply labelling its automorphisms SM. Selected subgroups/modules are distinct mathematical objects. |
| S12 | §1.11 | HaPPY as a holographic code | C. Particular tensor and erasure/reconstruction properties, not all TNs. No gauge selection follows merely from encoding. |
| S13 | §1.12 | LGT computational layer | C. Requires an already specified gauge representation/action; not a replacement spacetime ontology. |
| S14 | §2.2 | EG replaces the gravity realisation CDT+TN | P. Need common stress tensor, entropy/metric map, equations and boundary data. EG is not a fourth foundation. |
| S15 | §§2.4,4,20 | Evaporation default versus positive eternal attractor | A/P. Different evolution laws and fixed-point/boundary data; cannot both be the same unique trajectory under identical dynamics. |
| S16 | §§4.2,13,17.bis | P_presence(k)~(r_k/L_k)^(k−4), measured/calibrated L_k/r_k | A/E. Sampling/coherence assumptions constrain observability, not a selected fermion representation. |
| S17 | inserted §3.6; CCDR §3.6 | F=σA−λV+α_W∫W+α_K∫K_abK^ab+α_T∫T_ab n^a n^b+α_R∫ρ_residue; δF=0,δ²F>0 with entropy/flux/topology/energy constraints | A/C. This is more than the bare χ core, but coefficients, admissible variations and boundary laws are missing. Weighted-box theorems apply only after supplying tensions. |
| S18 | §21.9.1; CCDR §3.7.1 | Fold address (n_k,ε_k); induced metric, KK radius and internal surviving symmetry depend on it | A/P. A precise map from geometry/fold address to internal operators is required. The scalar trigger does not specify that map. |
| S19 | §21.9.2; CCDR §3.7.2 | U_a=∫[ρ+(c_W/G)W]ω_a, n=e_argmin U | A. Directional extent tensor and metric dependence must be operationally supplied. This is an additional selection rule, not a proved consequence of χ. |
| S20 | same; OP19 | ℓ_a≈ℓ0(1+c_g U_a/U0), c_g>0 ⇒ argmin U=argmin residual I | O/F for the implication without extra geometry. Earlier native box-fold counterexample already disproves sufficiency of positive self-extent correlation. Not reintroduced as a new theorem. |
| S21 | §21.9.2 | Applying least-occupancy stagewise leaves the largest-radius extra direction last | C only if occupancies/radii retain their ordering between stages. Re-equilibration and residue feedback can reorder them; the missing order-preservation lemma is separate from c_g>0. |
| S22 | §21.9.3 Step1 | Odd 5D Clifford volume is scalar on an irreducible volume-sign component | C. No intrinsic anticommuting chirality on that component. It does not select a Lorentzian spin bundle or internal module. |
| S23 | §21.9.3 Step2; CCDR §3.7.3 | Pψ(y)=εγ5ψ(−y) on S1/Z2 ⇒ one Weyl zero mode | C, with two compatible endpoint conditions, trivial relevant holonomy, chosen mass/profile and actual 5D Dirac domain. Task062 computes the endpoint distinction exactly. Opposite endpoint signs have no constant zero mode. |
| S24 | §21.9.3 Step3; OP20 | handedness=sign(ε5×time arrow) | P/O. A scalar monotone clock alone is unchanged by spatial reflection and cannot choose an absolute spatial orientation. Need an orientation-odd law or accept spontaneous sign selection/correlation only. |
| S25 | §21.9.3 Step4 | Fold spends the right-quaternionic isometry and leaves gauged SU(2)_L | P. No mathematical identification of that isometry with the native right action is supplied. Internal doublet dimensions do not establish chiral weak matter. |
| S26 | §21.2.1 | S5⊃A5⊃A4⊃V4⊃Z3×Z2×U1 | F literally: a finite V4 contains neither an order-3 subgroup nor U1. This cannot be used as an axiom/theorem chain. A continuum reconstruction is a different claim. |
| S27 | §21.2.1(a,b) | Discrete Z3/Z2 extends to SU3/SU2 in a continuum limit | P. Need limit state spaces, generators, brackets, locality and reconstruction, not subgroup naming. Many inequivalent continuous groups contain the same finite subgroup. |
| S28 | §21.2.1(c) | Y=Im S_Regge/(2π) mod1; compact U1 quantises Y rationally | P/F as a uniqueness argument. For a real action the stated imaginary part is zero; Lorentzian/Wick conventions must be fixed. A phase mod1 is not the Lie-algebra charge lift needed for anomalies. Continuous characters of a compact U1 have integer weights after fixing its period; fractional physical units and centre quotients require additional representation data. |
| S29 | §§21.2.1,21.5 | A_F=C⊕H⊕M3(C) | Explicitly supplied/open in §21.5, not derived even in principle by the chain as currently specified. Crucial restriction on internal theories, but assuming the target finite algebra is not deriving its selection. |
| S30 | §21.2.2 | HCP/hexagonal CDT C-phase; ΓK,ΓM,ΓA identify generations | A/P; §21.5 acknowledges geometry not derived. Need a genuine translation/Bloch structure and a normalisable matter multiplicity theorem. A generic random triangulation has no canonical Brillouin zone. |
| S31 | §21.2.2; SM-D5 | C6v symmetry forces Koide Q=2/3 | F as a symmetry-only theorem: M=mI3 commutes with every C6v representation and gives Q=1/3 for m>0. Additional spectral/mass assumptions are indispensable. |
| S32 | §§21.2.2,21.8,21.9.3 | CKM angles from misorientation; δ_CP~sinθ_fold~ν~10^−3 | P. Need invariant matching from actual Yukawa matrices, rephasing conventions and EPRL observable. A small CP-odd invariant/amplitude is not automatically the CKM phase parameter. |
| S33 | §21.2.3 | Higgs amplitude mode; m_H²=2λv² and m_W=gv/2 | C with supplied scalar representation, kinetic normalisation and quartic potential. Neither an SM doublet nor λ follows from calling a mode an amplitude. |
| S34 | §21.2.4 | a4 determines all gauge/Yukawa/majorana parameters | C/P. Heat coefficients depend on supplied finite Dirac data and representation; eigenvalues alone do not select the algebra or its relative representation. Need a continuum/refinement heat expansion, not the t→0 Taylor series of one finite matrix. |
| S35 | §21.2.5 | Standard one-loop coefficients run selected UV data to measured couplings | C with assumed SM matter, scale/scheme and threshold corrections. These coefficients cannot be used to derive the same spectrum that was assumed to calculate them. |
| S36 | §21.2.6 | Propagator poles equal inverse band curvature masses; flatter means lighter | P/F for the last inference: m*=ℏ²/E'' makes flatter positive curvature **heavier**. Equality with relativistic pole mass needs a dispersion and matching proof. |
| S37 | §§21.3,6 Path4 | Real spectral action and overlap/GW imply θ_QCD=0 | F without an anomaly-free protecting symmetry or dynamics. A CP-odd θ term is still allowed; the regulator correctly represents the anomaly but does not remove its coupling. |
| S38 | §§6–7 Path2;21.4 | Discrete flavour and spectral seesaw; optional RH neutrino | C/P. Need derived m_D,M_R, generation content and normalisation. Task064 shows charge freedom after anomalies/Dirac Yukawas, and the exact extra restriction: a gauge-invariant nonzero bare mass for one N forces n=0. Charged-scalar masses or opposite-charge multi-N pairings change that assumption. No neutrino mass prediction. |
| S39 | §§6–7 Paths1,7 | Swampland timing and CDT IR bootstrap | C/P. Need potential/field metric/χ trajectory and a common continuum positive operator algebra. No automatic CST/CFS transfer. |
| S40 | §§6–7 Path3 | Sorkin counting, Hartle–Hawking and unimodular Λ | Three different C/P constructions. A counting variance, contour/state and integration-constant selection are distinct missing inputs. |
| S41 | §§6–7 Paths5,9 | Diósi–Penrose energy, τ=ℏ/E_G, coherence probability | C/P. Need mass profile, stochastic law and χ–hazard map. A lifetime alone does not imply Poisson probabilities or the Born rule. |
| S42 | §§6–7 Path8 | Small-N simulator tests χ reduction | C/P. Need intermediate-scale finite-size scaling; finite graph heat-kernel saturation already mimics d_s→0. |
| S43 | §8 | DCN conserved charge, confinement/attraction, wall, asymmetry, stability | Five independent necessary assumptions, not arbitrary sectors to repair a failed SM branch. |
| S44 | §9 | Dark-Cone metrics, finite β>1, dτ>0, cold density, weak conversion, luminal radiative gravity | Optional A stack. A common time function timelike for every physical propagation cone is needed. No visible-sector FTL or oscillating-crystallisation replacement is adopted. |
| S45 | §§10–19,22–24 | Prediction tables, resolver statuses, external support and fitted bands | E/P records, not extra derivation axioms. Quoted evidence of ingredients does not prove the complete theory or internal selection. |
| S46 | Appendices A/B | VFT engineering channel; double-slit analogy | Explicitly outside main core; neither supplies an internal representation or closes the missing algebra-selection map. |

## 2. Dependencies and independence

```
retained local asynchronous χ threshold
   + independently specified causal dynamics (CDT | CST | CFS)
   + constrained geometry F and occupancy/fold-address laws
   + foundation spin reconstruction + two endpoint/domain conditions
       -> possible spacetime chiral zero modes
   + map of fold address to native O or actual Two-Tier representation
       -> candidate commuting gauge action on that module
   + independently selected proper represented finite associative algebra
   + J,Γ,D and real/first-order/normalisation conditions
       -> self-adjoint fluctuations and conditional effective interactions
   + anomaly/global quotient checks on ACTUAL candidate matter
   + RG/continuum matching
       -> potential low-energy theory
```

Neither the finite group arrows, the finite algebra selection, the fold-to-quaternion map, the spacetime/internal Clifford map nor the Yukawa operator is a consequence of the other listed data in the canonical document. The actual mathematics must supply them. The full Synthesis therefore adds substantive restrictions beyond the bare χ core, but also explicitly retains open choices (§21.5) and invalid literal inferences. The earlier bare-core underdetermination proposition is **not** promoted to a no-go for the full Synthesis. Conversely an inconsistent set of literal group assertions cannot be used via explosion to claim an SM derivation.

## 3. Exact missing fold/spinor map, separately by foundation

- **CDT–DA/O:** need compatible simplicial spin lifts/holonomies and a Lorentzian continuum Dirac domain, plus an intertwiner sending a geometrically defined γ5/endpoint involution to the proposed internal Γ. A time foliation is not that intertwiner.
- **CST–DA/O:** need an order-to-spinor/transport reconstruction with endpoint involutions and the same intertwining equations. Forgetting simplex geometry does not preserve the required data.
- **CFS–DA/O:** need the selected measure's spin spaces/transport, a continuum construction and endpoint domain; the n=1 finite cap competitor is not that reconstruction.
- **CDT–Two-Tier:** need CDT spin lifts and an admissible native internal representation beyond the excluded derivation+nuclear class, together with a selected spectral subalgebra/bimodule.
- **CST–Two-Tier:** need an independent CST spin/transport map and a representation preserving its actual causal/internal couplings; no CDT relabelling.
- **CFS–Two-Tier:** need a selected CFS vacuum/continuum and its Two-Tier coupling, not merely the algebra-independent base action certificate.

All six are independently **IN_PROGRESS** physically. Conditional internal projectors and shared exact algebra constraints do not populate a physical chirality or matter column.
