# Session 69 mathematical results (T2791–T2960)

All values are exact (rational / Gaussian-rational arithmetic) and reproduced by the registered operations listed; certificate rows begin with their task number. Algebraic facts are separated from causal hypotheses; no physical conclusion is drawn.

## 1. Conventions
- **Field and dimensions.** Base field Q(i). Structure tensors are rational Q-forms, so complex dimensions equal ranks over Q; realified dimensions are twice that.
- **Pair.** Signed products {x,y,z}_s : V_s x V_-s x V_s -> V_s, with delta(x,y) = (D(x,y), -D(y,x)).
- **Identity.** The checked identity is {a,b,{c,d,e}} - {c,d,{a,b,e}} = {{a,b,c},d,e} - {c,{b,a,d},e} on every basis 5-tuple, per sign. By multilinearity a basis certificate is complete.
- **Involution.** kappa_s(x) = K_s conj(x) is an antilinear exchange.
- **Hermitian triple.** On W = V-: [x,y,z] = {x, kappa y, z}_-. Then Q_x(y) = M conj(y) and <x|y> = Tr D(x,y) = x^T G conj(y).
- **Hermitian identity.** The triple identity on W follows from the pair identity and kappa compatibility. Substitute b -> kappa b and d -> kappa d in the V- identity, then use kappa{b,a,d}_- = {kappa b, kappa a, kappa d}_+.
- **Peirce projectors.** P1 = Q_e^2, P1/2 = 2(D(e,e) - Q_e^2), P0 = 1 - 2D(e,e) + Q_e^2.
- **Bi-Cayley products.** On V+ = M_{1,2}(O_C) and V- = M_{2,1}(O_C) the products are 1/2((x y) z + (z y) x). Here x y is the O_C-valued row-column product, and only pairwise products are used. The literal reading x(yz), with yz a 2x2 octonion matrix, is FALSIFIED.

## 2. Exact certificates
| Object | Result | Op / row |
|---|---|---|
| Matrix control M_{2,3} | outer 432; identity 7776/sign, 0 failures; inn 12; kappa ok; trace form positive; TKK 24 (Jacobi 2024/0), compact (10,14) | ejp-pair-certificate [1,2,3], ejp-tkk-certificate |
| Bi-Cayley pair | dims 16/16; outer 8192; identity 1,048,576/sign, 0 failures; inn 46; kappa involutive, 0 defects; positive on 32 | ejp-pair-certificate [3] |
| Literal bi-Cayley reading | failures 100,800 (V+), 245,952 (V-, witness (-1,0,1,0,2,12)); kappa defects 1344; not positive | ejp-pair-certificate [4] |
| Albert pair h3(O_C) | dims 27/27; outer 39,366; identity 14,348,907/sign, 0 failures; inn 79; positive on 54 | ejp-pair-certificate [2] |
| Albert literal display (51b) | 10,206 basis triples, 1512 non-Hermitian (witness (4,5,15)), 0 differ when Hermitian | ejp-literal-formula-audit |
| Albert Peirce E00 | complex 1/16/10, projector and rule defects 0, minimal; real L_e: 10/16/1, minimal polynomial t(t-1/2)(t-1) | ejp-peirce-certificate [2,0], ejp-albert-rank-certificate |
| Albert rank | frame E00,E11,E22 orthogonal minimal, P0(sum) = 0: rank 3; cubic identity on 3654 triples, 0 failures, degree 3; Peirce-0 corner closed (55 pairs), degree 2: rank 2 | ejp-frame-certificate [2], ejp-albert-rank-certificate |
| Bi-Cayley -> Albert | homomorphism on 2176 basis triples, 0 defects; image = W_1/2(E22) (16/16); E22 Peirce 1/16/10 | ejp-bicayley-embedding-certificate |
| Nested flag | 27 -> 16 -> 10 -> 6 (complex) | ejp-nested-peirce-flag |
| Bi-Cayley tripotents | (u,0), (0,u), (u*,0), (0,u*), u = (1+i e1)/2: Peirce 1/10/5, minimal; (1,0): 8/8/0; frame (u,0),(u*,0): rank 2; (u,0),(0,u) colinear | ejp-peirce-certificate [3,k], ejp-frame-certificate [3] |
| inn(bi-Cayley) | 46; Jacobi 15,180/0; centre 1; derived 45; Killing 45; rank <= 5: D5 only; compact (36,10): so(10)+u(1) | ejp-inner-structure-certificate [3] |
| so(10) on W | traceless part 45, D5; g'' inside so(10) (12/12); W irreducible (6/6 sectors connected); D5 has 2 irreps of dim 16 and only the 10 in dims 2..13 | ejp-so10-spinor-certificate |
| Real-form chain | k: real 46 = complex rank 46, skew-Hermitian, compact, orbit tangent 21; g' 25; g'' 12 (derived 11 = 8 + 3, centre 1); 6 sectors with exact U(1) ratios -1/2, 1/3, -2/3, 1/6, 1, 0; sector data (t, d, 6Y) = (0,1,-3), (2,0,2), (2,0,-4), (1,1,1), (0,0,6), (0,0,0); kernel order 6, cyclic | ejp-standard-model-chain |
| TKK(bi-Cayley) | 78 = 16+46+16; Jacobi 76,076/0; Killing 78; rank <= 6: {B6, C6, E6} -> E6 by the D5 16-dim discriminator; compact (52,26) | ejp-tkk-certificate [3] |
| f4 | [L_a, L_b] span 52, derivation defects 0, mod-p upper bound 52; Killing 52; rank <= 4: F4 only; D(1) = 0, trace preserved | ejp-f4-certificate |
| inn(Albert) = str | 79; Jacobi 79,079/0; centre 1; derived 78; rank <= 6: {B6, C6, E6} -> E6 (27-dim irreducible, commutant 1; B6, C6 have no 27-dim irreps); compact (52,27) | ejp-inner-structure-certificate [2], ejp-e6-discriminator |
| TKK(Albert) | 133 = 27+79+27; Jacobi 383,306/0; Killing 133; rank <= 7: E7 only; compact (79,54) | ejp-tkk-certificate [2] |

## 3. Scope statements
- **Lie identifications** (so(10)+u(1), f4, e6, e7) hold at the Lie-algebra level. They use a nondegenerate Killing form, an ad-nullity rank bound, enumeration of all semisimple types of that dimension and rank from the native root system, and discriminators. No global group is identified. The Z4 quotient is BLOCKED (T2880, T2881). Z6 is CONDITIONAL on the primitive integer charge lattice (T2889).
- **Representation content.** The six sectors match one Standard Model generation plus a singlet. This is a representation-theory check only.
- **Rank 3 -> 2** is a Jordan-rank statement. No map from a spatial carrier exists: P7, P8 and P9 all give UNDERDETERMINED.
- **Three families.** The three diagonal tripotents are not distinguished by any computed invariant (T2894 NO_GO_SCOPED). Three equivalent tripotents do not give three families.
