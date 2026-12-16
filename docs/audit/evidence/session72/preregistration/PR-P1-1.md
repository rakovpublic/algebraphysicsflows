# PR-P1-1 — P1 spectral action: sign of the Higgs mass term mu^2 and of the quartic lambda

- **Functional.** Spectral action Tr f(D_A / Lambda) Higgs part (Chamseddine-Connes-Marcolli normalisation up to 1/pi^2):
  V = (e f0 - 2 a f2 Lambda^2) |H|^2 + (b f0 / 2) |H|^4, with a = Tr Y^dag Y, e = Tr Y^dag Y M M^dag, b = Tr (Y^dag Y)^2 (all > 0).
- **Carrier.** P1 product spectral triple C(V) x A_F with the finite Dirac operator carrying Yukawa data (Yukawa entries are external on P1).
- **Coefficient provenance.** Moments f0 = f(0), f2 = int f, f4 = int u f of an arbitrary cutoff f >= 0, non-increasing: signs native (positive), magnitudes free;
  a, e, b positive (traces of positive operators), magnitudes free; Lambda > 0 free.
- **Tie-break.** None. Verdict NATIVE only if the sign of mu^2 (resp. lambda) is fixed for every admissible magnitude; otherwise UNDERDETERMINED with the exact boundary.
- **Computation.** `CCDRFinitePath.spectral-moments-72` with input [1, 1, 1] (rows 3325-3326).
- **Compliance note.** Registered after exploratory development probes of the same operation were run in this session (disclosed); unchanged since.
