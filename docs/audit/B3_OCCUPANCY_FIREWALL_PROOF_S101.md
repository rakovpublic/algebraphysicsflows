# B3 occupancy,selection and saturation boundary

## Domain and production change

This packet extends the existing S100Results occupancy/source-frame/selection types and existing EventResults scalar/directional saturation types. SpectralFlag remains a distinct type. No duplicate tensor,linear algebra,spectral or saturation engine was introduced. Supplied matrices are declared/comparator data,not source-native physical fields. q_sat is rejected in every occupancy/selection branch,including absent inputs; scalar regional saturation cannot carry directional rank. A missing directional-saturation result cannot carry q_sat or claim an exact simultaneity certificate.

SourceFrameSelectionRequest requires a supplied positive-definite spatial metric and a complete g-orthonormal frame when present;optional tensor/frame absence remains distinct. Malformed supplied frames are rejected even if the tensor is absent. The new ninth NativeLocalDynamics operation,source-frame-selection,reuses OccupancySelectionTheory.sourceFrame and the existing SourceFrameSelectionResult carrier through Algebra→registration→MathTool→typed flow. Existing legacy vector/box paths continue to use the same evaluator. Actual result predicates now recompute source-frame quantities from raw g,U,frame data instead of trusting success flags.

## Exact frame theorem

Let g be positive definite,U symmetric,and F the matrix with a complete g-orthonormal frame as rows. F*g*F^T=I. Set M=g^-1*U and v_a=F[a,:]. The directional contents are d_a=v_a^T*U*v_a. Each d_a is at least lambda_min(M). Equality holds precisely when v_a belongs to the full minimum eigenspace. A non-eigenframe may contain one such axis:attainment does not make the whole frame an eigenframe.

The existing SymmetricTensorSelection.eigenframe checks that F*U*F^T is diagonal. In a complete g-orthonormal frame this is equivalent to U*v_a=d_a*g*v_a for every a. The first new test incorrectly expected this existing routine to fail under a sheared metric. That mistaken expectation was preserved as an actual failure,corrected,and the already-correct existing evaluator retained. There was no underlying generalized-eigenframe algorithm bug to claim fixed.

For a complete eigenframe,the axes attaining the minimum span the full minimum eigenspace,so q_frame=q_sel. Outside that hypothesis,equal numeric counts do not identify their meanings. Continuous minimization over all unit directions is separate from the source's discrete adapted-frame rule. A tied eigenspace never chooses a preferred axis/vector by default.

The five classifications are returned by actual typed result methods:FRAME_AXIS_SELECTION,CONTINUOUS_SPECTRAL_SELECTION,EIGENFRAME_CASE,FRAME_DATA_ABSENT,UNDERDETERMINED. Tensor absence is not frame absence;neither is a malformed positive-data instance. No source eigenframe or continuous-extension adoption is inferred.

## Kernel/support theorem

For a positive-volume rectangular piece with extents l_i>0,the declared uniform-piece moment has weights l_i²/sum_j(l_j²). Its denominator is strictly positive,its weights are nonnegative,and their sum is1. The declared even-isotropic kernel has weights1/n and the same trace normalization,but does not generally share the extent-dependent scale law. Evenness alone is insufficient for the latter. Zero-volume pieces are excluded before any normalizer is used;the excluded index set is explicit. The source-faithful unspecified window returns tensor absence,not an isotropic or uniform substitute.

For either computable declared kernel,U=sum rho_p*vol_p*Mhat_p. Thus tr(U)=sum rho_p*vol_p=S_total. A signed density may make U indefinite or give zero trace;neither is normalized to unit content or used to infer directional saturation. The statement is conditional on the declared finite piece model,not a derivation of the source's unspecified window.

## Nonuniform and capacity witnesses

For L=(1,2,3),a content piece with extents(1,1/10,3) and density10 has content3. Under the declared piece-moment kernel,U=diag(300,3,2700)/1001. The least-occupancy axis is1,while the shortest region axis is0. Region boundary area is22. Deleting axis0 leaves residual volume6 and phi=6/11;deleting axis1 leaves volume3 and phi=3/11. Actual registered occupancy/product-region operations reproduce these fractions. The independent checker recomputes them from raw rational inputs.

## Source/case search scope

The source audit independently parses all865+852=1717 body-descendant paragraphs of the two provided Word documents,including equation text. A documented occupancy/directional-weight search yields17 hits;7 explicitly added contextual paragraphs give24 reviewed records. Heading-only and unrelated reducing-volume hits are marked non-selection records. Complete source/XML/text hashes and all6 actual central production call sites are retained in V2_B3_SOURCE_CLASSIFICATION.json.

Formal adapted axes in CCDR paragraphs117,123–125 and the corresponding Synthesis rule are discrete source-frame selection,not an adopted eigenframe. Formal symbols are not supplied numerical frames/tensors. Scalar-trigger/qualitative first-saturation wording provides no source-defined chi_a/q_sat. OP19 remains a conditional self-extent premise;its text does not make shortest-axis code a source occupancy solver. This audit covers those complete document texts and the stated search/context,not external linked sources,other versions,figures-only assertions or every historical repository object.

## Actual verification and limits

The corrected changed-class Maven cohort executes43 methods(17 B3,19 local transition/reset,7 predicate controls),all PASS with0 failures/errors/skips at production tree13358fe53ac8008d23652289a98373cb1722be60. The first43-method attempt had1failure/1error and is preserved,not counted as success. Independent Fraction checks pass245 assertions on19 actual registered-operation observations,including6 deliberate checker-falsification controls;these controls are not production PIT mutants. Source classification reproduces17 hits/24 reviewed records;runtime coverage now has5066 operations,5629 concepts,232 domains and9 proposals.

The new absent-law transition control uses consistently rebound input/output identity data and then falsifies well-posedness/invariance flags;the metric control checks both sphere and projective-space dimensions. Neither is retrospectively credited as a PIT kill. A fresh single258-method Maven suite subsequently passed with0 failures/errors/skips;its exact source/test input manifest is V2_B3_ACCEPTED_INPUTS.json. Fresh independent results are B3 245/245,spectral255/255,algebraic247/247,polynomial362/362,legacy reset207/207 and pure scoped97/97. The spectral checker first failed254/255 because its rational-only branch expected an extension absence for an already implemented symbolic quadratic result. That failed record is preserved in commit9e768ad6. The corrected checker does not accept the success status alone:it invokes the existing independent algebraic certificate verifier and requires a matching raw g,U,cut,operation,provenance,canonical payload,status,multiplicity and selected rank. Six functional bridge controls pass,including rejection of missing proof,wrong multiplicity/cut,a rehashed altered payload and an invalid projector certificate. These are checker controls,not production PIT mutants;no spectral solver or Java production/test source was changed for this correction.

Fresh wider regression/mutation outcomes remain separate evidence records;the old240 aggregate/196-of198 mutation checkpoint is historical after the B3 production edits. An environment-disconnected regression attempt had no completed batch and is preserved as interrupted,not failed mathematics or PASS. No source-native arrow,complete170 acceptance or FINAL release follows from this packet.
