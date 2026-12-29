# S122 source recovery and strategy changes

## Reconciled repository history

Public start: `d1dd91b36927ae159f0ba1cca4fdd12b22aef04c`, parent `3cb1c9ef138a9a0a5e0e3589f2a270f0b06d8190`.
Local Session121 delivery: `c31bd9f69fd765a7fc2228a7a803d7d68f66da1a` on retained locked branch `session121-sol61`.
**Both commits have exactly the same Git tree `44e5c70bba3914f223c4b0eef59137f5222978ae`.** They are not asserted to have the same ancestry, signature or author metadata. Neither is rewritten. The existing S121 implementation is reused, not cherry-picked twice.

All public heads/tags were enumerated; the pipeline, universal-mathematics-mapping and master tips are ancestors of the current audit baseline. Their source is therefore already in its history. The dependabot branch is a dependency-update comparison, not a new physical source. The non-ancestor `new-branch@6944c90248c33b0d1f11276f4910dab082c7e6cf` contains two unmerged December 11 commits and 1,791 paths; 599 blobs differ from the current audit tree. Its source-relevant path/blob comparison and status records were inspected: the SM synthesis documents and SpinDirac agree with current source, its status remains Session34/physical-SM-unresolved, and the only differing Dirac/synthesis construction is an older `FiniteDiracSpectralAction` containing deletions only relative to the current file. No unseen represented physical Wilson source was recovered from that comparison. Fetching adds remote-tracking refs and preserves local branches/worktree locks. The new owned sparse worktree stays under the original project in `.worktrees/session122-sol61-owned`.

Task discrepancy: T15636–T15638 are not hypothetical S121 allocations. They are explicitly allocated in the already tracked **S120 continuation1** task/derivation/overlay/handoff files. Its next-unused pointer is T15639. S122 therefore starts at T15639, preserving the original S120 4,096 allocations and 2,207 inherited references and claiming no full original physical obligation discharged.

## Extended authorized-source recovery

Authority master remains `rakovpublic/CCDR@1f8f97f1b5c89d5d915ea157be382336b7720f2e`. Its recursive tree is complete (5,893 entries). All seven public branch trees were retrieved; all 101 default-branch commits were enumerated through the GitHub API, ending on the second page. A filtered Git fetch into the pre-existing temporary authority cache recovered all seven branch histories; the union with the preserved earlier source ref has 112 commits. A full history **path** search found 7,006 distinct historical paths. This is not a claim to have read every historical blob.

Unlike the earlier bounded S121 search, this pass downloaded/extracted English synthesis and SM companion candidates and read the substantive SM construction texts themselves:

1. `sm_derivation_en.docx`, 163 XML paragraphs. Its opening scope states that the structural identifications do not derive the full SM Lagrangian. Paragraphs 79–85 explicitly retain the full Lagrangian as open. It supplies no represented simplicial overlap matrix, physical field functor or global domain.
2. `sm_derivation_en (1).docx`, 145 paragraphs, **Part I — The Complete Mathematical Chain**. This is a strong candidate for the companion named in Synthesis §21.2; an explicit unique cross-reference proving that identity was not found. Paragraph 113 requires (a) spinor placement on simplices, (b) gauge links on faces and (c) the overlap sign function. It does not provide those concrete data or an explicit adapted Wilson formula. Paragraphs 82–84 propose substitution of a CDT operator into a spectral action, but do not derive its finite internal algebra/module from the source. The historical path has one modifying commit, `da4a4b9d91917415cc90bcbf3d53ab03831514e0`; the earlier `sm_derivation_en.docx` has one, `9b3c3959fed3359c217ec9db72520da1af0a8dad`.
3. `sm_gaps_lgt_as_ssm_rvm_aqn_cdt_tn_ccdr_en.docx`, 142 paragraphs. Paragraphs 33–35 assert the spectral replacement, paragraphs 59–63 describe links/plaquettes/simplicial adaptation, and paragraph 55 explicitly says the full integration has not been performed. This is a programme, not the missing represented source packet. Its path history has one modification, `c6be45fbbb118b6a3d86a09d441420141bf8d6ac`.
4. `sm_derivation/CCDR_SM_Derivation_Manuscript.tex`, read from the pinned authorized tree. This is the November algebra-level manuscript, not an unnoticed physical overlap construction. It explicitly distinguishes the additive parity fold from multiplicative specialization, states that the displayed 16-state charges have no implemented map to Dixon coordinates/minimal ideals, and retains the physical gauge-identification boundary. Its other public branch is already an ancestor of the current audit branch.
5. Current uploaded CCDR v7.10 and Synthesis v3.9 were independently extracted from DOCX XML, preserving their source bytes. Their hashes agree with the pinned authorized documents and the prior S121 provenance.

The v7.10 upload SHA256 is `05dd5f3569c885081d1551796230becc92326ac17eb03e27a04f8df7ef489bdb`; Synthesis v3.9 is `b43628060d0424a3b23e2f2ab3dbef61764e1f04440d269044b3b79e385108a6`.

