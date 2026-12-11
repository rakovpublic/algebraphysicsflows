# Withdrawn: 128-dimensional Two-Tier operator-algebra search

Date: 2026-12-05

`TwoTierOperatorAlgebraSearchTest` was added to the test tree but did not
compile and was withdrawn from the build rather than repaired. It attempted a
dense exact rational linear system of size `131072 x 16384` (the full
128-dimensional operator space against the Tier-1 constraints), which is far
beyond the bounded linear-algebra budget and was not a viable exact test.

The original files are preserved, outside the Maven source/test roots, at:

- `C:\Users\dmytr\AppData\Local\Temp\opencode\ccdr_withdrawn\TwoTierOperatorAlgebraSearchTest.java`
- `C:\Users\dmytr\AppData\Local\Temp\opencode\ccdr_withdrawn\TwoTierOperatorAlgebraSearchTest.java.full`
- `C:\Users\dmytr\AppData\Local\Temp\opencode\ccdr_withdrawn\TwoTierOperatorAlgebraSearchTest.java.tmp`

A copy of the primary file is kept here as `TwoTierOperatorAlgebraSearchTest.java.txt`
for provenance. The tracked source-tree files were deleted. This withdrawal is
recorded as `WITHDRAWN` (not `FALSIFIED`): the search was never executed, so it
produced no mathematical evidence either way.
