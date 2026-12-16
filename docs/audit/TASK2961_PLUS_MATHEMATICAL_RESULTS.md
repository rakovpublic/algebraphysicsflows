# TASK2961+ mathematical results (Session 70)

All statements are exact unless marked NUMERICAL. Operations are in the native catalogue (4131 operations, 144 builders).

## Block B — P1 measure and M-2 (finite)

1. **Coupling dictionary (T2976).** With y = e^(kappa0/2+3Delta), z = e^-(kappa4+Delta), u = e^-kappa4 the stacked layered weight is W = (zu)^-20 Q (I + u^-3 A) Q, Q = diag(x^n0), x = y z^3 u^3 = e^(kappa0/2 - 6 kappa4). Checked exactly on 16/35/104/449 closed configurations (m <= 4, T = 4).
2. **Independence (T2977).** inertia(W) = inertia(I + u^-3 A) (Sylvester); the Jacobian of (ln u, ln x) in (kappa0, kappa4) is 1/2. Positivity is a condition on kappa4, convergence a condition on x.
3. **M-2 finite compatibility (T2978).** u_m = 1.1 q_m, x = 1/4, with certified q_m = 0.346682, 0.555911, 0.8466, 1.228157, 1.626002 (m = 1..5). NUMERICAL: u*(6) = 1.966898, u*(7) = 2.214534 (lambda_max(A_7) = 10.86043).
4. **F70-1 (T2979).** S67 J1 (kappa4 < -ln u*(m)) is correct; the S68 restatement "convergence needs kappa4 > ln mu" (T2649) is falsified.
5. **Entropy window (T2981-T2982).** Per-n0 classes 1,1,1,3,7,30,131,795 bounded by slot trees 1,5,30,200,1425,10626,81900,647280; caterpillar lower bound mu >= 10000/5189; mu in [1.927, 256/27].
6. **Sector parity (T2983).** S A S = -A, support graph connected (m <= 6): no diagonal symmetry quotient removes the negative mode (NO_GO_SCOPED).
7. **Delta (T2984).** Delta acts by congruence; cannot change inertia (NO_GO_SCOPED).
8. **Correlation length (T2985, NUMERICAL).** xi = 0.3607 at x = 1/4 for m = 4, 5, 6; <n0> = 5.00.

## Block C/D

- Product KO = 2 mod 8, signs (-,+,-) (T3012, PARTIALLY_PROVEN). Uniform commutant flux is anomalous for every non-zero multiple of F (T3026, NO_GO_SCOPED). Other C/D tasks not executed.

## Block E — shared exceptional algebra

- Cartan of so(10)+u(1): 40 roots, D5; W highest weight [1,0,0,0,0] (S+). Centre Z4; K0 = (Spin(10) x U(1))/Z4 (T3041-T3043). Faithful SM kernel Z6 from the weight lattice (T3044).
- 6-dim colinear subtriple = M_{3,2}(C) by classification (T3045-T3046).
- Albert 27 = 16_1 + 10_-2 + 1_4 (e6-traceless); Peirce-0 10 = (1,2)_-1/2 + (3,1)_-1/3 + (3bar,1)_1/3 + (1,2)_1/2 (T3047, T3050).
- Native kappa commutes with a 9-dim subalgebra of g'' only: real doublet count UNDERDETERMINED (T3048); Hom_g''(A0,A0) = 4, Hom_L = 1: doublet-triplet splitting OPEN (T3049).
- W chiral (Hom_g''(W, W*) = 1) and anomaly-free (T3051-T3052). Structure-group identities 0 failures (T3053).
- Invariant W x W x A0 trilinears: g'' 9, so(10) 1, k 0 (T3059-T3060). Frame Peirce-1/2 spaces span 24, overlaps 8: no three copies (T3058).

## Blocks F-H — P7, P8, P9

- P7: link transport U_s exact on all 14 edges of [3,2]; holonomy covariance and trace invariance; kappa = time reversal; transported refinement 0 defects (S69 midpoint 16); asynchronous rule order-independent; selector minimisers S3-invariant (3 at beta = -1, 108 at beta = +1 of 729).
- P8: per-link transport exact; summed operator at >= 2 past links fails (6 defects); interval restriction a morphism, averaging not (64); Green operator neither homomorphism nor derivation; BD selector degenerate (6 / 12 / 27 minimisers).
- P9: U_e f = tau e, CFS Lagrangian tau^2/2, F4-invariant; EL residual 0; minimisers N = 3 (0) and N = 4 (2/27) attain the bound; frames F4-conjugate; unit not fixed (G2).