The Thesis Commons API was queried directly at `https://api.osf.io/v2/preprints/7zn3x/` and its OSF storage listing. It resolves to `7zn3x_v2`; the title still says v7.9 but the only listed file is `CCDR_v7_10_EN.docx` (122,254 bytes, file ID `6a3ca8679936e0db4adfe0c7`), with `links.next=null` and total=1. No companion was listed there. This bounded endpoint result does not prove no companion exists elsewhere.

The initial content scan accidentally examined the alphabetically first authority branch rather than master. That epoch is explicitly non-exhaustive (38 name candidates, nine text files); the subsequent master document recovery, seven-branch tree scan and full historical path search supersede it. No absence conclusion relies on that initial scan.

## Mathematical corrections, not automatic source adoption

The March complete-chain candidate displays

    S5 > A5 > A4 > V4 > Z3 x Z2 x U(1).

Its final inclusion is impossible: V4 has order four, so has no subgroup of order three or six and no infinite subgroup. The valid finite branch is S5>A5>A4>V4>C2>1; A4>C3>1 is a different branch, not a continuation through V4. A fixed Z3 group alone does not derive a continuous SU3 limit. The earlier exact S103 group audit already establishes this boundary and is reused, not rewritten. The candidate's assertion that exp(2 pi i Y)=1 implies arbitrary rational Y is likewise not the ordinary U1 character statement; in that normalization it implies integer Y. Rational physical charges require the actual representation, normalization and quotient data. No desired charge table is inserted to repair it.

Similarly scalar multiples of the identity commute with every C6v representation; an equal positive mass triple gives the Koide expression 1/3, not 2/3. Point-group invariance alone therefore does not imply the candidate's exact Koide theorem. AD236 independently prevents identifying three directions with a physical family count. These are scoped failures of particular claimed implications, not incompatibility of the CCDR sequential core.

## Dependency changes actually used

1. **History reconciliation:** identical S121 trees eliminate any need to duplicate/rebuild the S121 symmetry/anomaly algorithms.
2. **Companion recovered as a candidate and read:** source search no longer stops at “missing companion”; its explicit instruction isolates overlap construction and same-action integration as dependency-ready mathematics. It does not authorize importing its impossible subgroup chain or familiar target tables.
3. **Local A1 result reused:** S104/S114 already supply the parent-dependent local algebra/module result. Generic SM-generator discovery is not repeated.
4. **Existing overlap engines found:** source grep recovered the native 2D simplicial frame/spin overlap certificates and exact Hermitian inertia. S122 reuses inertia and existing source/action arithmetic instead of constructing another spectral engine or asserting those 2D controls are the physical 4D object.
5. **Finite sign proved unique from actual coefficients:** a checked rational certificate avoids selecting an arbitrary spectral flag and proves invariance across valid certificates of the same H. It does not resolve variation across different source geometries or Wilson coefficients.
6. **Self-adjointness mismatch addressed:** a generally non-self-adjoint overlap D is not silently substituted into a self-adjoint smooth spectral-action theorem. S122 constructs and proves a distinct auxiliary self-adjoint spectral object, preserving the original operator and action and requiring separate physical adoption for any revised action.
7. **No common-family-space forcing:** existing sector-associated objects remain usable without repeating the obstructed common-B identification. Physical eligibility, equal ranks, both U comparisons, source Yukawa gluing and a family-three theorem are still required.

## Six-packet accounting and unchanged gates

| Packet | New actual mathematical contribution | Physical source dependency not supplied |
|---|---|---|
| A geometry/carrier | Uses the existing native full finite source, with all coefficient labels retained | Terminal physical geometry, spin/internal placement, signature and source realization |
| B overlap/domain | Full source-parented certified rational overlap, nonlocal blocks, strict zero-stratum rejection, derived finite grading and index | Source-selected simplicial Wilson coefficients/links/weights, general nonrational sign realization, physical boundary/operator domain and continuum relation |
| C off-shell fields | All existing finite coefficient fields retained; zero modes separately computed, never made the field space | Complete physical gauge/scalar/auxiliary/neutral/boundary configuration functor |
| D J/pairing | Same represented M/G/alpha used in actual B and odd Hessian; full nonunitary coordinate variance proved | Physical J/measure/duality, spin factorization, Grassmann/Pfaffian and boundary normalization |
| E global | Invertible local coordinate naturality and composition, not identity-filled global arrows | Physical bundles/group quotient, cocycles/holonomy, global domain/Green form and global anomalies |
| F source/P7 | No invented arrow or P7 re-covering; old obstruction retained | Authorized physical source-to-P7 or independently justified revised-source comparison |

Separately unchanged: P7 `UNREPAIRED 15:0 / DNT`; AD150 at fixed (A,J), n>0, `12n <= rank_C(L+R-LR) <= 24n < 32n`; native AD229 induction unproved (no E8 import); completed-S-only equipment elimination unproved. AD81/85/92–97/150/219–237 retain their recorded scopes and unanswered clauses; AD238 remains unused. No new author decision is fabricated.

Physical family multiplicity, complete scalar/Higgs selection, actual source coefficient image of Yukawas, physical chirality/mirror removal, Lorentz/global consistency and complete S or S[E] remain unresolved. No two complete admissible CCDR physical completions with incompatible SM outputs have been constructed, so this is not a physical underdetermination theorem.
