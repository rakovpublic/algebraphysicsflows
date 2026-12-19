# OPUS 5.5 — CCDR / ALGEBRA PHYSICS FLOW
# SESSION 92 — 170-TASK DECISIVE STRUCTURAL INVESTIGATION OF THE EVENT RANK

**SST-92: Determine the direct event rank \(r_{\mathrm{direct}}\), its state-dependent law and the admissible maximum \(r_{\max}(D)\), using critical modes, Grassmannian selection, information saturation and exact direct-versus-sequential models — while carrying the SM chain under AD-113–119 and rank governance under AD-120–130.**

| Item | Value |
|---|---|
| Session | 92 |
| Allocation | T6701–T6870, exactly 170 tasks |
| Date | 19 December 2026 |
| Repository | `https://github.com/rakovpublic/algebraphysicsflows` |
| Branch | `ccdr-derivation-audit` |
| Task pointer | T6701 |
| Mode | Structural / algebraic, implementation-first, terminal-theorem |
| Primary scope | Rank of one local physical reduction event; distinguish this from sequential cascade length |
| Governing policy | STRICT (AD-94) |
| Comparator policy | SPLIT_ALL reported separately; AD-85 remains pending |
| Hard-core change | AD-120: rank-one collapse is `OPEN_HYPOTHESIS_RANK_ONE`; locality, asynchrony and saturation remain |
| Decisions | AD-113–120 answered; AD-121–129 binding; AD-130 pending with default YES |
| Adoption | Nothing adopted; AD-97 remains NOT YET |
| Next pointer | T6871 |

---

# 0. MISSION AND NON-NEGOTIABLE RULES

## 0.1 Mission: determine one-event rank, not merely cascade length

The primary objective is to determine the number of spatial dimensions removed in **one physical local reduction event**:

\[
\boxed{r_{\mathrm{direct}}(x,t;K,\mu,M,\ldots),\qquad r_{\max}(D)}.
\]

Here \(D\) denotes spacetime dimension, \(n=D-1\) spatial dimension under AD-121, and \(1\le r_{\mathrm{direct}}\le n\) as a mathematical candidate range, with physical endpoint constraints applied separately. The answer may be rank one, higher rank, state-dependent, bounded by a structural law, or underdetermined by the available CCDR principles. Under AD-121, D=k, so r_max(D) is equivalently r_max(k). Do not assume any result.

**Critical distinction (AD-128):** a sequence of one-dimensional re-triggers has a cascade length \(m_{\mathrm{cascade}}\). It is not a direct event of rank \(m_{\mathrm{cascade}}\). Keep these quantities separate in all code, tables, theorems and prose:

- \(r_{\mathrm{direct}}\): dimensions removed by one trigger, one selected plane and one event record;
- \(m_{\mathrm{cascade}}\): number of sequential rank-one stages before the post-fold trigger becomes subcritical, if it does;
- \(N_{\mathrm{events}}\): actual event-record count;
- `UNRESOLVED_SEQUENTIAL`: multiple sequential triggers whose symbolic crossing times lie within the unresolved local interval.

The CCDR v7.10 trigger (§1.1, §3.1) is written for \(k\to k-1\), and the selector (§3.7.2) selects one co-vector \(n_k\). These are current formulations, not proofs that higher-rank events are impossible.

Session 91 findings J3–J5 motivate this investigation, but do not by themselves prove an event-rank law:

1. **Spectral-gap/path-dependence structure (J3).** On sorted box extents, S91's history classes are tied to particular extent-gap strata. The d=3 counts were unique/order-only/different-plane = 35/21/28; d=4 counts = 70/56/84. The lower tie set \(a_1=a_2\) and the different-plane set associated with \(a_2=a_3\) are not interchangeable even though the reported tie counts can coincide. The triple-tie stratum belongs to both closures/intersections and must not be double-counted. These are **box-extent/covariance** strata, not automatically eigenspace strata of the full CCDR occupancy tensor \(\mathcal U\).
2. **Possible isotropy-forced degeneracy (J4).** §3.7 says residual directions relax to an isotropic configuration. That statement alone does not prove \(\mathcal U=cI\). Prove that only conditionally: isotropic residual metric, equivariant symmetric-tensor construction, and no anisotropic matter/Weyl/tidal/residue/extrinsic contributions. If the conditions hold, an O(n)-invariant symmetric two-tensor is \(cI\), so every eigenvalue is tied and the minimal eigenspace is all of the remaining tangent space. The cluster rule would then select the full residual space, potentially conflicting with the four-dimensional endpoint; do not silently truncate it.
3. **Post-fold saturation (J5).** Under the external conditional KK premise and an explicit active/residue entropy split, post-fold saturation can be related to a geometric ratio \(\rho\). The ratio depends on the actual intermediate body, compactification fibre volume and length convention. A box ratio greater than one does not automatically apply after relaxation to a round ball.

Four research paths plus the carried SM chain:

| Path | Research question | Block |
|---|---|---|
| A — critical modes | What stability operator, if any, is supplied natively? Which modes are critical, and what nonlinear branch activates geometric directions? | C |
| B — Grassmannian selector | Which physical \(r\)-plane is selected? Does any native, dimensionless functional select both \(E_r\) and \(r\)? | D |
| C — information saturation | Can a direct rank-r capacity be derived? What can KK + entropy partition establish about sequential re-triggering? | E |
| D — exact finite models | When are direct and sequential outcomes equivalent, and what are finite rank distributions for explicitly named candidate rules? | F |
| SM chain | Carry S91 under AD-113–119; search native stars and test a typed \(E_{\rm coll}\to Q\) map without identifying the planes by dimension | G |

A valid negative result is a successful scientific output. Example: “Ky Fan selects a minimizing plane for each supplied rank, but does not select rank; native CCDR data supply no stability operator or cross-rank capacity, so the direct event rank remains underdetermined. Under explicit KK and residue premises, a separate sequential cascade criterion is available.”

## 0.2 S91 baseline carried without promotion

| Layer | S91 terminal | Binding decision | S92 treatment |
|---|---|---|---|
| UPDATE | `UPDATE_FORCED_GIVEN[AD-104 + AFFINE_MAP + WEAK_STAR_CONTINUOUS + DIRAC_COMPATIBLE]` | AD-113 | CONDITIONAL; each hypothesis remains explicit in the rank-r update statement |
| SELECTION/CASCADE | `MATCHING_SUPPLIED`; STAR-FRAME 2/81; `HISTORY_PATH_DEPENDENT[(1,1,1,2)]` | AD-115 | Search second-neighbourhood stars first; supplied matching remains a premise wherever no native result is proved |
| Holonomy | Fock comparator order 1920, twisted index-2 subgroup of W(B5) | AD-114 | State “isomorphic to W(D5), not equal to the chosen realization”; comparator PARTIAL |
| TRANSPORT/FIELD | `LEVI_IRREDUCIBLE[CX86-PENCIL]`; scoped connection no-go; non-abelian NOT_DERIVED | AD-116 | Class C comparator-only; STRICT NO_GO scoped to missing native data, not universal impossibility |
| ORIENTATION | `MONODROMY_OBSTRUCTED[Z2]` | AD-117 | Double cover is native only if constructed from native data; remains obstructed unless a native cover is proved |
| 81/73 | BLOCKED | AD-118 | Retire from active narrative and all status arguments; retain historical audit records |
| FAMILY | INDEX_ONLY; FAMILY_UNDERDETERMINED | AD-119 | BWB/Kodaira MODULO only; no multiplicity theorem means UNDERDETERMINED |
| SST-91 | STRICT NOT_ESTABLISHED; SPLIT_ALL NOT_ESTABLISHED | — | Recompute from S92 verdicts; do not inherit a terminal |

Carry by exact artifact reference and provenance, not by re-running except where assigned regression: S91 barycentric theorem and three countermodels; \(b_1=65\), 17 components; 94-triangle classes (60 scalar-phase, 34 mixing); RESIDUAL_UNIFIED; Fock twisted-group comparator; SAME_ROLE monodromy (94/94 triangles, 58/65 fundamental cycles); \(\chi(\mathrm{Gr}_{\mathbb C}(2,5),\mathcal O(k))=1,10,50,175\); S91 history classes 35/21/28 and 70/56/84; T6567 tied first-event readings. Preserve the scope of every carried claim.

## 0.3 Hard core under AD-120

Kept as formal premises:

- local dimensional reduction;
- asynchronous local events; no globally synchronous collapse;
- information is re-encoded, not lost (§1.1), with residue bookkeeping explicit;
- saturation \(\chi\to1\) remains the proposed trigger principle, but its precise rank-r application is investigated.

Reclassified by author directive:

\[
\text{one dimension per local event}\quad\longrightarrow\quad\texttt{OPEN\_HYPOTHESIS\_RANK\_ONE}.
\]

AD-54 is narrowed: \(k\to k-1\) is the rank-one instance only. AD-59 is superseded: rank-r events are first-class hypotheses. Do not assume rank one, rank greater than one, a fixed rank, or any universal update order.

Do not:

- infer physical rank from the number of minimizing directions, an eigenspace multiplicity, an algebraic plane dimension, geometric factorization, or endpoint dimension;
- invent dynamics or a Hessian and label it native;
- conflate a cascade stopping index with one-event rank;
- identify a global Euclidean projection with a general local event on a curved body;
- replace the collapse mechanism with oscillating crystallization or time-crystal dynamics;
- infer a rank law from the endpoint bound.

### Endpoint bound (Rule 80)

Under AD-121, \(D=k\) spacetime and \(n=k-1\) spatial dimensions. Retaining a four-dimensional terminal spacetime after one event requires

\[
D-r\ge4\quad\Longleftrightarrow\quad r\le k-4=n-3.
\]

This is an endpoint admissibility bound, not an event law. For finite models whose variable \(d\) is spatial dimension, \(D=d+1\) and the endpoint-admissible maximum is \(r\le d-3\):

| Spatial model dimension d | Spacetime D | Endpoint-admissible maximum rank |
|---:|---:|---:|
| 3 | 4 | 0 (no positive-rank event can retain D=4) |
| 4 | 5 | 1 |
| 5 | 6 | 2 |
| 6 | 7 | 3 |

Still run d=3 and higher-rank d=4–6 cases as mathematical model experiments, but mark them `MODEL_ONLY_ENDPOINT_INADMISSIBLE` where appropriate. Never silently remove such data from mathematical tables; provide a separate physically endpoint-admissible subset.

### Six quantities remain distinct

For every event/history record separately track:

\[
n_{\rm geom}(e)=\dim E_e,\quad n_{\rm enc},\quad n_{\rm large},\quad n_{\rm retrig},\quad N_{\rm events},\quad n_{\rm peaks}.
\]

Also report \(R_{\rm total}=\sum_e n_{\rm geom}(e)\) for a history when useful. In general \(N_{\rm events}\ne R_{\rm total}\); for nonzero event ranks, \(N_{\rm events}\le R_{\rm total}\), with equality only if every event is rank one. Do not invent a universal inequality involving \(n_{\rm peaks}\): derive it from §9 or provide a countermodel. Explain the effect on the one-residue-per-stage reading without importing numerical rates or physical scales.

Numerology firewall remains unchanged: no rates, times, couplings, masses or cosmological numbers enter or leave; \(\tau_{\rm local}\) appears only as a symbolic ordering relation; 0/54 N-gates unchanged; nothing adopted.

## 0.4 Dimension convention and capacity-index gate (AD-121)

Use the unambiguous convention:

\[
D=k\quad\text{(spacetime)},\qquad n=D-1=k-1\quad\text{(spatial)}.
\]

An n-dimensional spatial body \(V_n\) has boundary dimension \(n-1=k-2\). Let \(A_j(\partial V)\) denote the j-dimensional measure of the indicated boundary. In D-dimensional spacetime, \([G_D]=L^{D-2}\), and the entropy-area term uses a \((D-2)\)-dimensional measure. Thus the dimensionally consistent pre-event capacity is

\[
\boxed{\mathcal B^{\rm pre}_{D}(V)=\frac{A_{D-2}(\partial V)}{4G_D}}
\]

and is dimensionless in units with the usual entropy normalization. Under \(D=k\), this is \(A_{k-2}/(4G_k)\), not \(A_{k-1}/(4G_k)\).

