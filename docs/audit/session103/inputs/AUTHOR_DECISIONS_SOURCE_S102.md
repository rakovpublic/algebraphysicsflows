### AD-224 — Least occupancy versus isoperimetric fold-axis selection

**DECISION: YES — retain the default.**

Least occupancy remains the primary native axis-selection criterion:

\[
a_*=\arg\min_a U_a.
\]

The isoperimetric criterion remains a comparator, not a replacement selection law. Where the two disagree, report the disagreement explicitly. Do not silently substitute shortest-axis or minimum-area selection for least occupancy.

**Consequence:** a geometric optimum cannot override the occupancy-based selection without a separately derived equivalence theorem.

**Implementation interpretation:**
- The selection rule itself is adopted.
- The actual source-faithful \(U_a\) still has to be recovered or derived.
- Adopting \(\arg\min U_a\) does not make an unspecified occupancy tensor numerically computable.
- A shortest-axis or isoperimetric result remains a comparator even when it agrees with least occupancy in a particular fixture.
- Ties must preserve the full minimizing set. Do not invent a preferred direction.

### AD-225 — Kaluza–Klein relation: source or comparator

**DECISION: SOURCE_CONDITIONAL.**

Retain the KK relation only as a source-conditional assertion. Do not adopt it as an independently derived physical law.

It may be used as a comparator for checking a native derivation, but a match to the KK relation does not establish that the relation follows from CCDR dynamics.

**Consequence:** no KK assumption may be used to close a missing compactification, spectrum, or mass-generation derivation.

**Implementation interpretation:**
- Preserve KK input and output as explicitly conditional.
- Require source provenance and hypotheses for every use.
- Do not promote a KK match to a native physical arrow.
- Do not use KK to supply a missing reset, spectral law, transfer law, event amount, or mass-generation mechanism.

### AD-226 — Queue, simultaneity and \(f=\phi\)

**DECISION: SEQUENTIAL CORE RETAINED.**

Preserve asynchronous, one-spatial-direction-at-a-time local compactification. Simultaneous multi-direction collapse is not adopted.

However, distinguish three questions:

- Serialization is required by the governing hard core.
- The ordering or priority policy for multiple eligible events remains unadopted.
- \(f=\phi\) is a boundary state. It does not automatically mean that an event fires. Firing requires a native trigger/update-law result.

A queue may represent eligible events, but its presence does not prove a native event-transfer law or prescribe FIFO, priority, or simultaneous execution.

**Consequence:** do not invent a queue policy to complete the implementation. Keep the event-ordering and equality-trigger questions explicitly unresolved.

**Implementation interpretation:**
- Operationally retain \(q_{\rm source}=1\) per elementary local event as `SOURCE_QUOTED/HARD_CORE`.
- Preserve asynchronous one-direction-at-a-time serialization.
- Do not interpret the core as a proof that the remaining equations independently entail rank one; test that separately under H1.
- A sum of several sequential event ranks is not a single simultaneous event rank.
- No FIFO, priority, equality firing, global scheduler, or zero-time simultaneous execution convention may be silently added.
- At \(f=\phi\), return a boundary/eligibility result unless a native trigger/update-law certificate proves firing.

### AD-227 — P7 cover and atlas obstruction

**DECISION: FIXED-ATLAS RECONCILIATION REQUIRED.**

Retain the complete current P7 atlas, including obstructed component **15:0**. Do not delete, bypass, or weaken that component to obtain positive Q/A3 results.

Permit only mathematically justified common refinements of the full cover. A refinement must preserve the represented object, transition data, overlap compatibility, and all components. Recompute the local-to-global descent and obstruction on that refinement.

The possible outcomes are:

1. The obstruction persists under admissible refinement: record a scoped P7 obstruction.
2. It disappears under a valid refinement: prove that the original obstruction was cover-dependent and establish refinement invariance.
3. No admissible common refinement can be established: report `COVER_UNDERDETERMINED`.

**Do not continue the positive Q/A3 derivation unchanged while component 15:0 remains unresolved.** Nonidentity holonomy alone is not the obstruction proof; the actual local-to-global incompatibility must be identified.

**Implementation interpretation:**
- Preserve all 16 complexes, all 17 components, every addressed vertex, all relevant overlap data, and the complete `15:0` component.
- Reuse `P7CoverRefinement` where applicable.
- An equivalent re-covering or chart-copy pullback cannot be presented as a physical repair if it preserves the same descent category and local empty locus.
- A genuinely different physical representation must be constructed from justified upstream source data and must explain which representation, object, transition, overlap, or component data differ.
- If a common refinement is claimed, record its maps, represented object, transition compatibility, overlap compatibility, component coverage, and exact descent recomputation.
- Do not use a positive local Q choice to bypass the unresolved global obstruction.

### AD-228 — SINGLE versus PROJECTOR metric completion

**DECISION: REPORT BOTH; ADOPT NEITHER.**

Preserve both constructions as separate candidates. Compare their induced metric, kernel, rank, restriction to the spatial leaf, and compatibility with the complete reset.

Do not identify them as equivalent without a theorem, and do not select one merely because it reproduces the desired one-dimensional result.

**Consequence:** neither construction becomes a new adopted physical premise. A geometric projector is not itself a complete physical reset map.

**Implementation interpretation:**
- Report SINGLE and PROJECTOR independently.
- Compare metric variance, kernel, image, full Jacobian, physical spatial restriction, and complete-reset compatibility.
- Do not put \(q=1\) into the choice criterion.
- Preserve disagreement or underdetermination.
- No metric completion is promoted to native reset without actual component maps and source provenance.

### AD-229 — E8 induction and SCAN

**DECISION: NO IMPORTED E8 INDUCTION.**

E8 may be used as an algebraic comparator and SCAN as a computational investigation method. Neither is an adopted source premise or a substitute for native derivation.

SCAN may establish an exhaustive result only when the finite search domain, completeness of enumeration, and exact decision procedure are independently established. It cannot establish a general induction theorem by itself.

Any E8 induction claim must provide its native base case, successor construction, closure argument, and compatibility with the CCDR algebraic flow.

**Consequence:** no E8-derived closure, multiplicity, or representation result is promoted to a CCDR theorem without that proof.
