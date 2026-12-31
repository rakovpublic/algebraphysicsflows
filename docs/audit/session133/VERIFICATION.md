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
