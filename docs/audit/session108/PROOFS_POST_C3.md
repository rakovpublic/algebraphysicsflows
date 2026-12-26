# Session108 POST_C3 — proofs and exact limits

This is a new continuation, T8897–T8968. No original S107 assertion or failed/passed receipt is renamed. Preregistration is in `PREREGISTRATION_POST_C3.md`. Numerical dimensions below are supplied by the new finite exports/receipts, not assumed by the algorithms. Source assumptions and software verification are distinct.

## P1. Declared bases and signature

The working theory is B89_scoped plus supplied oriented A1 and the augmentations X10, X22[I86], X23b[I86], Variant A X23a, X_TENSOR_alg[I88], formal HC_P7. PR-B89 explicitly retains each imported scope; its tensor carrier is C^0(K;S+), not a source Lorentz/update law. Operational asynchronous sequential q_source=1 remains assumed. This session does not supply a new full first-order axiomatization of the original physical theory.

The **weaker fixed-lift base used in the new theorems**, L_C3, has the actual real algebra C+H+End(W_colour), its ordered 24 real basis elements and 32-dimensional complex bimodule, actual left/right actions, positive metric G, conjugation J and grading Gamma, and the completed real D space. Its equations are order zero, first order `[[D,pi(a)],right(b)]=0`, Gamma-oddness, `D^dagger_G=D`, and actual J-reality. Completeness of the accepted 32-basis is reused from C3, with the exact pi/J/Gamma/G matrices matched entrywise to the actual production parent. The new computations do not rerun the completed block kernels. The C3 coefficient export and its deterministic sparse serialization are separately SHA256-bound.

Equipped hypotheses (supplied colour/weak division objects, product/exterior/Fock comparisons, admitted parabolic quotient/common K3), operator-lift hypotheses, support hypotheses and conventional chiral/Spin assumptions are **not** replaced by L_C3 or inferred from its dimensions. Full AD150 is not included as a consistent positive hypothesis for these factorized examples. Its existing (A,J) obstruction is retained.

## P2. Fixed-labelled physical generating map

For each alpha,beta, set X=pi(a_alpha)[D,pi(a_beta)], H=X+G^-1 X^dagger G and Phi=H+J bar(H) J^-1. Each operation is real-linear in D. Hence the complete 576-labelled tuple is real-linear. The implementation retains sparse coefficients with the row key

`((alpha*24+beta)*2048) + (part*1024) + (32*i+j)`

where alpha,beta are zero-based, part=0 is real and part=1 imaginary. All omitted rows are zero, not omitted labels. The algebraic codomain is unchanged by a zero label or an echelon pivot change.

At a fixed D, Omega_D is the real span of the X_alpha,beta. The map X -> X+X^dagger_G+J overline(X+X^dagger_G) J^-1 is real-linear, so applying it to any basis of Omega_D has exactly the span of the fixed-labelled Phi tuple. The new sample producer checks this equality against the actual S95 one-form adapter in both rank and inclusion. An echelon-selected physical basis is used **after** the labelled map has been constructed.

The exact homogeneous row system of the entire tuple defines K=ker Gcal. A sparse exact elimination gives K and rank-nullity. Choose standard coordinate representatives complementary to K; if S includes them and Q projects along K, Q S=I and Gcal=Gcal S Q. These two identities and annihilation of K give a faithful **generator-visible** quotient. They do not prove equivalence of all D interactions or identify all D with the same field subspace. For example D and a nonzero real multiple of D have the same field span but generally different labelled tuples. Zero and nonzero neutral/invisible D are explicitly retained.

## P3. Structured rank upper certificates

Two independent upper constructions are used, without all-minor enumeration:

1. The span E of all Phi_alpha,beta(D_k) on the accepted D basis contains Fld(D) for every D. Thus dim Fld(D)<=dim E.
2. Regard each fixed-labelled component S_alpha,beta as an element of Hom_R(V_D,End_R(H)). Exact rank of their constant span is U. Evaluation at a given D is a linear map on that span, so dim Fld(D)<=U.

The implemented every-point upper bound is min(dim E,U). Restricted domains use the same construction after their actual inclusion. A witness of rank w only proves maximum if it meets this upper bound (or a separately proved sharper bound). Neither an old real-22 point nor a new exact point is silently promoted to a generic maximum. Generic lower bounds follow because a nonzero w-minor at a witness is a nonzero polynomial in the bounded D coordinates; upper equality is asserted only with a matching certificate. Rank equations define determinantal strata, not an enumeration of irreducible components.

## P4. Colour-union support and family factors

Let e be the actual colour central unit, P_L its left image and P_R its right image. Their projection, self-adjointness and commutation equations are checked before defining P=P_L+P_R-P_L P_R. Algebraically 1-P=(1-P_L)(1-P_R), so P is the union projection. Conjugation by every admitted gauge/frame equivalence transports this expression and its commutator equation. No stronger rule is inserted.

On the completed D coordinates, `[D,P]=sum c_k[D_k,P]`; its exact nullspace is the full residual subspace. Inclusion is retained, including zero and invisible terms. The implementation separately tests whether separate P_L/P_R conservation follows *on this already constrained solved subspace*. Even a positive result there is not the general Boolean-projector implication: a matrix between a left-only and right-only support commutes with P but not P_L or P_R. The public controls retain that general counterexample.

