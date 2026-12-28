# S116 second extension: adjoint spectral image and source-compatible Clifford operator

## 1. Mandate, assumptions and execution boundary

The 28 December 07:07 extension continues the SAME owned `session116-sol61` worktree from `f3e7336350e0a07522a06d4d47a4b8906f4c8b46`. Previous C0/C1/D0 receipts and user-facing deliveries are retained, not pooled with new acceptance. T9986–T10007 add 22 obligations: 190 S116 obligations in all, next T10008. Counting tasks does not prove physical conclusions.

Core CCDR assumptions remain working axioms. No independent empirical derivation of those primitives is demanded. AD224–237 and AUTH115 remain binding, including the distinction between three source directions and a family theorem. No new author answer, physical axiom, spectral-flag adoption or AD238 is invented.

**FINAL STATUS: IMPLEMENTED_UNVERIFIED — the new verification did not reach mathematical tests.** E0 and the sole E1 pair both stopped in test compilation. Production1174 sources compiled in each attempt; test-source compilation of426 sources did not complete. Java tests executed:0. Independent matrix identities/entries/scalar checks:0. The earlier passing D0 slice is NOT evidence for these additions. A final test-declaration correction is committed statically but was NOT recompiled or tested. See §8 and VERIFICATION_S116_CONTINUATION2.json. The formulas and rank table below are analytic deductions from the matched prior decomposition, not outputs of a successful new reconstruction.

The construction phase remained static until the frozen E0 pair. Exactly one E0 plus one grouped E1 pair ran; no E2, predecessor/full suite, CI or push. All failed evidence is retained. This report does not call the new software accepted.

## 2. An actual source-adjoint operator replaces a labelled carrier projection

Let g be the existing source-real E7(-25) in its actual faithful 56-dimensional FTS realization. Work in its complexification and the accepted choice-relative decomposition

    g_C = sl6 + sl3_gen + (Lambda2 W6 tensor C3) + (Lambda4 W6 tensor C3*).

No previous Lie closure or branching census is repeated. Those actual embeddings are matched immutable inputs. Fix the already declared generation Cartan and supply real lambda=(lambda0,lambda1,lambda2) with sum zero. Define the ACTUAL source element

    h = inclusion_gen(i diag(lambda)),       D = ad(h).

The producer checks that h is fixed by actual source conjugation and is skew-Hermitian in the inherited faithful 56 realization. It does not substitute the colour A2. The operator `derivative(x)` calls the original source bracket [h,x], not a rank flag or a diagonal placeholder. A second factored implementation uses the accepted exact retractions and is compared to the bracket.

### Complete spectrum from the matched decomposition

- On sl6: D=0, multiplicity 35.
- On the two generation Cartan directions: D=0.
- On generation E_ij: eigenvalue i(lambda_i-lambda_j), i != j.
- On each of the 15 Lambda2 columns of triplet label k: i lambda_k.
- On each of the 15 Lambda4 dual columns: -i lambda_k.

These are equations of actual source matrices, not desired charges or requested ranks. Hence

    rank_C D = 30 #{k: lambda_k != 0} + #{(i,j): i!=j and lambda_i!=lambda_j}.

The same dimension holds over R on the source-real fixed spaces. No family-number parameter is supplied. The three coordinates describe an element of the already DERIVED generation sl3, not three stipulated physical families.

### All rank strata, including degeneracy

| Supplied real trace-zero Cartan | Image dimension | Kernel dimension | Ranks in the three labelled Cartan32 summands |
|---|---:|---:|---|
| nonzero, all lambda_k distinct and nonzero | 96 | 37 | 32,32,32 |
| nonzero, two lambda_k equal | 94 | 39 | a permutation of 32,32,30 |
| nonzero, one lambda_k zero | 66 | 67 | a permutation of 32,32,2 |
| h=0 | 0 | 133 | 0,0,0 |

All four possibilities follow from trace zero: two zero entries force all zero, and three equal entries also force zero. The complete algebraic-family criterion is exactly

    Delta(lambda) = product_k lambda_k^2 * product_(i<j)(lambda_i-lambda_j)^2 != 0.

This is a derived, Weyl-invariant criterion for this OPERATOR IMAGE, not sufficient physical eligibility. A magnitude cutoff can split a family because root-singlet and mixed frequencies need not agree; no physical spectral window is inferred.

### Actual polynomial projection and partial inverse