After a rank-r spatial reduction, the residual spacetime dimension is \(D-r\), the residual spatial dimension is \(n-r\), and the residual boundary dimension is \(D-r-2=k-r-2\). The corresponding post-event capacity candidate is

\[
\mathcal B^{\rm post}_{D,r}(V')=\frac{A_{D-r-2}(\partial V')}{4G_{D-r}},
\]

provided the entropy-area law is meaningful on that residual spacetime. Distinguish this destination capacity from the source/pre-event capacity. For r=1,

\[
\mathcal B^{\rm pre}_{D}=\frac{A_{D-2}(\partial V)}{4G_D},\qquad
\mathcal B^{\rm post}_{D,1}=\frac{A_{D-3}(\partial V')}{4G_{D-1}}.
\]

Do not write a single ambiguous \(\mathcal B_{D,r}\) where pre-event and post-event meanings differ. The alternative source reading in which its symbol k denotes spatial dimension must be reported separately with \(D=k+1\), giving \(A_{k-1}/(4G_{k+1})\) if the spacetime Newton constant is indexed by its actual dimension. Also quote the source's literal indices as written and flag any literal dimensional mismatch; do not repair source text silently.

Every formula depending on dimension convention must carry the convention explicitly. No source text is amended by this audit.

## 0.5 Typed event objects, local event map and equivalence

### Physical and algebraic objects

At a trigger point \((x,t)\), the physical collapse subspace is a real subspace of the **spatial tangent space**, not the full spacetime tangent space:

\[
\mathcal S_x\subset T_x\mathcal V_D,\quad \dim\mathcal S_x=n=D-1,\qquad E_{\rm coll}(x,t)\subset\mathcal S_x,\quad \dim_{\mathbb R}E_{\rm coll}=r.
\]

The local spatial distribution/slice \(\mathcal S_x\) and its transformation under chart changes must be defined. If CCDR does not supply it, record the missing spatial structure as an explicit premise/blocker; do not treat all D spacetime directions as collapse candidates or silently discard time. No global foliation is assumed merely from local asynchronous evolution.

It is distinct from the P7 algebraic fold plane \(Q\subset L_x\cong\mathbb C^5\), \(\dim_{\mathbb C}Q=2\). Rule 72 applies: no identification without a proved typed map specifying field, dimensions, metric/projector, equivariance and naturality.

### Local event map (AD-127)

The generic physical object is a **local** partial event map supported in a neighbourhood \(U_x\), not a projection of the entire curved body by a single tangent-space plane. Collapse directions lie in the local spatial subspace \(\mathcal S_x\subset T_x\mathcal V_D\). Use a typed local map

\[
F^{\rm loc}_{x,t,r,E}:\mathcal K_n|_{U_x}\longrightarrow\mathcal K'_{n-r}|_{U'_x},
\]

with \(E\subset\mathcal S_x\subset T_x\mathcal V_D\). Outside the event support, the state is unchanged unless a source rule states otherwise. The event record stores \((x,t,r,E,\text{orientation},\text{rank provenance},\text{support})\).

Local chart linearization may use \(\pi_{E^\perp}\) on the tangent model. It is not automatically a global map on \(K_D\). Require overlap/gluing compatibility, no double application on overlapping supports, and consistency of transported measures and residues. Global orthogonal projection is permitted for explicitly Euclidean finite models (boxes, selected ellipsoids, etc.) but must be labeled `GLOBAL_EUCLIDEAN_MODEL`, not elevated to the general physical law.

### Three event classes

- `DIRECT`: one trigger, one chosen \(E_r\), one event record, rank \(r\).
- `SEQUENTIAL`: multiple separately admissible rank-one triggers, each with its own intermediate state and event record.
- `UNRESOLVED_SEQUENTIAL`: still multiple rank-one event records, but crossing order is unresolved at the declared symbolic resolution; for crossings \(t_1<\cdots<t_m\), report only \(|t_i-t_1|\prec\tau_{\rm local}\). This does not merge them into one direct event.

### Two equivalence relations (AD-126)

The former single relation made direct rank-r events automatically inequivalent to sequential rank-one histories because it included \(N_{\rm events}\). That makes irreducibility tautological. Replace it with two relations:

1. **Outcome equivalence** \(\sim_{\rm outcome}\): compare the physical terminal outcome, excluding pure history counters. Required components: final body (or local post-event patch with the same gluing boundary), transported measure, covariance, total induced orientation class on \(\Lambda^rE\), residual stabilizer as an actual action/group up to the declared conjugacy notion, total residue partition, and total geometric defect/codimension. Do not include \(N_{\rm events}\), the number/order of intermediate stages, or \(n_{\rm retrig}\) as outcome invariants. Intermediate admissibility is checked separately as a prerequisite for a candidate sequential reproduction.
2. **History equivalence** \(\sim_{\rm history}\): compare the full ordered event records, event classes, intermediate states and admissibility, \(N_{\rm events}\), \(n_{\rm retrig}\), all six quantities, per-stage residue, stage order and provenance. It deliberately distinguishes direct and sequential histories even when their final physical outcomes agree.

Also report coarser comparison levels: `GEOMETRY_ONLY`, `GEOMETRY_PLUS_MEASURE`, and full `OUTCOME`. Never use the history relation to decide physical irreducibility.

**Irreducibility (revised Rule 73):** a direct rank-r event is outcome-irreducible iff no admissible sequential history with the same total geometric defect is \(\sim_{\rm outcome}\)-equivalent to it. A sequential candidate is admissible only if every intermediate state satisfies the applicable trigger, selector, locality and update rules. Factorization of a geometric projection alone is not evidence of a sequential physical history.

### Functoriality and projection categories

Pushforward functoriality is

\[
(G\circ F)_\#\mu=G_\#(F_\#\mu)
\]

for composable measurable maps in the declared measure category. This does **not** imply that composition of arbitrary orthogonal projections is the orthogonal projection onto the complement of the sum of the original planes.

For quotient maps, prove the general statement:

\[
V\xrightarrow{q_1}V/E_1\xrightarrow{q_2}(V/E_1)/\bar E_2,
\]

where \(\bar E_2\subset V/E_1\). If \(\widetilde E_2=q_1^{-1}(\bar E_2)\), then the composite quotient is canonically isomorphic to \(V/\widetilde E_2\); for a chosen lift/complement \(L_2\), this is \(V/(E_1+L_2)\). State the quotient/lift and kernel hypotheses precisely.

For orthogonal projections, if the second plane is represented in the intermediate space, \(\bar E_2\subset E_1^\perp\), with the induced metric, prove

\[
\pi^{E_1^\perp}_{\bar E_2{}^\perp}\,\pi_{E_1^\perp}
=\pi_{(E_1\oplus\bar E_2)^\perp}.
\]

Give exact counterexamples for untransported non-orthogonal planes in the original ambient space. Do not claim \(\pi_{E_2^\perp}\pi_{E_1^\perp}=\pi_{(E_1\oplus E_2)^\perp}\) in that setting.

### Orientation and stabilizers

For r=1, orientation is a sign. For rank r, a direct event records an orientation of the one-dimensional determinant line \(\Lambda^r E\). Map an ordered sequential orthonormal transported frame \((\varepsilon_1,\ldots,\varepsilon_r;\sigma)\) to its wedge orientation, whose sign in a fixed reference frame is \((\prod_i\varepsilon_i)\operatorname{sgn}(\sigma)\). For non-orthogonal lifts, include the sign of the relevant change-of-frame determinant; do not omit it. Compute fibres of this forgetting map: a direct event retains total orientation but generally forgets order and per-stage signs.

Compare stabilizers by computing the actual stabilizer of each model/event. \(O(r)\times O(n-r)\) is a candidate for an unoriented isotropic r-plane; an oriented plane can have a smaller stabilizer. \(O(1)^r\times O(n-r)\) is a candidate for an ordered coordinate-axis history. Do not assume these are the answer outside the stated symmetry model.

### Direct/sequential outcome reduction

Prove or refute that, once the same final body and measure maps are functorially composed, remaining outcome differences are exhausted by: intermediate admissibility, induced orientation, residual stabilizer, residue partition and additional explicitly listed physical invariants. Event count and ordering distinguish histories, not outcome equivalence. If covariance or a higher moment is not determined by the measure read set, identify it as an additional invariant rather than assuming it.

## 0.6 Status vocabulary

Carry S91 labels and the project status vocabulary. New event-rank labels:

- `RANK_ONE_FORCED[scope; premises]`
- `RANK_STATE_DEPENDENT[rule; premises]`
- `RANK_BOUNDED[r_max(D)=f(D); premises]`
- `RANK_UNDERDETERMINED[missing object]`
- `RANK_SUPPLIED[rank is an input, not selected]`

Path A:

- `CRITICAL_MULTIPLICITY[m; stratum]`
- `GENERIC_SIMPLE[codim; family scope]`
- `SYMMETRY_FORCED_DEGENERACY[group; hypotheses]`
- `BRANCH_SELECTED[isotropy subgroup; r; hypotheses]`
- `MODE_DIRECTION_MAP[proved | candidate | absent]`
- `NO_STABILITY_OPERATOR[missing object]`

Path B:

- `KY_FAN_NESTED[scope]`
- `RANK_NOT_SELECTED_BY_LINEAR_FUNCTIONAL`
- `CROSS_RANK_CURRENCY[chi | none]`
- `SELECTOR_RANK_NATIVE[rule; scope]`

Path C:

- `CAPACITY_DERIVED[r; convention; premises]`
- `CAPACITY_INSERTED[reason]`
- `REDUCES_TO_R1[exact statement]`
- `AVALANCHE[sequential; rho/f/KK premises]`
- `AVALANCHE_STOPS[m_cascade; criterion]`
- `CHANNEL_DIRECTION_MAP[proved | candidate | absent]`

Path D:

- `DIRECT_OUTCOME_EQUIV_SEQUENTIAL[invariants]`
- `DIRECT_OUTCOME_IRREDUCIBLE[witness]`
- `PHYSICALLY_INCOMPARABLE[reason]`
- `HISTORY_DISTINCT[history invariants]`

Dynamics provenance:

- `CANDIDATE_DYNAMICS[name]` (never native without a source quote and derivation).

Use the existing core statuses (`PROVEN_AND_IMPLEMENTED`, `PROVEN_COMPUTER_ASSISTED`, `PARTIALLY_PROVEN`, `CONDITIONAL`, `NUMERICAL`, `FALSIFIED`, `NO_GO`, `NO_GO_SCOPED`, `UNDERDETERMINED`, `BLOCKED_WITH_EXACT_REASON`, `OPEN`). Never use a new label to conceal weaker evidence.

## 0.7 ★ terminal discipline

Rule 55 remains binding: every ★ task must end in a terminal verdict—proved, conditional, no-go/scoped no-go, underdetermined, blocked with exact reason, falsified or not derived. `RECORDED`, `RECORDED_POST_HOC`, `CARRIED`, `PARTIALLY_PROVEN` and `OPEN` are not terminal for ★ tasks. Verifier must report zero violations.

## 0.8 Anti-laundering rules — Rules 71–85

Rules 1–70 are carried and must be retrieved and hash-verified at preflight. New rules:

**Rule 71 — Rank is an event property.** Read r from a typed event record. Never infer it from minimizer count, eigenvalue multiplicity, plane dimension outside the typed event, factorization, endpoint difference or cascade length.

**Rule 72 — Physical versus algebraic planes.** `PhysicalCollapseSubspace` and `AlgebraicFoldPlane` are distinct typed objects. Any map between them must prove field compatibility, dimensions, metric/projector semantics, equivariance and naturality.

**Rule 73 — Outcome irreducibility, not history tautology.** Direct-event irreducibility is decided with \(\sim_{\rm outcome}\), after testing every admissible sequential history. \(\sim_{\rm history}\) retains event counts and intermediate records but cannot define physical irreducibility.

**Rule 74 — Multiplicity is not rank.** A critical eigenspace of dimension m does not imply r=m. Need nonlinear mode selection and a proved mode-to-geometric-direction map.

**Rule 75 — No inserted capacity.** A higher-rank capacity must be derived from the information principle, with dimensions, entropy interpretation and exact rank-one consistency. Inserting a codimension-r area expression is `CAPACITY_INSERTED`.

**Rule 76 — Cross-rank comparability.** Comparing different r requires a dimensionless, natively derived and semantically comparable quantity. A selector that chooses E only after r has been supplied does not select r.

**Rule 77 — Dynamics provenance.** Any evolution equation not quoted/derived from CCDR is `CANDIDATE_DYNAMICS`. If no native stability functional/operator exists, Path A must say `NO_STABILITY_OPERATOR` or `RANK_UNDERDETERMINED`.

**Rule 78 — Dimension convention.** State D, n and boundary measure dimension in every formula; report alternative source index reading and literal-source mismatch explicitly.

**Rule 79 — Generic versus stratum.** State whether a rank claim is generic, symmetry-stratum, tie-locus, lattice-only or finite-only. Separate generic LCG/W90 from lattice TS89 statistics.

**Rule 80 — Endpoint is not event law.** The terminal-spacetime condition r≤D−4 is only an admissibility cap.

**Rule 81 — Delta release.** Public upload delta is computed against the actual current public head, with delete list and mode restoration. Archive must equal FINAL tree. Never self-compare.

**Rule 82 — External comparators.** Zel'dovich/Doroshkevich, T-web, von Neumann–Wigner, equivariant branching, Busse mode competition, BWB/Kodaira and KK reduction are `EXTERNAL_COMPARATOR`; assumptions stated; never establish a native CCDR result.

**Rule 83 — Local event support.** A tangent-plane event at x is local. Global projection of K is allowed only for explicitly declared Euclidean finite models. General physical use requires local chart definition, gluing and overlap consistency.

**Rule 84 — Cascade length is not event rank.** \(m_{\rm cascade}\) counts sequential re-trigger stages. It must never be labelled or substituted for \(r_{\rm direct}\) without a separate theorem proving a single trigger and one event record.

**Rule 85 — Occupancy tensor gate.** Before Ky Fan monotonicity, PSD claims, eigenvalue-cluster statistics or rank rules, prove the exact type, symmetry/self-adjointness, finiteness and (separately) positive-semidefiniteness of \(\mathcal U\). If only symmetry is proved, use the general Hermitian Ky Fan theorem but do not assume monotonicity in r.

## 0.9 Do not repeat except as regression

Do not repeat S91 Blocks B–F, S90 Theorems 1–7, S89 LOCAL tables, S88 EDGE-LEVI, S86 closure, S89 L2 \(2^{21}\) search (unless the pool changes), or D-STRAT (k=5), except where a named S92 task requires regression or an amended definition changes the result.

---

# 1. INPUT STATE, PREFLIGHT AND PROVENANCE

## 1.1 Repository preflight

Re-fetch `ccdr-derivation-audit` at execution. Record the actual branch HEAD, parents, tree, public/default HEAD, working-tree status, runtime versions, operation count, graph node/edge counts and task pointer. Do not assume the prompt-preparation SHA is still current.

At prompt preparation, prior audit records identified public HEAD `26763d8cf3959157cf651f27673602e6a614d1ba` and S91-FINAL `9d6281e8b37f5ade1991ef96e28f6b84e224cfae` (tree `1f5e6afd`). The GitHub branch fetch available during prompt preparation returned the S91 report/handoff and S91 audit files; the expected Session92 prompt and report paths were not found. Treat these as **prompt-preparation observations**, not live execution values. Re-fetch all refs and files at T6701.

S91 bundle chain to resolve by full SHA and git object inspection:

| Ref | Full SHA |
|---|---|
| S91-MERGE | `dd46ac1a4322f8edad3664ba2ea1844a0ad284cb` |
| S91-PREREG | `6f2335f3a46df2ab6fe2ba1d4ae22e075a5d4fe7` |
| S91-FLOW | `1a17fff9b3f586d092f83ddd0939e6273e38e6ff` |
| S91-RESULTS | `ffa49bf3a3bbcd73396bfdd2fd6906c89d98441b` |
| S91-VERIFY | `ead01e6f40f34006d8fdd4024a8d5b29bdfa5d7a` |
| S91-FINAL | `9d6281e8b37f5ade1991ef96e28f6b84e224cfae` |

At execution run and save machine-readable output for at least:

```bash
git status --short
git branch --show-current
git rev-parse HEAD
git rev-parse origin/ccdr-derivation-audit
git show -s --format=fuller HEAD
git show -s --format=%T HEAD
git log --graph --oneline --decorate -25
git ls-tree -r --full-tree HEAD
```

## 1.2 S91 bundle and baseline

Verify `session91.bundle` with `git bundle verify` and `git bundle list-heads`. Resolve MERGE/PREREG/FLOW/RESULTS/VERIFY/FINAL and refs session80–86, 88–91; Session87 void per AD-86. Reproduce S91 baseline on the correct S91-FINAL tree, not on a partial VERIFY tree:

- SHA256SUMS 15/15 (or record changed manifest count if source differs);
- focused Maven baseline (reported S91: 7 tests, 0 failures/errors; rerun);
- independent S91 check (reported 19/19; rerun);
- S91 verifier (reported 54/54 and mutants 34/34; rerun);
- record `CI_NOT_RUN` unless CI is actually run.

S91 itself reported a pre-existing all-1880 operation test error. Reproduce or confirm the current scope; do not silently relabel it as a new regression.

## 1.3 J1–J7 audit carry and corrections

| ID | Finding | S92 action |
|---|---|---|
| J1 | Public squash omitted S90 tools/evidence, G2 fix, `.gitattributes`, modes; prior delta was computed from MERGE | S92-MERGE and public delta from actual public head; rule 81 |
| J2 | S91 archive was VERIFY rather than FINAL; delivered-tree check was circular | Archive exact FINAL tree; compare public head to release and dry-run result to FINAL |
| J3 | S91 extent/history classes and T6560 tie locus were conflated | Correct T6560 reading; reproduce extent-gap sets separately from actual \(\mathcal U\) spectrum |
| J4 | Isotropy sentence was promoted to full occupancy degeneracy | Make \(\mathcal U=cI\) conditional on metric, equivariance, tensor type and absence of anisotropic sources |
| J5 | Post-fold saturation ratio needs actual intermediate body and KK volume/length convention | Re-index under AD-121; separate direct capacity from sequential cascade |
| J6 | Source mixes spatial and spacetime meanings of k | AD-121 convention gate before all formulas |
| J7 | Family over \(\Lambda(5)\) constant product; STAR-FRAME effectively negative; D_FOLD is two-fold edge | Retain; typed E_coll→Q test only |

Do not amend CCDR v7.10 or Synthesis v3.9 in this audit. Quote by blob and line.

## 1.4 Required inputs

S91 outputs: `SESSION91_REPORT_T6531_PLUS.md`, `SESSION91_HANDOFF.md`, `RELEASE_S91.json`; `STATE_UPDATE_S91.md`, `Q_SELECTION_S91.md`, `VERTEX_TRANSPORT_S91.md`, `ORIENTATION_S91.md`, `FAMILY_FRAME_SPACE_S91.md`, `SST91_*`, `PROVENANCE_S91.md`; `docs/audit/evidence/session91/*`; `tools/session91/*`.

Code: `Session91*.java`, `Session90*.java`, `Session89Cascade.java`; S85 TransitionState (G_k matching/fold address); U86-BLD building operations; P1 CDT/tensor-network operations only if present and independently usable. If unavailable, record exact blocker rather than invent a parallel engine.

Texts, quote by blob SHA and line:

- CCDR v7.10 blob `6ed06504`: §§1.1, 1.2, 3.1, 3.6 (I_k, F[∂V], δF=0, δ²F>0), 3.7.1–3.7.3, OP19, OP20, §9;
- Synthesis v3.9 blob `9ac4bba1`: ¶120 and ¶655.

---

# 2. AUTHOR DECISIONS — AD-113–130

All binding answers must be stored in `docs/audit/AUTHOR_DECISIONS_S92.json`. AD-1..112 are carried. AD-54 is narrowed and AD-59 superseded by AD-120. No text amendments are authorized.

## 2.1 Previously answered and binding

| AD | Answer | Binding treatment |
|---|---|---|
| AD-113 — AFFINE, WEAK*, DIRAC | YES | Keep AFFINE_MAP, WEAK_STAR_CONTINUOUS and DIRAC_COMPATIBLE as independently visible hypotheses. UPDATE remains CONDITIONAL, including every rank-r statement. |
| AD-114 — twisted group | YES | Describe the twisted 1920-element group as isomorphic to W(D5), not equal to the chosen realization. Comparator PARTIAL; no representation/embedding/action equivalence is implied. Preserve the explicit isomorphism construction and verify its domain/codomain. |
| AD-115 — second-neighbourhood stars | SEARCH FIRST | Search native second-neighbourhood stars before any supplied matching at 79 non-frame vertices. Where not proved, MATCHING_SUPPLIED remains a premise. Do not invent a matching after failed search. |
| AD-116 — Levi class C | YES, comparator-only | Class C is extra structure. STRICT TRANSPORT/FIELD remains NO_GO, scoped to exclusion by the strict native-data requirement, not universal impossibility. |
| AD-117 — orientation cover | YES | A double cover is native only if built from native data (Rule 63). No external cover bypass. ORIENTATION remains obstructed unless native construction succeeds. |
| AD-118 — 81/73 | YES, retire | Retire from active narrative and status arguments; retain historical records for traceability. No layer status may depend on it. |
| AD-119 — BWB/Kodaira | MODULO only | External comparator with assumptions; no CCDR conclusion without a verified map. FAMILY remains UNDERDETERMINED until a native multiplicity theorem. |
| AD-120 — rank-one assumption | OPEN_HYPOTHESIS_RANK_ONE | Keep locality, asynchrony and saturation; AD-54 is only the r=1 instance; AD-59 superseded; no assumed event rank. |

## 2.2 Pending inherited decision

AD-85 remains PENDING and is recorded separately. It governs only SPLIT_ALL, which must be reported independently from STRICT.

AD-88..91, AD-98..103 and AD-108..112 retain their S91 answer/default records. Do not reopen without a named contradiction or a new author decision.

## 2.3 AD-121–130 — binding answers and pending default

| AD | Question | Binding answer and qualification |
|---|---|---|
| **AD-121** | Dimension convention | **YES:** D=k spacetime; n=k−1 spatial. Re-index all boundary and capacity measures: initial spatial boundary dimension k−2. Report the alternative source reading separately with dimensionally correct spacetime Newton-constant index, and quote literal source indices without amendment. |
| **AD-122** | KK relation | **YES, CONDITIONAL / EXTERNAL_STANDARD.** Permit \(G_{D-r}=G_D/\operatorname{Vol}_r(F)\) only with compactification topology, fibre, normalization and induced measure stated. For r=1, length means the compact fibre circumference in the standard circle convention; extent/diameter/mean width is not automatically that circumference. All consequences remain conditional. |
| **AD-123** | Gradient flow | **YES, CANDIDATE ONLY.** Evaluate gradients of F[∂V] or I_k as candidate dynamics. Keep them separate; they cannot change the native Path A verdict. |
| **AD-124** | Entropy | **S conserved** as total information. f_j is only the fraction transferred from the active sector to the residue sector; it is not destruction of total information. Keep f_j symbolic. |
| **AD-125** | Physical plane to Q | **YES, investigate.** Require a native typed, field-compatible, equivariant map; no identification by equal dimension or by the name D_FOLD. |
| **AD-126** | Direct/sequential equivalence | **REVISE.** Use \(\sim_{\rm outcome}\) for physical outcome/irreducibility and \(\sim_{\rm history}\) for complete event history, counts and intermediate records. Rule 73 uses outcome equivalence only. |
| **AD-127** | Local event map | **YES.** Generic physical event is local to a neighbourhood and requires chart/overlap/gluing compatibility. Whole-body Euclidean projection remains a finite-model special case only. |
| **AD-128** | Cascade length versus event rank | **YES.** Use \(m_{\rm cascade}\) for sequential rank-one stages and \(r_{\rm direct}\) for one-trigger rank. Do not identify them. |
| **AD-129** | Occupancy tensor type | **YES.** Establish exact source contraction, tensor type, symmetry/self-adjointness, finiteness and PSD status separately before relying on positivity, monotonicity or cluster statistics. |
| **AD-130** | Spatial tangent structure | **PENDING DEFAULT: YES.** Collapse directions must lie in a source-native local spatial distribution \(\mathcal S_x\) of rank D−1. If the source does not define it, treat it as an explicit supplied premise and keep all rank conclusions conditional; never allow a collapse direction to remove the time direction. |

Every AD is immutable after preregistration unless the author creates a later AD. Record defaults and their binding consequences explicitly.

---

# 3. MATHEMATICAL TARGETS

## 3.1 Foundations — Block B

Implement typed `PhysicalCollapseSubspace`, `EventRecord`, `RankProvenance`, `EventClass`, `LocalEventMap`, `OutcomeEquivalence`, `HistoryEquivalence`, `CascadeState` and `RankCandidate`. Keep the local general object distinct from the Euclidean test model.

For the measure update, extend the S91 barycentric theorem to the local map with AD-113 hypotheses visible. State exact measure category, mass condition, map regularity, chart/support and gluing conditions. If a global glued update is not affine, do not claim S91 theorem applies globally; issue a scoped conditional/blocked verdict.

For composition, prove the quotient-map theorem generally, the induced-orthogonal-projection theorem under exact intermediate orthogonality, and explicit counterexamples for untransported non-orthogonal orthogonal projections.

Implement \(\sim_{\rm outcome}\), \(\sim_{\rm history}\), coarser comparisons, and the Rule-73 irreducibility checker. The checker must enumerate admissible histories, not all algebraic factorizations.

Compare orientation and stabilizers. A direct rank-r event records total orientation of \(\Lambda^rE\); ordered sequential data contain more history information. Compute actual stabilizers per model rather than assuming candidate product groups.

## 3.2 Path A — critical modes (Block C)

### Native functional / second-variation audit

For each candidate source object quote and type the exact domain/codomain and variation:

- \(\chi_D\) (§1.1/§3.1);
- \(I_k\), \(F[\partial V]\), \(\delta F=0\), \(\delta^2F>0\) (§3.6);
- \(U_a\) and \(M_{ab}\) (§3.7.2).

Determine whether a genuine fold-deformation space, topology/norm, first variation and second variation are supplied. The words \(\delta F=0\), \(\delta^2F>0\) do not by themselves define a stability operator on the event's deformation modes. If missing, use `NO_STABILITY_OPERATOR[exact missing object]`.

### Genericity comparator and native restriction

For real symmetric matrices, multiplicity-m degeneracy has codimension \(m(m+1)/2-1\) in the unrestricted real-symmetric matrix space (external comparator). For diagonal axis-aligned families, equality of two diagonal entries is codimension one. Prove a native genericity statement only after identifying the actual CCDR occupancy/stability family, its parameter manifold and transversality. A generic matrix theorem does not automatically apply to a symmetry-constrained or diagonal CCDR subfamily.

### Conditional isotropy (J4)

Quote the §3.7 residual-relaxation statement. Prove the conditional implication:

1. residual tangent metric is isotropic under the relevant O(n) action;
2. the occupancy construction is equivariant under this action;
3. \(\mathcal U\) is a finite symmetric rank-two tensor on the spatial tangent space;
4. matter, Weyl, tidal, residue and extrinsic-curvature contributions do not regenerate anisotropy.

Then \(\mathcal U=cg_{\mathcal S}\), hence \(\mathcal U=cI\) in an orthonormal spatial frame. If any hypothesis is absent, do not claim full degeneracy. Identify the exact anisotropy source and its transformation law/order if the source defines it. With \(\mathcal U=cI\), the minimal eigenspace is all of the residual spatial tangent space; explicitly test the conflict with the endpoint bound and do not clip the cluster rank after the fact.

### Equivariant branching and mode competition

For O(n) acting on \(\mathrm{Sym}^2_0(\mathbb R^n)\), classify axial isotropy subgroups and fixed-point spaces. The candidate \(O(p)\times O(n-p)\) splitting does not by itself prove a collapse rank; prove the map from branch/eigenspace to physical thinning directions. The cubic invariant \(\operatorname{tr}A^3\) exists for appropriate n, but its mere presence does not automatically prove transcritical bifurcation or choose oblate/prolate branch. Derive the normal form and coefficient from a native functional or report UNDERDETERMINED. For n=2 the traceless-symmetric cubic invariant vanishes identically; analyse quartic terms if data permit.

For the S_m-symmetric candidate potential

\[
V(a)=-\mu\sum_{i=1}^n a_i^2+\beta\sum_{i=1}^n a_i^4+\gamma\sum_{i<j}a_i^2a_j^2,\qquad \beta>0,
\]

calculate the **full n-mode Hessian**. For n≥2 and β>0, the quartic form is nonnegative for γ≥0 or, when γ<0, γ≥−2β/(n−1). For the full potential with μ>0 to be coercive, require strict γ>−2β/(n−1) when γ<0; at equality the quartic has a flat equal-amplitude ray and the negative quadratic makes the full potential unbounded below. For an equal-amplitude branch with exactly m active coordinates and \(m<n\), stationarity requires \(x=a^2=\mu/[2\beta+\gamma(m-1)]>0\). The active splitting modes require \(\gamma<2\beta\), whereas inactive transverse modes require \(\gamma>2\beta\). Thus a strict full-space local minimum with 0<m<n is generally impossible in this quartic truncation; \(\gamma=2\beta\) is marginal and higher-order terms are required. For the full n-mode branch, active splitting stability requires \(\gamma<2\beta\), together with positive radial curvature and quartic boundedness. Derive \(\beta,\gamma\) from native data or label them underdetermined. Never repeat the incomplete claim that \(\gamma<2\beta\) alone proves full stability of a partial m-mode branch.

Candidate gradient flows from AD-123 are reported separately as `CANDIDATE_DYNAMICS`; calculate all active and inactive Hessian directions, not only the active subspace.

A mode-to-direction map requires a proved, equivariant map from critical modes to independent vectors/subspaces in the spatial tangent space \(\mathcal S_x\), including its kernel and rank. Multiplicity alone is insufficient.

## 3.3 Path B — Grassmannian selector (Block D)

### Occupancy tensor gate (AD-129)

Recover the exact §3.7.2 formula and type of every factor in the source contraction. A candidate form is

\[
\mathcal U_{ab}=\int\left[\rho+\frac{c_W}{G_D}W_D\right]\omega_{ab}\,d^D x,
\]

but do not code this as a tensor until the source defines the index type, contraction, normalization of \(M_{ab}\), symmetry and integrability. Prove separately:

- \(\mathcal U\) is real symmetric/self-adjoint;
- \(\mathcal U\) is finite on the frozen state;
- \(\mathcal U\succeq0\), if claimed.

If PSD fails or is unproved, no positivity-based monotonicity conclusion may be used. If symmetry fails, the real-symmetric Ky Fan/cluster statements are inapplicable until the correct Hermitian/symmetric operator is constructed.

### Ky Fan theorem and its scope

For a real symmetric \(\mathcal U\) with ordered eigenvalues \(\lambda_1\le\cdots\le\lambda_n\),

\[
\min_{E\in\mathrm{Gr}(r,n)}\operatorname{tr}(P_E\mathcal U)=\sum_{i=1}^r\lambda_i.
\]

A minimizing r-plane is unique iff \(\lambda_r<\lambda_{r+1}\). When the gap fails, describe the exact Grassmannian family of minimizers. For one fixed operator, minimizing subspaces can be chosen as a nested spectral flag; direct-vs-sequential equivalence under compression requires the correct induced metric/operator at every step.

The increments of the minimum are \(m_{r+1}-m_r=\lambda_{r+1}\). Thus the minimum is nondecreasing in r only if the relevant eigenvalues are nonnegative (for all r, PSD). The Ky Fan functional selects E after r is specified; it does not select physical event rank. Prove the PSD condition or state the general indefinite result.

### Correlation and nonlinear selectors

Give exact off-diagonal \(\mathcal U_{ab}\) witnesses on LCG/W90 where the best pair is not the two least-occupied coordinate axes. Evaluate isoperimetric, log-det/volume and fourth-moment candidates; label each native or candidate; test nesting and cross-rank selection.

A dimensionless \(\chi\) is not automatically a valid cross-rank currency. Prove its derivation, units, entropy meaning, normalization and comparability across different residual dimensions. Otherwise rank is supplied.

### Box extent strata versus actual occupancy spectra

T6777 must reproduce S91's **extent-gap sets** as sets, including the triple-tie intersection, and the original history counts as regression. For an axis-aligned uniform box, the covariance matrix is \(M=\operatorname{diag}(a_i^2/12)\), so extent equalities coincide with covariance eigenvalue equalities. They do not automatically coincide with the spectrum of the full \(\mathcal U\) once off-diagonal correlations/Weyl terms are included.

T6778 separately computes the actual eigenvalues, multiplicities and gaps of \(\mathcal U\) on LCG/W90 and other frozen data. Do not substitute the extent-gap classification for this calculation.

### Spectral-cluster candidate

Define the candidate \(r=\operatorname{mult}(\lambda_{\min})\), \(E=\ker(\mathcal U-\lambda_{\min}I)\). It is a frame-free spectral-subspace rule for a fixed self-adjoint operator, but is not a native physical event law until the tensor and nonlinear trigger are derived. For exact isotropy \(\mathcal U=cI\), the candidate returns r=n; report this endpoint conflict. Do not truncate r to n−3 and call the result derived. If a gap-threshold version is explored, state the threshold as a symbolic parameter and test invariance/stability without introducing physical numerical scales.

## 3.4 Path C — information saturation (Block E)

### Separate pre-event and post-event capacities

Use the AD-121 notation and distinguish:

\[
\mathcal B^{\rm pre}_{D}(K)=\frac{A_{D-2}(\partial K)}{4G_D},
\qquad
\mathcal B^{\rm post}_{D,r}(K')=\frac{A_{D-r-2}(\partial K')}{4G_{D-r}}.
\]

