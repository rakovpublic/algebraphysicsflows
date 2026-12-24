# Maven chunks S97 (T7711)

mvn -o test (offline, module root groupimp, one JVM at a time, -Xmx5g); CI_NOT_RUN.

| Chunk | Tests | Failures | Errors | Skipped | Seconds | Exit | groupimp/src tree | Test classes |
|---|---|---|---|---|---|---|---|---|
| focused | 12 | 0 | 0 | 0 | 305 | 0 | fdfab66f062f | Session97AdapterHashTest, ConcreteAlgebrasTest, Session97CriticalDerivationTest |
| s96 | 9 | 0 | 0 | 0 | 253 | 0 | fdfab66f062f | Session96CriticalDerivationTest |
| s95 | 9 | 0 | 0 | 0 | 276 | 0 | cc2826e21691 | Session95CriticalDerivationTest |
| s94 | 9 | 0 | 0 | 0 | 1120 | 0 | cc2826e21691 | Session94CriticalDerivationTest |
| s88_93 | 42 | 0 | 0 | 0 | 297 | 0 | cc2826e21691 | Session88CriticalDerivationTest, Session89CriticalDerivationTest, Session90CriticalDerivationTest, Session91CriticalDerivationTest, Session92CriticalDerivationTest, Session93CriticalDerivationTest |
| s80_86 | 57 | 0 | 0 | 0 | 403 | 0 | cc2826e21691 | Session80CriticalDerivationTest, Session81CriticalDerivationTest, Session82CriticalDerivationTest, Session83CriticalDerivationTest, Session84CriticalDerivationTest, Session85CriticalDerivationTest, Session86CriticalDerivationTest |
| s70_79 | 69 | 0 | 0 | 0 | 242 | 0 | cc2826e21691 | Session70CriticalDerivationTest, Session71CriticalDerivationTest, Session72CriticalDerivationTest, Session73CriticalDerivationTest, Session74CriticalDerivationTest, Session75CriticalDerivationTest, Session76CriticalDerivationTest, Session77CriticalDerivationTest, Session78CriticalDerivationTest, Session79CriticalDerivationTest |

Two src trees: the S97-FLOW tree (focused, s96) and the WIP 4 tree of refs/heads/session97-wip (other chunks). They differ in 21 files, all Session 97 classes, the Session 97 test, the Session 97 typed-graph resource and one javadoc line in CCDRBoxFoldGeometry (`git diff 5196969d S97-FLOW -- groupimp/src`); no test class of chunks s95..s70_79 calls an S97 operation.