Let Omega contain the DISTINCT nonzero squares among lambda_k and lambda_i-lambda_j. The bounded polynomial

    Q0 = product_(s in Omega) (1 + D^2/s),       P = 1-Q0

is the zero-spectral projector and its complementary image projector. The empty product at h=0 is the identity. D is diagonalizable by the accepted decomposition, so the formula holds for every x, on every stratum, including additional frequency collisions. Its degree is at most 12; repeated frequencies must NOT be inserted repeatedly. The examples (1,2,-3) and (1,3,-4) have the same image but different minimal polynomial degrees.

The implementation supplies both the bracket-only product and the efficient factored P,Q0, plus a partial inverse D^+ with coefficient 1/(i omega) on nonzero weights and zero on the kernel. Thus D D^+=P, P^2=P, DQ0=0. These statements are no longer merely a list of chosen 32-dimensional summands.

The actual positive Hilbert–Schmidt pairing is tr(x^dagger y) in this faithful realization. Since h^dagger=-h, D is skew-adjoint for that pairing and P,Q0 are orthogonal projectors. This is NOT the indefinite Killing form, an E7-invariant positive metric or a promoted physical metric. Source conjugation commutes with D and the real polynomial, so both projections preserve source reality.

For Delta != 0, im P equals the earlier Cartan96 and ker P equals the earlier 37 complement. Relative to the existing pair/line/Cartan choices, the real image is therefore three complete complex16 family TYPES as real GSM modules. The projector itself needs only the adjoint and h: it does not require a supplied Fock pair or a physical family module. Its identification with SM charge types uses the earlier matched GSM/pair comparison. This genuinely reduces the mathematical input boundary without identifying adjoint transformations with physical fermionic states.

## 3. Covariance and a sharper obstruction to making this generation-symmetric

Because h lies in the commuting generation sl3, [h,GSM]=0. Therefore D and its polynomial commute with the matched GSM action. Under an actual generation Weyl element w, h maps to whw^-1 and P_h maps to Ad(w) P_h Ad(w)^-1. A repeated-eigenvalue example is included, so this is not just the generic statement that all projectors onto the same Cartan96 coincide.

There is also a stronger obstruction than the old single root/Cartan witness. The COMPLETE GSM-singlet space in the adjoint is

    (sl3_gen)_adjoint + C^2.

Indeed none of the mixed Lambda2/Lambda4 pieces is a GSM singlet, and the sl6 centralizer is exactly two-dimensional. A complete three-family complexified real carrier, 3*(16+16bar), has SIX complex GSM singlets. If such a carrier were also invariant under the FULL generation SU3, its six-dimensional singlet subspace would be an SU3 submodule of 8_adj + 1 + 1. Projection onto the simple adjoint module has image either 0 or all 8; its kernel has dimension at most 2. A submodule therefore has dimension at most 2 or at least 8, never 6.

**Consequently no GSM x full-generation-SU3 invariant submodule of this adjoint has the complete three-family module type.** This is a conditional representation-theoretic obstruction, not a physical SM no-go: full generation SU3 need not be a physical unbroken symmetry. It explains precisely why choosing h/Cartan cannot silently become a fully generation-equivariant matter selector. A source theory would need to justify symmetry reduction, a different ambient matter construction, or a different identification. None is adopted here.

## 4. The previously abstract real-structure change is now an explicit Clifford comparison

Keep the SAME actual D7/Fock/equipped bridge. Let R be E7 source conjugation in exterior32 coordinates and C10 the conventional internal Clifford-real matrix. Both exchange parity and square anti-linearly to +1. Write Q=R_odd,even and C=C10_odd,even. Define

    A_even = 1,       A_odd = C Q^-1.

Then A R = C10 conjugate(A). This is the UNIQUE parity-preserving change with even restriction the identity satisfying that equation. The old zero simultaneous fixed domain remains true for the OLD FIXED pair of maps; it is not contradicted by CHANGING the comparison.

The implementation now constructs A, A^-1 and all ten matrices

    gamma_source,a = A^-1 gamma_old,a A.

It reuses the existing D7 Clifford matrices; there is no new Clifford/rotor/field engine. Thus the full internal Clifford relations, parity and R conjugate(gamma_source)=gamma_source R hold. Tensoring with the existing Lorentz4 dictionary gives the factored Cl(11,3) action and a source-compatible real involution on the SAME total chiral halves. Only two 16x2 branches are allocated, never a dense 64/128 representation. No D7-inside-E7 or native signature theorem is claimed.