The first is the source-state/trigger capacity; the second is a destination-dimensional candidate under an entropy-area law on the reduced spacetime. Do not conflate them. At r=1, preserve the exact starting-capacity formula \(A_{D-2}/(4G_D)\) and separately compute \(A_{D-3}'/(4G_{D-1})\). Any general \(\mathcal B_{D,r}\) beyond these definitions must be derived from §1.1; otherwise `CAPACITY_INSERTED`.

### KK premise and post-fold ratio

Under AD-122, a genuine compactification on a compact fibre F_r of volume \(\operatorname{Vol}_r(F_r)\) may satisfy

\[
G_{D-r}=G_D/\operatorname{Vol}_r(F_r).
\]

This is `EXTERNAL_STANDARD`, not a CCDR derivation. State compactification topology, fibre measure, normalization and induced geometry. For a circle the standard length is its circumference; a box extent, ball diameter or mean width is not automatically equivalent.

For a single fold direction a with length \(\ell_a\) under the declared identification,

\[
\chi^{\rm post}_{D-1}=\chi_D\rho_a(1-f_a),\qquad
\rho_a=\frac{A_{D-2}(\partial K)}{\ell_a A_{D-3}(\partial K')}.
\]

When f=0, this is \(\chi^{\rm post}=\chi_D\rho_a\). Use the source's actual intermediate body K′. Do not use the pre-relaxation body ratio after isotropic relaxation unless the geometry is unchanged.

For an n-dimensional rectangular box with the stated shadow/length convention, derive or refute exactly

\[
\rho_a=1+\frac{\ell_a^{-1}}{\sum_{i\ne a}\ell_i^{-1}}>1,
\]

and prove whether it is maximal for the least-extent fold. For a round n-ball under the shadow convention \(\ell=2R\), derive

\[
\rho_n=\frac{n\omega_n}{2(n-1)\omega_{n-1}},
\]

with exact values n=2..6: \(\pi/2,1,\pi/4,2/3,3\pi/16\). State n is spatial dimension and D=n+1. General convex-body bounds via Cauchy projection/mixed volumes must carry all hypotheses; no unjustified sign claim.

### Entropy partition and sequential composition

Total information is conserved. f_j is the fraction reallocated from active information to the residue sector at stage j:

\[
S_{\rm total}^{(j)}=S_{\rm active}^{(j)}+S_{\rm residue}^{(j)},\qquad
S_{\rm active}^{(j)}=(1-f_j)S_{\rm active}^{(j-1)}.
\]

For sequential rank-one stages, with actual intermediate bodies K_j and compactification volumes/lengths stated at each stage,

\[
\chi^{(j)}=\chi^{(0)}\prod_{i=1}^{j}\rho_i(1-f_i).
\]

For non-axis-aligned stages, prove the induced quotient metric and fibre-volume composition. Do not multiply ratios from different undeclared bodies or assume orthogonal axes.

Define

\[
m_{\rm cascade}=\min\{j\ge1:\chi^{(j)}<1\}.
\]

If the set is empty before the endpoint, report `NO_SUBTHRESHOLD_STOP_BEFORE_ENDPOINT`. This is a sequential-cascade stopping rule only. It does **not** give \(r_{\rm direct}\). A direct rank-r event requires a one-trigger rank-r capacity/selection law of its own.

Classify the event records: one trigger/one E/one record is DIRECT; separately triggered rank-one stages are SEQUENTIAL; unresolved symbolic crossing order remains UNRESOLVED_SEQUENTIAL. A cascade with \(m_{\rm cascade}>1\) is not a direct rank-m event.

### Relaxation and channel comparison

At fixed volume in a fixed Euclidean dimension, the round ball minimizes boundary area by the isoperimetric theorem. This may lower post-fold area and raise \(\chi\), conditional on fixed volume and the stated geometric setting. It does not follow from the source sentence that every relaxation is to a ball or preserves volume. Compare \(\rho\) on the actual K_j.

Compute channel spectra on at least two independent constructions: P1 CDT transfer matrix if present; exact tensor-network toy with directional bonds; GFT/TGFT only if an independent implementation exists. Critical-channel multiplicity is not event rank absent a proved channel-to-direction map.

## 3.5 Path D — exact finite models (Block F)

Use boxes d=3,4,5,6 (spatial dimension), SIMP3-89 and higher simplices, rational ellipsoids/quadrics, LCG/W90. Freeze all generators/hashes before the run.

Enumerate all direct candidates r=1..d−1 within the model's admissible subspace class and every sequential rank-one history/order with the same total defect. Check trigger/selector at every intermediate stage. Classify comparisons at three levels: geometry-only, geometry+measure and full outcome equivalence; then separately report history equivalence.

For each pair compare local/body state as appropriate, \(\mu\), covariance/higher moments, induced orientation, actual stabilizer, \(\chi/\rho\), residue partition, endpoint status and all six quantities. A direct event is outcome-irreducible only if no admissible sequential history is outcome-equivalent. A different event count alone is history-distinct, not a physical irreducibility witness.

Give direct-rank distributions separately for each candidate rank rule (Path A where defined, Path B cluster candidate, any genuinely direct Path C rule) and sequential cascade-length distributions separately. Report LCG/W90 generic versus TS89 lattice. State model-only vs endpoint-admissible ranks. Random sampling never proves a theorem. All symbolic conjectures either receive proof or remain finite-only.

## 3.6 SM chain under AD-113–119 (Block G)

- AD-115: second-neighbourhood stars from native building data at all 81 vertices; decide frame/matching at the 79 non-frame vertices; no supplied replacement.
- AD-114: twisted group isomorphic to W(D5), comparator PARTIAL; explicitly list absent representation/geometric identifications.
- AD-116: class C comparator-only; STRICT TRANSPORT/FIELD scoped NO_GO.
- AD-117: native double-cover search only; otherwise orientation obstructed.
- AD-118: retire 81/73 from narrative/status computation.
- AD-119: BWB/Kodaira MODULO; FAMILY UNDERDETERMINED absent native multiplicity theorem.
- Recompute L1–L4, L2 proof objects and the CASCADE terminal with AD-120 rank hypotheses as distinct premises.

AD-125: test whether a real rank-two \(E_{\rm coll}\subset T_x\mathcal V_D\) induces the complex rank-two \(Q\subset L_x\cong\mathbb C^5\). Complexifying E only produces a complex 2-plane in \(T_x\mathcal V_D\otimes\mathbb C\); it does not automatically land in L_x. Require a native map \(\Phi_x:T_x\mathcal V_D\otimes\mathbb C\to L_x\) with correct domain/codomain, rank, field structure, equivariance and compatibility with the fold address/Witt polarization. If absent, state exact field/dimension/representation obstruction. No dimension-only identification.

## 3.7 Synthesis

Produce one event-rank terminal:

- `RANK_ONE_FORCED[scope; premises]`, or
- `RANK_STATE_DEPENDENT[rule; premises]`, or
- `RANK_BOUNDED[r_max(D); premises]`, or
- `RANK_UNDERDETERMINED[missing object]`.

The statement must distinguish direct-event rank from sequential cascade length and include the endpoint cap separately. Include cross-path agreement matrix A/B/C/D (rank, plane, event class, scope and provenance), AD-120..130 premise list, conditional KK and entropy assumptions, candidate-vs-native dynamics, and every remaining blocker.

STRICT governs; SPLIT_ALL is separate under AD-85; gate v27 and diagram are computed only from S92 T-verdicts.

---

# 4. TASK PLAN — EXACTLY 170 TASKS

**Allocation is unchanged: 15 + 20 + 25 + 25 + 25 + 25 + 20 + 15 = 170.** All IDs T6701–T6870 remain unique. New ADs and corrections are incorporated inside existing task slots; do not add task IDs or silently omit tasks.

## Block A — preflight, decisions, convention and preregistration (T6701–T6715; 15 tasks)

**T6701 — Branch and input snapshot.** Record branch, actual HEAD, parents, tree, public HEAD, runtime, operation/graph counts, pointer and status using full 40-character SHAs. Do not treat 26763d8c as current without refetching.

**T6702 — S91 bundle verification.** Verify and list heads; resolve all S91 refs/commits and tags; identify S91-FINAL tree and ensure required artifacts are present.

**T6703 — S92-MERGE (J1).** Two-parent merge of actual public head and S91-FINAL that retains the correct S91-FINAL tree and restores tools/session90, evidence/session90, G2 fix, `.gitattributes`, `.gitignore`, file modes; removes `pax_global_header`. Record the actual tree diff machine-readably. Expected pre-upload public comparison may FAIL; do not use a MERGE-based delta.

**T6704 — Baseline reproduction.** On S92-MERGE reproduce S91 focused Maven, coverage manifest, independent checks and verifier/mutants. Log pre-existing all1880 issue and CI status accurately.

**T6705 — Errata J1–J2.** Write `ERRATA_S91_IN_S92.md`: public-squash root cause; archive VERIFY vs FINAL; circular tree check. Keep S91 immutable.

**T6706 — Errata J3–J7.** Correct T6560 tie interpretation; distinguish lower/upper/triple extent strata and actual occupancy spectrum; record conditional J4; J5 actual intermediate geometry; J6 reindex; J7 constant family/STAR-FRAME/D_FOLD facts.

**T6707 — AD file.** Write `AUTHOR_DECISIONS_S92.json` with AD-113..129 binding answers; AD-130 pending with default YES; AD-85 separate pending; inherited ADs; AD-54 narrowed; AD-59 superseded. Record all consequences exactly.

**T6708 — ★ AD-120 and rulebook update.** Implement `OPEN_HYPOTHESIS_RANK_ONE`; locality/asynchrony/saturation retained; rules 71–85. Scan code and operations for hidden `r=1` assumptions; permit only explicitly rank-one instance logic.

**T6709 — ★ Freeze data sets.** Freeze LCG/W90 hashes, TS89 d=3,4 plus d=5,6 boxes (extents 1..7), SIMP3-89 and higher simplices, rational ellipsoids/quadrics. Label every d as spatial dimension; record D=d+1 and endpoint-admissible subset.

**T6710 — ★ Freeze PR-RANK92.** Freeze event types, local support/gluing semantics, DIRECT/SEQUENTIAL/UNRESOLVED_SEQUENTIAL, \(\sim_{outcome}\), \(\sim_{history}\), coarser relations, irreducibility algorithm, orientation forgetting map, six-quantity bookkeeping. No target rank supplied.

**T6711 — ★ Freeze PR-PATHS92.** Freeze native functional audit, candidate dynamics, occupancy tensor type/PSD gates, higher-rank capacity definitions, AD-122/124 premise sets, local-vs-global model scope, model enumerations and endpoint labels.

**T6712 — ★ Convention/capacity gate (AD-121).** Quote §§1.1, 3.1, 3.7 by blob/line. Declare D=k spacetime, n=k−1 spatial; boundary index D−2=k−2. List every affected formula; report alternate spatial-index source reading dimensionally consistently; flag literal mismatches.

**T6713 — ★ Freeze PR-SM92 and PR-GATE-27.** PR-SM92: second-neighbourhood stars, native cover search, E_coll→Q typed-map candidates and L1–L4 pool. PR-GATE-27: rank layer, outcome/history equivalence, event-class terminals, STRICT/SPLIT_ALL truth tables and diagram mapping.

**T6714 — Task ledger and DAG.** Exactly 170 tasks, stars, dependencies and machine-readable acyclic graph. Declare blocked-dependency behavior.

**T6715 — ★ S92-PREREG.** Commit and git-verify all prereg files before FLOW; no change under `groupimp/src/main/`; prove PREREG is an ancestor of FLOW. Disclose exploratory runs before preregistration.

## Block B — local event foundations and equivalence (T6716–T6735; 20 tasks)

**T6716 — ★ Typed objects.** Implement SpatialTangentSpace (or the source-native local spatial distribution), PhysicalCollapseSubspace as a real r-plane inside it, EventRecord, RankProvenance, EventClass, LocalEventMap, OutcomeEquivalence and HistoryEquivalence. If the spatial distribution is not source-derived, tag the required premise/blocker. Keep Q and E_coll distinct.

**T6717 — ★ Local general event.** Implement rank-r local patch update on the n-dimensional spatial CascadeState `(K, μ, M, h)`, with E inside SpatialTangentSpace, explicit support, chart/tangent map, outside-support behavior, residue and record. Global projection remains a tagged Euclidean test implementation only. Declare state read sets.

**T6718 — ★ Rank-r measure update.** Extend S91 barycentric theorem to the local map. AFFINE_MAP, WEAK_STAR_CONTINUOUS, DIRAC_COMPATIBLE, compactness/metrizability, fixed-mass positive Radon measure and map assumptions stay independently visible. State when gluing preserves the hypotheses; otherwise conditional/blocked.

**T6719 — ★ Correct composition theorem.** Prove general quotient-space composition with lifted second subspace. Prove orthogonal-projection composition only when second plane lies in first intermediate orthogonal complement with induced metric. Give exact R² counterexample for untransported non-orthogonal planes. Separate pushforward functoriality from projection equality.

**T6720 — ★ Event classes.** Define DIRECT, SEQUENTIAL and UNRESOLVED_SEQUENTIAL as disjoint event-record types. The unresolved class retains multiple records; it is not direct.

**T6721 — ★ Two equivalence relations.** Implement \(\sim_{outcome}\) and \(\sim_{history}\), plus geometry-only and geometry+measure coarser levels. Outcome excludes event count and intermediate history; history includes all six quantities and ordered records.

**T6722 — ★ Irreducibility.** Implement Rule 73 using \(\sim_{outcome}\): direct event irreducible iff no admissible sequential history with same total defect is outcome-equivalent. Test every intermediate trigger/selector and local compatibility.

**T6723 — ★ Outcome reduction lemma.** Prove or refute the list of remaining outcome invariants after functorial composition: intermediate admissibility, total orientation, residual stabilizer, residue partition and additional physical invariants. Event count/order are history-only. Add any omitted invariant with counterexample.

**T6724 — ★ Orientation map.** Direct orientation is orientation of Λ^rE. Map ordered sequential signs/permutation to wedge orientation; include determinant sign for non-orthogonal transported frames; compute fibres for small r.

**T6725 — ★ Chirality consequence.** State exactly what rank-r terminal orientation retains/forgets relative to §3.7.3 ε5·arrow, OP20 and S89–S91 signs. No physical chirality claim without native orientation construction.

**T6726 — ★ Stabilizers.** Compute actual direct/sequential stabilizers for boxes, balls and generic models. Treat O(r)×O(n−r) and O(1)^r×O(n−r) only as candidate stabilizers under stated hypotheses; account for orientation and ordered frames.

**T6727 — Six quantities with rank.** Implement event and history bookkeeping: n_geom per event, total geometric defect, n_enc, n_large, n_retrig, N_events, n_peaks. Prove N_events≤Σn_geom for nonzero event ranks; equality iff all event records rank one.

**T6728 — §9 structural consequence.** Re-read source §9 and derive any valid relation among n_peaks, N_events and total geometric defect. Do not assert a universal n_peaks inequality absent a residue/peak map; provide source theorem or countermodel.

**T6729 — Endpoint bound.** Encode r≤D−4=n−3 separately from event rank law. Produce model-only versus endpoint-admissible flags and d=3..6 table.

**T6730 — ★ Trigger typing.** Define candidate trigger object for direct rank-r events versus post-fold sequential \(\chi^{(j)}\). Do not silently equate a rank-r trigger with j one-dimensional triggers.

**T6731 — Locality/gluing.** Test overlapping local event supports, chart changes, compatibility/cocycle conditions, no-double-update rule and asynchrony. Distinguish conditional local theorem from global physical construction.

**T6732 — Cascade semantics.** Store \(m_{cascade}\), r_direct, N_events and n_retrig separately. Show how one cascade can be several events even if symbolically unresolved.

**T6733 — Lean/exact certificates.** Certify quotient functoriality, orthogonal projection special case/counterexample, orientation forgetting for small r and event-count/total-rank inequality.

**T6734 — Provenance rows.** Every Block B theorem, finite result, assumption and blocker typed/provenanced.

**T6735 — Document.** `EVENT_RANK_FOUNDATIONS_S92.md`.

## Block C — Path A: critical modes (T6736–T6760; 25 tasks)

**T6736 — ★ Native functional audit.** Quote χ_D, I_k, F[∂V], U_a and M_ab by source blob/line. Identify domains, variations and whether fold-deformation Hessians are actually defined.

**T6737 — ★ Deformation families.** Define admissible one-parameter thinning of n-dimensional spatial boxes, ellipsoids, simplices and generic bodies along specified E⊂SpatialTangentSpace; maintain local event semantics and AD-104 state types.

**T6738 — ★ Stability operator.** Construct H=δ²I only where a genuine native functional/deformation space exists. Otherwise exact `NO_STABILITY_OPERATOR[missing object]`.

**T6739 — ★ Critical spectrum.** Compute eigenvalues at saturation where defined; classify simple, m-fold critical and closely spaced symbolic crossings. Do not infer event rank from multiplicity.

**T6740 — ★ Genericity.** State von Neumann–Wigner codimension only as external comparator. Prove native transversality/non-degeneracy for the actual CCDR operator family, or underdetermined. Treat diagonal and symmetry-constrained families separately.

**T6741 — ★ Conditional isotropy (J4).** Quote residual relaxation and prove the conditional theorem leading to U=cI only under metric isotropy, equivariance, symmetric tensor type and absence of all anisotropic sources. Report whether source premises establish these hypotheses.

**T6742 — ★ Anisotropy regeneration.** Audit matter, Weyl W_D, tidal α_T, residue α_R and extrinsic α_K terms for tensor type and symmetry breaking. State exact missing coefficients/fields; do not invent amplitudes.

**T6743 — ★ O(n) isotropy lattice.** Compute isotropy subgroups/fixed-point dimensions for Sym²₀ deformations. Mark equivariant branching results external unless native hypotheses satisfy them.

**T6744 — ★ Cubic branch coefficient.** Derive tr(A³) normal-form coefficient and branch selection from native functional; mere invariant existence does not prove transcritical bifurcation. For n=2 note tr(A³) vanishes identically. Otherwise underdetermined if coefficient absent.

**T6745 — ★ Quartic degeneracy.** When cubic vanishes, derive admissible quartic invariants and full stability where data permit; otherwise mark candidate-only.

**T6746 — ★ Branch-to-rank map.** Test oblate/prolate O(p)×O(n−p) branches against actual geometric thinning directions. Prove mode/eigenspace→E_coll map; never infer r from subgroup dimension alone.

**T6747 — ★ Full mode-competition Hessian.** Derive β,γ from native data or underdetermine. Calculate active radial, active splitting and inactive transverse Hessian eigenvalues. For 0<m<n show the γ<2β and γ>2β requirements conflict for strict full-space stability in the stated quartic truncation; equality is marginal. For m=n test γ<2β plus radial positivity and quartic boundedness.

**T6748 — ★ Candidate dynamics (AD-123).** Derive amplitude equations under a clearly labelled gradient-flow candidate. Report separate from native Path A. Test full n-mode Hessian, not active subspace only.

**T6749 — ★ Closely spaced crossings.** Define symbolic criterion using τ_local only. Multiple crossing records remain UNRESOLVED_SEQUENTIAL unless a separate one-trigger law creates one direct record.

**T6750 — ★ Mode-to-direction map.** Prove/counterexample an equivariant map from activated modes to independent directions in SpatialTangentSpace and determine its kernel/rank. Otherwise CANDIDATE/ABSENT.

**T6751 — Gravitational-collapse comparator.** Zel'dovich/Doroshkevich/T-web analogy, assumptions and object map; EXTERNAL_COMPARATOR only.

**T6752 — Generic versus lattice.** Compute multiplicity strata for LCG/W90 versus TS89; report tie inflation and operator type. Do not present matrix-genericity as native.

**T6753 — OP19/OP20 relation.** Structural consequences only, with source map and limitations.

**T6754 — S91 witness.** Re-read `(1,1,1,2)` as an extent/history witness. Test its actual occupancy tensor spectrum; do not call it a triple-degenerate native critical mode without that computation.

**T6755 — Six quantities.** Per Path A outcome/candidate branch, direct vs sequential distinguished.

**T6756 — Lean certificates.** Finite codimension and isotropy fixed-point checks; full Hessian inequalities for mode model.

**T6757 — Independent checks.** Python recomputation of spectra, coefficients and full Hessian stability with independent code.

**T6758 — Provenance.** Native, candidate dynamics and external comparator evidence typed per result.

**T6759 — ★ Path A terminal.** `RANK_ONE_FORCED[generic]`, `BRANCH_SELECTED[...]`, `RANK_UNDERDETERMINED[...]` or `NO_STABILITY_OPERATOR[...]`; native and candidate-dynamics verdicts separate.

**T6760 — Document.** `PATH_A_CRITICAL_MODES_S92.md`.

## Block D — Path B: Grassmannian selector (T6761–T6785; 25 tasks)

**T6761 — ★ Occupancy tensor gate.** Recover exact source contraction; prove tensor type, symmetry, finiteness and PSD separately (AD-129, Rule 85). Do not assume PSD.

**T6762 — ★ Subspace occupancy.** Implement \(U_r(E)=\operatorname{tr}(P_E\mathcal U)\) over Gr(r,n) for proved real self-adjoint U; exact rational/algebraic certificates.

**T6763 — ★ Ky Fan theorem.** Prove minimum equals sum of r smallest eigenvalues for real symmetric U; state any Hermitian generalization separately.

**T6764 — ★ Gap uniqueness.** Prove unique minimizer iff λ_r<λ_{r+1}; describe non-unique minimizing Grassmannian when gap fails.

**T6765 — ★ Nesting.** Prove nested spectral flags and direct/sequential optimality only with fixed operator, induced metric and correct compression. State degeneracy scope.

**T6766 — ★ Rank non-selection.** Prove increments m_{r+1}−m_r=λ_{r+1}; monotonicity only when eigenvalues are nonnegative/PSD. Ky Fan selects E given r, not r itself.

**T6767 — ★ Correlation witnesses.** Exact LCG/W90 off-diagonal examples where optimal pair is not two least-occupied coordinate axes; certify data and comparisons.

**T6768 — ★ Isoperimetric candidate.** For subspace folds calculate A/V objectives; test nesting and rank selection across boxes, ellipsoids, simplices; native vs candidate.

**T6769 — ★ Log-det/volume candidate.** Construct dimensionally valid joint-occupancy candidate; test nesting, units and rank selection; no native label without derivation.

**T6770 — ★ Fourth-moment candidate.** Include correlations and exact tensor moments; evaluate selector rank and frame dependence; candidate unless sourced.

**T6771 — ★ Cross-rank currency.** Prove units/dimensions of each candidate; test whether a native dimensionless χ is semantically comparable across residual dimensions. Otherwise rank supplied.

**T6772 — ★ χ compatibility.** Compare any valid χ-based cross-rank selector with Ky Fan plane for each r and intermediate state. Distinguish direct from cascade χ.

**T6773 — ★ Generalized OP19.** Derive conditions for argmin_E U_r(E)=argmin_E I_{D-r}(fold E); otherwise exact countermodels.

**T6774 — ★ Slab limit.** Compare L^{n−r}×ε^r direct and sequential area/volume changes under stated shadow/length conventions; physical outcome not inferred from geometry alone.

**T6775 — Spectral-cluster candidate.** Define r=mult(λ_min), E=minimal eigenspace; label candidate. Record full-isotropy case U=cI→r=n and endpoint incompatibility; no clipping.

**T6776 — ★ Cluster-rule theorem.** Prove frame-free uniqueness of the spectral subspace for self-adjoint U, generic simple-spectrum result only for specified data family, and failure under exact isotropy; it is not a native event law without trigger map.

**T6777 — ★ J3 as extent sets.** Reproduce S91 unique/order-only/different-plane sets on TS89 d=3,4 including triple-tie intersection. Verify historical counts 35/21/28 and 70/56/84. Keep separate from actual U spectrum.

**T6778 — ★ Actual occupancy spectrum.** Compute U eigenvalues/multiplicities on LCG/W90, TS89 and other frozen data; quantify extent-to-U correlation and failures.

**T6779 — ★ Λ^r orientation.** Orientation of selected plane, comparison to S89–S91 signs and information lost by spectral cluster rule.

**T6780 — S-FRAME vs S-EIG-1.** Compare frame dependence for rank-r planes; distinguish M-spectrum from full U-spectrum.

**T6781 — Lean certificates.** Ky Fan and gap lemmas for small dimensions; PSD monotonicity lemma only under PSD.

**T6782 — Independent checks.** Independent Python Ky Fan, extent-gap, actual occupancy and correlation witnesses.

**T6783 — Provenance rows.** Source-native, finite, candidate and external result classification.

**T6784 — ★ Path B terminal.** `SELECTOR_RANK_NATIVE[...]` only if native tensor+rank selector proved; otherwise `RANK_SUPPLIED` or `RANK_UNDERDETERMINED`. State E-rule and rank rule separately.

**T6785 — Document.** `PATH_B_GRASSMANNIAN_SELECTOR_S92.md`.

## Block E — Path C: information saturation (T6786–T6810; 25 tasks)

**T6786 — ★ Capacity derivation.** Derive or refute direct-rank capacity from §1.1. Distinguish source/pre-event capacity from destination/post-event capacity; no inserted codimension-r area.

**T6787 — ★ Units and entropy.** Verify \([G_D]=L^{D-2}\), \(A_{D-2}\) units and dimensionless entropy ratio. For post event D−r use A_{D−r−2}; state entropy interpretation and geometry assumptions.

**T6788 — ★ Rank-one consistency.** Prove exact \(\mathcal B_D^{pre}=A_{D-2}/(4G_D)\) in D=k convention and separately \(\mathcal B_{D,1}^{post}=A_{D-3}'/(4G_{D-1})\). Show source literal indices and alternative convention; flag mismatch rather than hide it.

**T6789 — ★ Capacity label.** `CAPACITY_DERIVED` only with source derivation, units, entropy meaning and consistency; otherwise `CAPACITY_INSERTED[reason]`.

**T6790 — ★ Entropy partition.** Quote S conservation; define f_j as active→residue transfer, total entropy conserved, no destruction. Keep all f_j symbolic.

**T6791 — ★ Post-fold identity.** Under AD-122, derive \(\chi_{D-1}^{post}=\chi_D\rho_a(1-f_a)\) and \(\rho_a=A_{D-2}(∂K)/(\ell_a A_{D-3}(∂K'))\). f=0 gives S91 identity. State compactification circumference convention.

**T6792 — ★ Box theorem.** Prove/refute \(\rho_a=1+\ell_a^{-1}/\sum_{i\ne a}\ell_i^{-1}>1\) and maximality for least-extent fold in the exact shadow model.

**T6793 — ★ Ball.** Derive \(\rho_n=n\omega_n/[2(n-1)\omega_{n-1}]\), exact n=2..6 values and signs; n is spatial dimension.

**T6794 — ★ Convex bodies.** Cauchy projection/mixed-volume bounds with every hypothesis; prove sufficient conditions for ρ>1 or ρ<1, otherwise report no universal sign.

**T6795 — ★ Length convention.** Compare circumference, extent, diameter, width and mean width. No substitution into KK relation without compactification-fibre identification.

**T6796 — ★ Relaxation.** Test isoperimetric ball-minimization at fixed volume and consequent χ increase. Distinguish theorem under fixed-volume Euclidean hypotheses from source's less specific relaxation sentence.

**T6797 — ★ Rank-r vs sequential composition.** Under KK, derive the conditional direct-r ratio \(\rho^{\rm dir}_{D,r}=A_{D-2}(\partial K)/[\operatorname{Vol}_r(F_r)A_{D-r-2}(\partial K\prime)]\) from pre/post capacities; separately derive the product of actual intermediate sequential ratios \(\prod_j\rho_j(1-f_j)\). Handle non-orthogonal quotients/induced metrics. This ratio does not select r or prove one trigger. Do not identify the direct-r transition with the sequential product.

**T6798 — ★ Cascade stopping criterion.** Define \(m_{cascade}=\min\{j\ge1:\chi^{(j)}<1\}\). Report no-subthreshold-before-endpoint case. Never label this r_direct.

**T6799 — ★ Direct r_max vs cascade maximum.** Determine \(r_{max}^{direct}(D)\) only from a one-trigger direct law. Separately bound \(m_{cascade}\) by available sequential stages and endpoint. For each body/premise set report what follows from KK, f and geometry; if no direct law exists, `RANK_UNDERDETERMINED` rather than relabeling cascade length.

**T6800 — ★ Event classification.** One trigger/one E/one record = DIRECT; multiple rank-one triggers = SEQUENTIAL; unresolved symbolic crossings = UNRESOLVED_SEQUENTIAL. Show why post-fold re-trigger is not a direct high-r event.

**T6801 — ★ Least occupancy versus avalanche.** Prove box relation between least occupancy and maximal ρ; refute/generalize for non-box bodies; compare with actual Path B U selector and intermediate K_j.

**T6802 — ★ CDT channels.** On available P1 CDT transfer matrix, compute exact spectra across candidate cuts and critical-channel count; otherwise exact blocker.

**T6803 — ★ Tensor-network toy.** Exact directional-bond tensor network; reduced-density/Schmidt spectra and channel count across cuts.

**T6804 — GFT/TGFT.** Run only if an independent repo construction is available; else BLOCKED_WITH_EXACT_REASON.

**T6805 — ★ Channel-to-direction map.** Prove, refute or leave candidate; no equality between channel count and event rank without a native map.

**T6806 — ★ Path A agreement.** Compare channel multiplicity with Path A critical modes on shared models; report why disagreement may occur.

**T6807 — Lean certificates.** Box ratio, ball values and conditional composition identities.

**T6808 — Provenance.** Every result tagged AD-121/122/124, source-native, KK external-standard, candidate or finite.

**T6809 — ★ Path C terminal.** Capacity status; sequential avalanche/stopping status; direct event-rank law only if independently established; else RANK_UNDERDETERMINED.

**T6810 — Document.** `PATH_C_INFORMATION_SATURATION_S92.md`.

## Block F — Path D: exact finite models (T6811–T6835; 25 tasks)

**T6811 — ★ Model classes.** Generators/hashes for boxes d=3..6, simplices, rational ellipsoids, LCG/W90; spatial vs spacetime dimensions and endpoint flags.

**T6812 — ★ Direct enumerator.** All one-trigger direct candidates r=1..d−1 over the admissible subspace class; local event semantics for generic model and explicit whole-body Euclidean projection for test bodies.

**T6813 — ★ Sequential enumerator.** Every rank-one order/history with same total defect under S-FRAME, S-EIG-1 and cluster candidate, retaining one record per trigger.

**T6814 — ★ Intermediate admissibility.** Evaluate trigger, selector, locality and update at each intermediate state; rejected intermediate state invalidates that history.

**T6815 — ★ Invariant table.** Compare body, μ, covariance/higher moments, orientation, actual stabilizer, χ/ρ, residue, total defect, endpoint, six quantities under outcome equivalence and full history equivalence separately.

**T6816 — ★ d=3,4 classification.** Classify direct/sequential pairs as outcome-equivalent, outcome-irreducible with minimal witness, or physically incomparable; report history-distinct separately. Include endpoint status.

**T6817 — ★ Gap strata.** Reproduce S91 extent-gap strata as sets and assess where a direct event removes path dependence under admissibility/outcome relation; do not assert occupancy-spectrum equivalence.

**T6818 — ★ d=5,6 boxes.** Symbolic classification over ordered extent equality strata, not only integer grid; retain triple/higher ties.

**T6819 — ★ Simplices.** SIMP3-89 and higher direct/sequential comparison with M/U selector distinction and intermediate admissibility.

**T6820 — ★ Ellipsoids.** Exact rational quadrics/projections and local-vs-global model scope.

**T6821 — ★ Generic data.** LCG/W90 classification, robustness under frozen W90 perturbation protocol; random sampling finite-only.

**T6822 — ★ Irreducible witnesses.** Minimal certificates that every admissible sequential history fails outcome equivalence; do not use N_events difference as the witness.

**T6823 — ★ Rank/cascade distributions.** Direct rank distributions per genuine candidate rule; sequential m_cascade distributions separately. Split generic and lattice; model-only and endpoint-admissible.

**T6824 — ★ Maxima.** r_max^direct(D) per derived/candidate rule and mathematical model; m_cascade,max separately. Endpoint cap is separate; no extrapolation beyond proof.

**T6825 — ★ Orientation comparison.** Fibres of forgetting map on actual histories; distinguish outcome orientation from ordered history signs.

**T6826 — ★ Stabilizer comparison.** Exact direct/sequential residual groups and representations per model; candidate product groups only as checks.

**T6827 — ★ Residue/six quantities.** Per-event and per-history N_events, n_geom, n_retrig, n_enc, n_large, n_peaks, residue split and total defect.

**T6828 — Conjectures.** State finite patterns as scoped conjectures.

**T6829 — ★ Symbolic proofs.** Prove gap-stratum/box-ratio/cluster statements where possible; label finite-only otherwise.

**T6830 — Finite-only flags.** Verify no finite enumeration or random sample is represented as a general theorem.

**T6831 — Tensor-network cross-check.** Compare Path D finite classifications with Path C channel spectra; no rank inference without direction map.

**T6832 — Lean certificates.** Small-d quotient, projection, gap and classification certificates where tractable.

**T6833 — Independent enumerator.** Separate Python implementation reproduces counts and witnesses without shared production code.

**T6834 — ★ Path D terminal.** Direct/sequential outcome classification, irreducibility witnesses, distributions and separate r_max/m_cascade maxima with scope.

**T6835 — Document.** `PATH_D_EXACT_MODELS_S92.md`.

## Block G — SM chain (T6836–T6855; 20 tasks)

**T6836 — ★ UPDATE.** Rank-r UPDATE theorem under AD-113; all three hypotheses visible; CONDITIONAL.

**T6837 — ★ Holonomy comparator.** Twisted 1920-element group isomorphic to W(D5), not the chosen realization; explicit isomorphism verified; comparator PARTIAL.

**T6838 — ★ Second-neighbourhood stars.** Construct all 81 stars from native building data; equivariance Rule 63.

**T6839 — ★ Frame/matching.** Determine whether second-neighbourhood stars fix Witt frame/axis matching at the 79 non-frame vertices; exact stabilizers.

**T6840 — ★ MATCHING verdict.** MATCHING_NATIVE only where proved; otherwise MATCHING_SUPPLIED remains a premise. No invented matching.

**T6841 — ★ E_coll→Q (AD-125).** Test native typed map from a real rank-2 plane in SpatialTangentSpace (not full spacetime tangent space) to complex rank-2 Q in Lx. Complexification alone is insufficient. State field/dimension/equivariance obstruction if no map.

**T6842 — ★ Class C comparator.** Extra-structure only; STRICT TRANSPORT/FIELD NO_GO scoped as mandated by AD-116.

**T6843 — Non-abelian residual.** U(3)×U(2) links native or extra structure; preserve S91 scope.

**T6844 — ★ Native double cover.** Search only covers built from native data; state search space and exact result.

**T6845 — ★ Orientation terminal.** Rank-aware orientation; remains OBSTRUCTED unless T6844 produces a native cover.

**T6846 — 81/73 retirement.** Retire from active narrative, diagram and statuses; retain historical files; verifier ensures no status depends on them.

**T6847 — ★ FAMILY.** BWB/Kodaira MODULO with assumptions; FAMILY UNDERDETERMINED absent native multiplicity theorem.

**T6848 — L1–L4 recompute.** Include rank hypotheses separately, outcome/history comparison and new ADs.

**T6849 — L2 proof objects.** One per minimal set with complete provenance.

**T6850 — Computed ablation.** Rule 41; ablate rank-one premise and show effect without silently changing other hypotheses.

**T6851 — Constant family.** Record S91 Λ(5) constant product and requirements for nonconstant family.

**T6852 — H_UNIQUE.** Test whether cluster candidate removes path dependence at `(1,1,1,2)` and S91 witnesses; distinguish extent and actual U eigenstrata.

**T6853 — ★ CASCADE terminal.** Side-by-side rank-one S91 premise, cluster candidate and Path C sequential stopping rule; do not merge m_cascade into direct r.

**T6854 — Provenance propagation.** Tag all new objects; evaluate Rule-47 cap.

**T6855 — Document.** `SM_CHAIN_S92.md`.

## Block H — synthesis, gate, verification and release (T6856–T6870; 15 tasks)

**T6856 — ★ Cross-path agreement.** Compute rank, plane, event class (direct/sequential/unresolved), outcome relation and scope on shared models. Report disagreement and missing maps.

**T6857 — ★ EVENT-RANK terminal.** One terminal among rank-one forced, state-dependent, bounded or underdetermined. State r_direct and m_cascade separately; list direct premises and endpoint constraint separately.

**T6858 — ★ Comparator v2.4.** Carry S91 rows, AD-114 PARTIAL holonomy, AD-116 scope, AD-119 family comparator and new event-rank row.

**T6859 — ★ STRICT terminal.** Compute from S92 verdicts under AD-94; not manually asserted.

**T6860 — ★ SPLIT_ALL.** Compute separately; AD-85 remains pending and its scope is explicit.

**T6861 — ★ SST-92 and gate v27.** Layers include rank; non-claims/provenance; all synthetic terminals reachable; negative controls rejected.

**T6862 — ★ Diagram from T-verdicts.** Include TransitionState→local event class/rank→selector→update; every edge/status a declared function of S92 verdicts; recomputed by verifier.

**T6863 — ★ Star discipline.** Verifier confirms 170 verdicts and zero non-terminal ★ tasks.

**T6864 — Writer/narrative map.** `write_session92.py` reads JSON only; every displayed number mapped to evidence JSON path.

**T6865 — Focused Maven/regression.** Run Session92CriticalDerivationTest, coverage manifest and S70–S92 suites in chunks. Document pre-existing all1880 failure if still present. State CI_NOT_RUN unless CI ran.

**T6866 — Independent checks/verifier.** Independent Path A–D recomputation; `verify_session92.py` ≥60 checks including Rules 55–85, prereg order, equivalence tautology regression, projection counterexample, endpoint labels, event/cascade separation, registrations ops89–92 and narrative evidence; mutation testing.

**T6867 — ★ Archive exact FINAL tree.** Git archive of delivered FINAL (or post-FINAL release commit tree); split if needed with union manifest checked path/mode/blob against `git ls-tree`.

**T6868 — ★ Public delta.** Compute against actual current public head: every add/modify, DELETE_LIST, mode script and MODES file; dry-run on checkout of public head; result must equal FINAL. Never base delta on a merge tree whose contents already equal an intermediate result.

**T6869 — ★ Public tree checks.** `check_public_tree.py <actual public head> <FINAL>` and `<dry-run result> <FINAL>`; first expected fail only where release has not been uploaded, second must pass. Never self-compare.

**T6870 — Delivery.** `session92.bundle` refs session80–86,88–92 and tags; `RELEASE_S92.json` full SHAs/trees/bundle SHA256; report/handoff; next pointer T6871. State exactly what was not delivered.

---

# 5. REQUIRED DEPENDENCY ORDER

1. Block A first. T6712 precedes all dimension-dependent formulas. T6715 preregistration precedes FLOW and touches no `groupimp/src/main/`.
2. Block B precedes A–D. T6716–T6723 define typed event, local map, equivalence, admissibility and irreducibility. T6730 feeds the Path C trigger audit.
3. Path A: T6736 precedes T6737–T6739; T6741 precedes T6742–T6747; T6748 candidate flow is reported separately from T6759 native terminal.
4. Path B: T6761–T6766 precede nonlinear candidates and cluster rule. T6771–T6772 depend on Path C capacity/χ results. T6777 extent sets precede T6817; T6778 actual U spectrum is separate.
5. Path C: T6786–T6790 precede T6791; actual intermediate states feed T6792–T6797; T6798 is cascade only; T6799 separates direct r_max from cascade maximum. Channel tasks T6802–T6805 are independent.
6. Path D: T6811–T6815 precede classification. It consumes Path A/B/C candidate rules but keeps their provenance. T6822 uses outcome equivalence from T6721–T6722.
7. Block G: T6838–T6840 precede T6841; T6844 precedes T6845.
8. Block H: T6856–T6857 follow T6759/T6784/T6809/T6834. T6867–T6869 must pass before T6870.

If a prerequisite fails, dependent ★ tasks end `BLOCKED_WITH_EXACT_REASON` or `UNDERDETERMINED`, not left open.

---

# 6. IMPLEMENTATION REQUIREMENTS

## 6.1 Architecture and registration

Strict architecture remains: **Algebra → concrete builder / registered operations → MathTool → typed flow**. Extend existing `CCDRFinitePathAlgebra`, `CCDRFinitePathSession*Operations`, `DAOModuleFlow`, typed graph, extension register and scenario matrix/catalog. No parallel engine, wrappers, hand-coded result tables or docs-only substitution.

Every operation in Blocks B–G must be registered, MathTool-visible, typed, certificate-emitting, tested positive/negative and reachable from typed graph. Use Maven. Rank operations take CascadeState + frozen candidate ID + declared premise set; they must not take the target r, target plane, target r_max, orientation or family count.

The global projection operation is only a Euclidean model operation. General local event operations require support/chart/gluing semantics. Read sets follow Rule 62.

## 6.2 Certificate requirements

| Area | Required certificate |
|---|---|
| Foundations | quotient proof; orthogonal projection condition/counterexample; pushforward functoriality; local gluing checks; two equivalence relations; admissible-history irreducibility; orientation map; actual stabilizers |
| Path A | source quotes; functional domains/variations; stability operator or exact absence; native family genericity or comparator-only label; conditional isotropy; nonlinear branches; complete Hessian; mode→direction proof |
| Path B | tensor type/symmetry/PSD certificates; Ky Fan/gap/nesting; exact extent-gap sets; actual occupancy spectra; off-diagonal witnesses; cross-rank currency |
| Path C | pre/post capacity derivation or inserted label; dimensions; KK fibre assumptions; box/ball/convex ρ; active/residue recurrence; direct vs cascade separation; channel spectra |
| Path D | generators/hashes; all direct/sequential admissibility records; outcome/history invariant tables; irreducibility witnesses not based on event counts; endpoint labels; symbolic proofs vs finite-only |
| SM chain | native second-neighbourhood stars; matching verdicts; E_coll→Q typed map/obstruction; native double-cover search; L1–L4/L2; provenance |
| Release | prereg chain; archive of FINAL; public delta and dry-run; delete/mode manifests; full SHAs |

## 6.3 Source and numerical discipline

CCDR v7.10 and Synthesis v3.9 quoted by blob/line, no source edits. All external comparators labelled `EXTERNAL_COMPARATOR` / MODULO with assumptions. No physical rates, times, couplings, masses or cosmological numbers enter/leave. Symbolic τ_local is ordering-only. No claim of CI unless run.

---

# 7. OUTPUT FILES AND REQUIRED REPORTS

Deliver:

- `SESSION92_REPORT_T6701_PLUS.md`
- `SESSION92_HANDOFF.md`
- `RELEASE_S92.json`
- `docs/prompts/SESSION92_PROMPT_T6701-T6870.md`
- `docs/audit/AUTHOR_DECISIONS_S92.json`
- `docs/audit/ERRATA_S91_IN_S92.md`
- `docs/audit/EVENT_RANK_FOUNDATIONS_S92.md`
- `docs/audit/PATH_A_CRITICAL_MODES_S92.md`
- `docs/audit/PATH_B_GRASSMANNIAN_SELECTOR_S92.md`
- `docs/audit/PATH_C_INFORMATION_SATURATION_S92.md`
- `docs/audit/PATH_D_EXACT_MODELS_S92.md`
- `docs/audit/SM_CHAIN_S92.md`
- `docs/audit/SST92_LAYERED_STRUCTURAL_THEOREM.md`
- `docs/audit/PROVENANCE_S92.md`
- `docs/audit/evidence/session92/TASK6701_PLUS_*.json`
- `docs/audit/evidence/session92/preregistration/PR-*.json`
- `formal/session92/`
- `tools/session92/{check_independent92.py,verify_session92.py,write_session92.py,reproduce92.sh,check_public_tree.py,make_public_delta.py,ops92.tsv}`
- `session92.bundle`
- `zip/algebraphysicsflows_session92_source.partNN.zip` + `UNION_MANIFEST.json` (archive of FINAL)
- `PUBLIC_DELTA_S92.zip` + `DELETE_LIST.txt` + `MODES.txt` + `apply_public_delta.sh` (against actual public head)

## 7.1 Required report tables

All tables generated from JSON (Rule 48): input and ref state; merge and J1/J2; AD-113–130 and AD-85; J1–J7; dimension convention and all indices; event types/locality/gluing; quotient vs orthogonal projection; outcome/history equivalence and irreducibility; orientation/stabilizers; six quantities and §9; Path A functional/stability/genericity/isotropy/branches/full Hessian; Path B tensor type/PSD/Ky Fan/extent sets/actual U spectrum/currency/cluster; Path C pre/post capacity/units/KK/box/ball/convex ratio/cascade stop/direct rank distinction/channels; Path D classification/distributions/maxima/endpoint/witnesses; SM chain/AD compliance/E_coll→Q/L1–L4; cross-path agreement; EVENT-RANK; STRICT and SPLIT_ALL separately; gate/diagram from T-verdicts; all 170 verdicts and ★ check; verification; release archive/delta/dry-run; limitations and T6871 onward.

## 7.2 Handoff first line

If verified:

`HISTORY: session92.bundle VERIFIED (refs session80..86, session88..92; Session87 void per AD-86). Preferred: fast-forward ccdr-derivation-audit to the session92 ref. If uploading files instead, apply PUBLIC_DELTA_S92.zip with apply_public_delta.sh ON TOP OF THE CURRENT PUBLIC HEAD <sha> (including deletions and executable modes), then run tools/session92/check_public_tree.py <new public head> <FINAL>; it must exit 0. Do not use a MERGE-based changed-files zip.`

Otherwise state exactly what is delivered and what remains missing.

---

# 8. TERMINAL ACCEPTANCE CRITERIA

Session 92 is complete only if all are true:

1. Exactly 170 tasks T6701–T6870; each one verdict; every ★ terminal; 0 violations.
2. S92-MERGE restores required S90 artifacts/modes and S91-FINAL state; PREREG precedes FLOW and touches no `src/main`.
3. AD-120 is implemented; no hidden r=1; locality/asynchrony/saturation retained.
4. AD-126 is split into outcome/history equivalence; irreducibility uses outcome only; tests prove event-count difference alone cannot force physical irreducibility.
5. T6719 proves quotient composition generally and orthogonal projection composition only under correct intermediate orthogonality; counterexample for non-orthogonal untransported planes.
6. General physical event is local; global projection remains an explicit Euclidean finite-model special case; local gluing and overlap status reported.
7. D=k, n=k−1 convention and all boundary/capacity indices dimensionally consistent; alternate source reading and literal mismatches reported.
8. Path A native functional/stability status established; J4 conditionality explicit; full mode Hessian includes inactive transverse modes; candidate dynamics kept separate.
9. Path B tensor type/symmetry/PSD gate passes or blocks dependent claims; Ky Fan, gap and nesting correctly scoped; monotonicity only with PSD; box extent strata separated from actual U spectrum; cluster rule's U=cI→r=n result and endpoint conflict explicit.
10. Path C pre-event and post-event capacities distinguished; units and KK topology/length convention stated; rho uses actual intermediate body; f transfers active entropy to residue while total S conserved; m_cascade never labelled r_direct.
11. Path D compares direct/sequential by outcome equivalence; history counters are reported separately; irreducible witnesses are physical outcome mismatches, not N_events; model-only and endpoint subsets both reported.
12. Cross-path agreement computed, not asserted. If direct event rank remains underdetermined, say so; do not substitute cascade length.
13. SM AD-113–119 complied with exactly; second-neighbourhood search before supplied matching; E_coll→Q tested as typed map; 81/73 retired; family status remains honest.
14. STRICT governs; SPLIT_ALL separate; AD-85 pending; diagram and gate derived from S92 task verdicts.
15. Verification: focused tests, full S70–S92 regression, independent checks, verifier ≥60, mutants, registered operations, narrative evidence; CI status accurate.
16. Release archive equals FINAL; public delta dry-run from actual public head equals FINAL; public tree checks are not self-comparisons; full SHA/release metadata/bundle/handoff delivered.

Any breach fails acceptance. A scientifically valid `RANK_UNDERDETERMINED` result is acceptable; a fabricated rank law is not.

---

# 9. FINAL RESPONSE FORMAT

Report in this order:

1. **EVENT-RANK terminal:** direct \(r_{\max}(D)\), rank law or underdetermination; sequential \(m_{\rm cascade}\) separately; endpoint bound separately; cross-path agreement matrix.
2. **Path A:** native functional audit, stability operator/absence, genericity scope, conditional isotropy, branch/full-Hessian results and mode→direction status.
3. **Path B:** tensor type/PSD, Ky Fan/gap/nesting, rank selection, cross-rank currency, extent-gap sets versus actual U spectrum, cluster rule and endpoint conflict.
4. **Path C:** pre/post capacity and units, KK premises, box/ball/convex rho, active/residue recurrence, cascade stop, direct-rank distinction, channels.
5. **Path D:** direct/sequential outcome classification, history distinction, physical irreducibility witnesses, direct-rank and cascade-length distributions/maxima.
6. **SM chain:** AD-113–119, E_coll→Q typed map/obstruction, L1–L4, orientation/family/cascade; STRICT governing and SPLIT_ALL separate.
7. **Errata and decisions:** J1–J7; AD-113–130; AD-85 separately pending.
8. **Verification and release:** prereg order, tests, independent checks, verifier/mutations, archive of FINAL, public-delta dry-run, commit chain full SHAs, bundle/manifests.
9. **Author questions:** AD-130 is pending with default YES; ask AD-131 onward only where a true decision remains. Do not re-ask answered ADs.
10. **Next pointer:** T6871.

**END OF SESSION 92 PROMPT — T6701–T6870 (EXACTLY 170 TASKS).**
