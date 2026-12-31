# SESSION 133 Verification Records

## T15865: Ordinary vs. Lattice Chirality
- **JUnit Test**: `mathematics.jordan.Session133OrdinaryLatticeChiralityTest`
  - Tests run: 3, Failures: 0, Errors: 0
  - Duration: 3.8s
  - Tested: `zeroModeCoincidenceAndOffDiagonality`, `chiralityLeakageAndIntertwiner`, `typedGraphReachabilityAndRejections`
- **Independent Verifier**: `tools/verify_session133_ordinary_lattice_chirality.py`
  - Execution result: PASS
  - Output artifact: `T15865_EXACT.json`
  - Verified cases: 12 exact rational Ginsparg-Wilson configurations with zero-mode and leakage properties checked.

## T15866: Degenerate Occupancy Transverse Splitting
- **JUnit Test**: `mathematics.topology.Session133OccupancyTransverseSplittingTest`
  - Tests run: 2, Failures: 0, Errors: 0
  - Duration: 1.9s
  - Tested: `exactTransversalSplittingAndSymmetryReversal`, `typedGraphReachabilityAndDefensiveCopies`
- **Independent Verifier**: `tools/verify_session133_transverse_splitting.py`
  - Execution result: PASS
  - Output artifact: `T15866_EXACT.json`
  - Verified cases: 50 exact rational grid configurations across dimensions, verified positive derivative $\Delta'(0) = \frac{2 L_0 V(0)}{S(0)}$, transverse crossing, anti-symmetric selection reversal, and admission tie obstruction.

## T15867: Zero-Mode Preservation and Non-Zero Mode Chiral Pairing
- **JUnit Test**: `mathematics.jordan.Session133GinspargWilsonSpectralPairingTest`
  - Tests run: 3, Failures: 0, Errors: 0
  - Duration: 3.5s
  - Tested: `zeroModePreservationAndNonZeroModePairing`, `controlledZeroModesAndIndexScan`, `typedGraphReachabilityAndRejections`
- **Independent Verifier**: `tools/verify_session133_spectral_pairing.py`
  - Execution result: PASS
  - Output artifact: `T15867_EXACT.json`
  - Verified cases: 12 certified overlap instances across various dimensions, zero-mode dimensions (0, 2, 4, 8), and indices (0, 2, 4, 8), verifying exact zero-mode agreement, intertwiner $D \hat{\gamma} + \gamma D = 0$, and non-zero trace cancellation.

## T15868: Locality Bounds and Invariant Component Preservation
- **JUnit Test**: `mathematics.jordan.Session133OverlapLocalityBoundTest`
  - Tests run: 2, Failures: 0, Errors: 0
  - Duration: 3.5s
  - Tested: `exactLocalityBoundsAndComponentPreservation`, `typedGraphReachabilityAndRejections`
- **Independent Verifier**: `tools/verify_session133_overlap_locality.py`
  - Execution result: PASS
  - Output artifact: `T15868_EXACT.json`
  - Verified cases: 12 certified overlap instances, verified sign involution, exact component preservation (zero cross-component leakage), and Nielsen-Ninomiya evasion.

## T15869: Boundary Overlap Modifications and Defect Localization
- **JUnit Test**: `mathematics.jordan.Session133BoundaryOverlapModificationTest`
  - Tests run: 2, Failures: 0, Errors: 0
  - Duration: 4.2s
  - Tested: `exactBoundaryDefectAndInteriorVanishing`, `twoVertexPartitionAndRejections`
- **Independent Verifier**: `tools/verify_session133_boundary_overlap.py`
  - Execution result: PASS
  - Output artifact: `T15869_EXACT.json`
  - Verified cases: 12 certified overlap instances, verified $\Delta_{\partial} = a D_{\Omega, \Omega^c} \gamma_{\Omega^c} D_{\Omega^c, \Omega}$ and vanishing on interior vertices.

## T15870: Bulk vs Folded Overlap Laws
- **JUnit Test**: `mathematics.jordan.Session133BulkFoldedOverlapComparisonTest`
  - Tests run: 2, Failures: 0, Errors: 0
  - Duration: 3.6s
  - Tested: `exactBulkFoldedIsomorphismAndTrace`, `typedGraphReachabilityAndRejections`
- **Independent Verifier**: `tools/verify_session133_bulk_folded.py`
  - Execution result: PASS
  - Output artifact: `T15870_EXACT.json`
  - Verified cases: 12 certified overlap instances, verified unitary folding equivalence, folded Ginsparg-Wilson relation, and trace invariance.

## T15871: Parameter-Chamber Index Invariance
- **JUnit Test**: `mathematics.jordan.Session133ParameterChamberIndexInvarianceTest`
  - Tests run: 2, Failures: 0, Errors: 0
  - Duration: 4.2s
  - Tested: `exactParameterChamberIndexInvariance`, `typedGraphReachabilityAndRejections`
- **Independent Verifier**: `tools/verify_session133_parameter_chamber.py`
  - Execution result: PASS
  - Output artifact: `T15871_EXACT.json`
  - Verified cases: 12 certified overlap instances, verified $G$-self-adjoint involution, strictly positive spectral gap lower bounds, and trace index matching.