The compact GSM action commutes with A because both real structures match that action, and A is the unique extension of the identity on even16. Thus the changed Clifford comparison does not change the matched GSM representation. This is checked on all twelve actual compact gauge generators.

### Positive Clifford metric versus the actual equipped metric

Let F be the ACTUAL canonical full Fock matrix, reconstructed independently from its existing native WITT creators and vacuum. These creator coordinates must not be confused with Euclidean Clifford10 coordinates. Define

    K_Cl = A^dagger F^dagger F A.

This positive Gram form makes the new internal Clifford generators Hermitian, source conjugation antiunitary and the compact gauge action skew-Hermitian. It is DERIVED comparison data, not a physical-metric adoption. The actual equipped pullback K_eq remains separate: K_eq-K_Cl and all ten gamma^dagger K_eq-K_eq gamma defects are exposed. Their values are outputs; equality is not installed as a premise. Changing Clifford comparison and metric does not repair an unproved original-category source identification by relabelling.

## 5. An actual conditional local first-order operator, not only current coefficients

The new producer also provides parent-stamped immutable first jets and gauge potentials. Supply:

- an ordinary local orthonormal Spin(1,3) frame, as before;
- a factored field psi and four first derivatives partial_mu psi;
- four actual compact GSM Lie potential components A_mu, obtained from su2/su3/real-theta inputs through the existing matched representation;
- six real Lorentz bivector coefficients omega_mu,ab for each mu.

Define explicitly

    Omega_mu = (1/2) sum_(a<b) omega_mu,ab gamma4^a gamma4^b,
    D_loc psi = i sum_mu gamma4^mu (partial_mu psi + A_mu psi + Omega_mu psi).

These are ORDINARY four-dimensional gammas, not Gamma10 tensor gamma4. They exchange the total D7 half while leaving internal parity unchanged. The source-charge operator anticommutes with ordinary gamma4; anti-linearity changes i to -i, so D_loc preserves the source-reality condition when the input first jet is real. The potential and spin connection commute with the real structure. This is an actual pointwise first-jet map, not an unbounded global Dirac operator, self-adjoint extension, PDE solution, Grassmann/statistics law or D_CDT.

For a LOCAL infinitesimal gauge parameter X and its four derivatives X_mu, use

    delta psi = X psi,
    delta(partial_mu psi) = X partial_mu psi + X_mu psi,
    delta A_mu = [X,A_mu] - X_mu.

The code constructs these supplied compact Lie components in the focused cohort. Direct evaluation gives delta(D_loc psi)=X D_loc psi, including the inhomogeneous derivative terms. This is stronger than only a constant-gauge commutator check. The local kinetic pairing psi^dagger K_Cl gamma4^0 D_loc psi is likewise infinitesimally gauge-invariant. The code returns its actual complex coefficient; it does not assert an integrated real quantum/source action.

This completes a concrete local mathematical step left open by the previous current-only report. It does not identify D_loc with the source's spectral-action symbol, choose physical connections/fields, establish global bundle descent, derive Higgs/Yukawa/scalar exclusivity or remove mirrors.

## 6. Architecture, controls and limits

Two indispensable families extend the SAME existing S116 registrar BEFORE the unchanged snapshot/single normal registration loop:

| Operation | Request / result | Inputs and bounded computations |
|---|---|---|
| `e7-adjoint-spectral-image-s116` | `Session116AdjointSpectral` | same adjoint + declared h; fixed 3/6/56 maps, existing bracket/retractions, polynomial degree <=12; no dense133 solver |
| `source-compatible-clifford-s116` | `Session116SourceClifford` | SAME D7/Fock/actual bridge; 32 internal matrices and factored16x2 halves; explicit Jet/Potential parent stamps |

The existing `Session116D7` only gains a defensive getter for its already constructed internal matrices. Existing owners, MathTool/AlgebraFlow transfer, initialization and typed graph are reused. No parallel dispatcher, second owner, new exceptional closure or generic solver/exterior campaign.

The WRITTEN, UNEXECUTED cohort is designed to initialize necessary parents once, not old @Test methods. Its assertions cover all rank strata plus frequency collisions; actual bracket versus factored/polynomial maps; partial inverse, source reality, orthogonality and Weyl covariance; complete internal Clifford equations and factored14D actions; both metrics; source-charge first-jet behavior; genuinely inhomogeneous gauge covariance; exact foreign-parent, malformed potential/jet, wrong-chirality and defensive-copy controls. A foreign parent-stamped E7 view reuses the existing cached FTS, not a second cold closure.

