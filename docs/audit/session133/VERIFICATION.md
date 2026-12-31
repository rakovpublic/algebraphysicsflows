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