The condition that every physical generator has no cross-union support is itself a linear row system in D. Mutual row-space containment tests whether it is equivalent to R_col on L_C3. This is an implication theorem, not an output admission filter.

For the completed family space, each old star/J orbit carries its actual arbitrary matrix/symmetric/alternating coefficient factor. P is constant on each original sector, so `[D,P]_(s,t)=(p_t-p_s)D_(s,t)`. A sector pair with equal eigenvalues retains **all** of its previously calculated family factor; an unequal pair retains none. Summing the accepted orbit dimensions therefore gives the complete factored support dimension without a dense96 carrier or a new 282-variable symbolic fluctuation classification. This does not equate the full 282 space with 32 independent matrices times9: the old transpose-involution factors remain essential.

## P5. Alignment, R_med and the positive conditional theorem

R_col is an additional input-side model rule. It is not assumed to remove charged singlets or relative weak freedom. The new exports include constrained singlet and misaligned points where admitted. An old aligned point alone is not the field content of the whole colour-conserving locus.

R_med is UNDEFINED for the inspected existing inputs: representation intertwiners do not specify an interaction mediator, four shared interaction coefficient maps and their factorization diagram. No common interaction factorization is inferred from a common representation carrier. There is no replacement third rule.

A separate positive result **reuses the already source-stated old aligned-support premise**, under its exact visible provenance. It is not called R_med or a newly justified selection principle. In particle coordinates the four weak columns are

`v_up,t = y_t h`, `v_down,t = y_t epsilon(bar(h))`,

with the repository's scalarDirac sign convention, the actual metric Hermitian/J completion, no other non-neutral edges, and arbitrary invisible neutral coefficient. Inputs are h in Q(i)^2, four arbitrary coefficients y_t and neutral coefficient; they are not chosen by a field count.

If h=0 or all y_t=0, all non-neutral Dirac entries vanish and physical fields are zero. Otherwise a weak SU2 transformation takes h to `(norm(h),0)` over a harmless exact square-root extension, with the pseudoreal identity `U epsilon(bar(h))=epsilon(overline(Uh))`. It transforms the same diagram to the old aligned branch, with rescaled arbitrary coefficients. The original aligned calculation then supplies exactly one real four-dimensional weak module. Faithful field extension does not change the rational rank; transport returns the result to the original coordinates. Equivalently, the explicit real map `xi -> scalarDirac(y,xi,G,J)` is injective when at least one y_t is nonzero and spans the physical image. The producer calculates and retains its actual change-of-basis matrix. Central action and conjugate pairing distinguish one complex doublet from merely four support entries.

This theorem has an explicit nonvanishing hypothesis and is **sufficient**, not a claim of necessary/minimal/unique physical axioms. The current finite controls also include a rotated h, zero h and neutral-only D. It proves no source law selecting this factorization and no preferred scalar vacuum. Arbitrary generated-family coefficients remain parameters; a family-wide complete fluctuation classification beyond the accepted factor description is not claimed here.

## P6. Relative fibre implication, not whole-core independence

Forget D from L_C3 while retaining all actual pi/J/Gamma/G/equipped comparison data used here. The same fibre contains zero, nonzero neutral invisible, aligned, misaligned and unrestricted exotic points. All meet exactly the declared fixed-lift D equations (and R_col only where actually checked). A rule claiming a nonzero one-doublet image throughout a fibre is refuted by any two verified allowed outputs that differ. This establishes nonconstancy/failure of implication on that particular fibre. It neither produces a countermodel of every original B_work axiom nor uses inconsistent full AD150 hypotheses. Stronger whole-core non-entailment is withdrawn, not inferred from a failed source search.

Sequential q_source=1 constrains serialization of source events. No declared equation relates this event-arity datum to the matrix/tensor rank or shared weak columns in L_C3. Appending the same operational sequential-event datum to both fixed-lift examples does not restrict their D coordinates. That statement is about the explicitly decoupled weaker signature, not a theorem that no stronger source model could link them.

There is no nonzero SU2-fixed vector in the fundamental: its central element -I sends v to -v, so a fixed v vanishes in characteristic0. This does not obstruct the natural fundamental module, its invariant nonzero locus/orbits, or covariant operator families. No preferred nonzero vacuum is required for the structural module theorem.

## P7. Actual naturality and descent limits

Under x_new=F^-1 x_old, pi and D transform by F^-1(-)F, G by F^dagger G F and the antilinear real-structure matrix by F^-1 J bar(F). Using its actual inverse in the projected physical map gives each transported Phi'=F^-1 Phi F with its **same** alpha,beta label. This proves a commuting square for every D and every label, not just equality of ranks. The new frame operation evaluates all576 squares at the retained point and transports the support projector/equation. The quotient gauge matrices are calculated on the accepted D basis; kernel stability and the quotient intertwiner are checked exactly.