The independent driver imports ONLY the existing sparse arithmetic definitions. It never calls an old driver's run/main. Its unexecuted mathematical body reconstructs new ad(h) equations on all133 MATCHED basis matrices for each supplied h, plus full-support projections and polynomial evaluations; it does not replay old A5/A2 closure/branching. In the actual E0/E1 runs it reached only file bindings, then stopped for missing exports before any mathematical assertion. Creator/vacuum Clifford reconstruction and factored first-jet formulas are independent of producer status/rank flags. Input/schema assertions and mathematical scalar/matrix counts remain separate. Private Java owner/discovery claims remain Java-only.

## 7. Scientific decision after this constructive extension

The algebraic missing map is narrower now: an actual adjoint-domain operator, image, constraint projector, real carrier and source-compatible local Clifford/first-order comparison exist. But the authorization chain is still

    raw source C0(K;S+) / actual physical states
      -> justified source-to-adjoint matter map (if adjoint matter is appropriate)
      -> source selection of h and of an allowed spectral/domain condition
      -> physical U, complete-family F and selected common B.

Neither h nor the decision to retain its nonzero image is a native source law. In particular, the polynomial Q0=0 must NOT be imposed merely because it yields 96 dimensions. Both zero and nonzero spectral sectors and every rank-degenerate case are retained in this analysis. This report does not propose a target-rank admission predicate or eligible-empty model as a theorem.

AUTH115's actual source-equation review still supplies no such map/selection. Our actual D_loc is not a formula for D_CDT. The new full-generation-symmetry obstruction adds a concrete condition that a proposed native identification must address; it does not prove physical underdetermination or inconsistency of the SM.

**Decision remains UNRESOLVED_FAMILY_SELECTION.** Full S, new complete S[E], physical eligible-three/commonB, native gauging/Weyl/mirror/scalar/global selection and A_source remain unproved. Original AD150, fullP7(15:0/DNT), AD229 and completed-S elimination retain their exact previous statuses. These scientific gaps are distinct from the newly implemented finite operator constructions. No additional axioms were silently introduced.

## 8. Final execution and delivery

### Actual runs and static correction

| Epoch | Java | Independent | Mathematical execution |
|---|---|---|---|
| E0 | production1174 compiled; test compile failed on `Arrays.asList` matrix/row type inference | missing export after41 binding/schema assertions |0 tests,0 matrix identities,0 scalar assertions |
| E1, sole grouped repair | production1174 compiled; test compile failed on undeclared checked exception from parent fixture | missing export after48 binding/schema assertions |0 tests,0 matrix identities,0 scalar assertions |

E0 source: `51c97082ac2ba611fbd0eb04e9e63ba503a4d9c5`; freeze commit `3b9dd8a2edcb0e1da78ca954fd8511bde7717009`. The E1 single-matrix-list correction uses `Collections.singletonList` and changes no production code/assertion/driver. E1 source: `169d9a8693abd8ac428466e50bbcb1854d9dc04a`; freeze commit `bfb62a1544a42e4afceb5a59fc01a788f3d776ee`.

After E1, the actual declaration `Session115ContinuationTest.parents() throws Exception` was read. Adding `throws Exception` to the first new test method is a static-only correction, committed at `e89e1389ec85bac7a107f16d5c1fe8394bbe9047`. No further test/compile/checker invocation followed. Current production and driver code are unchanged from the production-compiled snapshot, but the new functional paths, test compilation after that final correction, matrix exports and independent reconstruction are **UNVERIFIED**. No assertion has been weakened or disabled.

Both failed Java logs and all receipts ship byte-for-byte. The41 and48 file/cohort bindings are NOT mathematical confirmations, and are not pooled with the older D0's540 identities. Private Java identity/discovery/negative controls were written but did not execute. The current deliverable is new implementation plus analytic proofs and honest failure evidence, not a verified SM extension.

The final ZIP comment/filename identifies the delivery commit. Its current annotated documents differ from the frozen as-used versions, recoverable at the commits above. Reproducing a future check requires a new authorized epoch/freeze; neither failed epoch may be overwritten. The last verified S116 extension remains delivery `f3e73363` and its original CONTINUATION ZIP. No full SM derivation, physical-family selection or new native law is claimed.
