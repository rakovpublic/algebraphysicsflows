# S111 normalization erratum — preserved first failed epoch

**Continuation note:** the user's subsequent request authorizes a NEW validation cycle. The expected array and target-proof display have now been corrected in that continuation, before C0. The paragraphs below describe the preserved first H0/H1 epoch, not the new C0 status. The original source ZIP and five records remain under the output folder's `first-delivery/`; Git retains their exact code/proof bytes.

The H1 production result and the independent exact recomputation give, in the **ordered S94 Cartan basis**,

\[
Z_{\rm par}=4h_1+7h_2+9h_3+14h_4+12h_5+10h_6+8h_7+4h_8.
\]

This vector satisfies `[Z_par,e_r]=q(r)e_r` for **all 240 actual roots**, with the unchanged actual S106 integer grading `q(r)=r[5]+r[6]+r[7]` on doubled Euclidean coordinates. It is derived in production, not installed as a preferred constant.

The vector printed in §2 of the **frozen pre-gate** `TARGET_GRADE_PROOF.md`, and hardcoded in `Session111TargetGradesTest.exactCenterAndDistinctCentralizers`, is **half** this vector and is wrong for S106's grade. That hardcoded expected value came from an incorrect conversion of the doubled-coordinate cocharacter in isolated discovery. It was not used by the production solver. As an exact separating check, for the actual first S94 simple root alpha1, q(alpha1)=-1: the correct vector acts by -1, while the pre-gate vector acts by -1/2.

Consequently the Java H1 gate is **FAILED**: six methods ran, five passed, one failed at the first array entry (expected2, actual4). The remaining assertions later in that failed method did not execute. The independent gate **PASS** separately confirms the actual center, full grade table, all target Hom spaces, opposite-grade pairing, centralizers and mixed external inclusion formulas.

The one grouped repair was already consumed by the H0 matrix-vector API errors. No further production/test/control repair or Maven/independent rerun was performed. The known-bad expected array and frozen proof are deliberately preserved as the actual failed epoch, not silently fixed after testing. The final report uses only the correct vector above. A future authorized focused continuation should correct that array and the frozen-proof presentation before a fresh gate; this delivery is not a green Java release.

The formulas H=Z_par/3 and `A_t(H)=H+(4t/3)e_r` use the **correct derived** Z_par. All exported production mixed-action checks used that correct vector. No tensor was renormalized to conceal a failed source/target bracket equation. This erratum does not close the separately blocked native Jordan/TKK comparison, nor any SM premise.