This is a GL coordinate equivalence, not extra fixed-metric gauge symmetry. Covariant constraint loci are not global sections. A global solution requires actual compatible sections and retained coefficient/internal arrows. The new executable operation does not implement a full common-object extension through every S106 overlap; that requested integration remains partial. Existing C3 diagram/descent producers are reused, not replayed or silently generalized.

## P8. Source/admission boundary

Only the preregistered source route is examined: actual oriented A1 -> S104 native/Fock/exterior comparison -> proposed exceptional target. Existing maps authenticate modules and Lie spans; they are not a native source-to-E8 algebra/action/admission map. The proposed associative-multiplication condition cannot be applied to a target supplied only as an E8 Lie algebra without specifying a different category/multiplication. There is no specified source functor extending to the exceptional admission object. This is a precise unavailable map/domain, **not** a universal obstruction to all CCDR theories. No external envelope or alternative ambient search is used. Triality slots remain inequivalent; three directions are not three equivalent generations. T8856/T8857 and AD229 base/successor/closure/flow obligations remain unchanged. No positive native arrow is exported as a success enum.

## P9. Constructor dependency audit — no false v6 delivery

| Clause | Existing actual access path | Mathematical requirement versus inherited software |
|---|---|---|
| v5 composition | Completion.Request.previous -> v4 Request.previous -> S106 v3 | v5 unchanged; v3 representation/scalar/history inherited |
| fixed laws/characters | v4 Request.laws; characters.parent==laws; laws.genericDiracStratum && activeMajorana | generic active-M converse is not M=0 character uniqueness |
| operator scalar | v4 operator.parents.laws.parents.scalar/couplings | new map retains these comparison/operator ancestry objects; NO removed-scalar claim |
| heavy elimination | v4 Request.effective -> full-heavy inverse | standalone ranks0–3 do not remove this inherited requirement |
| faithful quotient/anomaly | v5 anomaly.parent==v4.characters | actual ordinary4D-Spin connected-Z6 representation theorem reused, including non-liftable bundles; not all anomaly backgrounds |
| new map/kernel/support | CompletedBasis.lift -> old Operator.Result -> laws | finite map and support rules are new; inherited operator/equipped presentation retained |

No minimal v6 constructor was completed in this run. Therefore no old scalar, active-M, full-heavy, v4 or v5 parent is described as removed or made unreachable. No version number is used to conceal this. The requested fully dependency-pruned compatible-object composition and its premise-independence controls remain PARTIAL/NOT_IMPLEMENTED, not a source boundary and not a positive v6 theorem.

For an eventual smaller construction, sufficient mathematical parents should be separated from comparison/history objects before retaining them: representation/common-family/evaluation; independently justified lift characters and faithful quotient; actual scalar/support map; invariant coupling spaces; conventional chiral category; representation-specific ordinary-Spin anomaly. Coupling spaces do not select numerical coefficients. Optional heavy rank r retains `3*15+(3-r)` light particle states; projection, elimination and mirror removal differ. This dependency table is analysis, not the absent executable constructor.

## P10. Scope of final acceptance

New public operations run through the same local owner, single S107 registrar, normal MathTool transfer and existing typed graph. Actual parent/private-constructor controls are Java responsibilities; the independent driver checks exported arithmetic and source registration semantics, not simulated Java identity. Historical C3 equations, source-kernel/geometry/anomaly censuses and broad regression tests are not replayed. All new code/control/input hashes and failed/unrun scopes are retained separately.

No compactification-trigger theorem, simultaneous-collapse rule, or per-event compactified-dimension formula has been established. Operational q_source=1 remains a working assumption, not any of those derivations. No new author answer/adoption, preferred vacuum or numerical mass/mixing/coupling claim.

## P11. Actual H1 numerical conclusions

The final independent changed-law gate passes9006 equations,19979 explicit sparse-entry comparisons and7 source semantic checks. Java14 new controls pass after one affected-only test-witness repair;2 unchanged affected old methods retain H0 acceptance. All production code and driver bytes are unchanged by that repair.

- Entire map kernel2, accepted zero-based coordinates28,29; quotient30 with the other standard coordinate representatives.
- Universal physical envelope dimension30; constant labelled-operator span46; every-point bound30. The unrestricted point22 is a lower witness, not a matching maximum certificate.
- R_col domain20; completed K3 domain174. Restricted bound10 is achieved by an exported point10. Thus maximum10 and generic rank10 on a nonempty real-Zariski-open subset of this precise one-family colour-support locus follow by P3.
- The attaining constrained image has weak doublet multiplicities2 at each primitive charge+3,-3 and singlet multiplicity1 at+6,-6. Real dimensions8+2=10. The full22 point also has the declared colour (anti)triplet components.
- Cross-union physical vanishing iff R_col is TRUE by mutual exact row-space containment. Separate left/right support conservation is TRUE on this solved D-locus; the general projector-only implication remains false.
- Sample dimensions: aligned4, unrestricted22, colour-general10, weak-misaligned8, charged-singlet2, nonzero-neutral-invisible0, zero0, old-aligned-rotated4, old-aligned-zero-direction0.

These are actual finite results on the declared domains. None of them closes the absent v6 constructor or upgrades the bounded source route.
