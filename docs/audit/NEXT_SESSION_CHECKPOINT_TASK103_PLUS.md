# Next-session checkpoint after Tasks103–107

Resume at **Task108**. Input HEAD `447e285a9dbb9e91296d47f46fada13703e03c59` (`ccdr-derivation-audit`); the Task103–107 work is UNCOMMITTED on local `research/task103-plus`. Read, in order: `TASK103_PLUS_MATHEMATICAL_RESULTS.md`, `TASK103_PLUS_PATHS_LAYERS_AND_GAPS.md`, `TASK103_PLUS_VERIFICATION_SUMMARY.json`.

## Established (do not rediscover)

- Involution penalty \(=\) native trace potential: \(\lVert x-x^*\rVert^2=2(\lVert x\rVert^2-\tau(x^2))\). Unit nilpotents have defect 2. Trace signatures: (1,7) on O, (64,64) on Dixon.
- O fibre: \(m(\lambda)=\min(4,4/7+4\lambda)\), exact.
- Dixon self-adjoint gap \(\le4/9\), exact witness: the nine-clique \(c=\){3,5,7,9,121,105,26,28,30} as real coordinate indices in `RationalDixonZ2.toVector()` order. Clique number 9; profile {1:1,3:165,5:1152,7:1616,9:80}. Basis-diagonal minimum \(=4/9\) (Motzkin–Straus). Global \(4/9\) is numerical only.
- Penalised Dixon curve: numerically \(2\lambda-9\lambda^2/4\) up to \(\lambda=4/9\). The minimiser is NOT in \(\mathbb C\otimes V_9\) (exact sector bound 4/9).
- Native Cl(9,0) (left and right), volume \(\pm I\), \(\mathbb R^{128}=8\times16\). Centraliser of \(R_{e_4}\) in \(\mathfrak{so}(9)\): su(3)⊕su(2)⊕u(1), \(|Y|\) ratio 3, vector-like, all states weak doublets. \(R_{e_1}\) gives 10 dimensions; \(J\) is not selected.
- O: Cl(0,7), \(\mathfrak{so}(7)\); centraliser of every \(R_{e_b}\) is su(3)⊕u(1). No su(2) on DA/O.
- Withdrawn: "the complexified spin-factor reaches the penalised curve"; "\(m^D(\lambda)=\min(2\lambda,4/9)\)".

## Highest-value next tasks

- **Task108:** an exact SDP/sum-of-squares certificate for \(Q(M)\ge4/9\) on the self-adjoint spectraplex (Conjecture 104.C), or a counterexample.
- **Task109:** the exact minimiser family of the penalised Dixon problem, with rational witnesses.
- **Task110:** a native selector for \((V_9,J)\): a functional on Clifford systems × complex structures whose minimisers are the \(R_{e_4}\)-type pairs, or proof of degeneracy.
- **Task111:** chirality. Look for a native grading commuting with \(\mathfrak z(J)\), and for SU(2)-singlet sectors (Spin(10)/Spin(11) extensions within the carrier: do 10 or 11 anticommuting elements exist with mixed signature?).
- **Task112:** the global group kernel and \(\mathbb Z_6\) test on \(\mathbb R^{128}\).
- **Task113+:** P1 CDT map of the Cl(0,7)/Cl(9) modules; the nine research directions; GFT/TGFT/tensor-network layers (untouched since Task100).

## Commands

```
source env: export JAVA_HOME=/tmp/ccdr-java-toolchain/jdk; PATH=$JAVA_HOME/bin:/tmp/ccdr-java-toolchain/maven/bin:$PATH
mvn -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify
python3 tools/test_task103_independent.py -v
python3 tools/sync_native_catalog.py --check
python3 tools/task104_numeric_evidence.py --quick   # floating evidence only
```
