# Prospective v2 Q/A3/fermionic mutation timeout retry

This record is written after the first actual bounded Q/fermion PIT profile and before any changed-timeout retry. It does not backdate its resource policy or convert timeouts into kills.

Observed first profile:55 generated;37 KILLED,13 TIMED_OUT,4 SURVIVED,1 NO_COVERAGE, plugin exit0 with thresholds0. A timed-out minion is not an assertion kill. Lazy cached Q/history construction means a test fast in the coverage batch can require substantial cold setup in an isolated mutation minion; that is a hypothesis to test, not an established explanation for every timeout.

If the current serial core PIT profile finishes, retry the same seven-class/max10-per-class Q/fermion profile with timeoutConstant120000ms (previously20000), timeoutFactor2.0 unchanged, serial worker and Maven/minion1GiB unchanged. No field/algebraic cap, production predicate, test source or physical premise changes. Preserve both raw status lists, actual commands/log hashes, production source hashes and individual indexes/blocks. Reconcile identical mutant identities rather than summing retests as new mutants. Survived/uncovered/remaining timeouts and missing all-area/release acceptance remain explicit. If the budget is exhausted, record incomplete, not scientific obstruction.
