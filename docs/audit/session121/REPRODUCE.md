# Reproducing Session121

## Requirements

The recorded execution used Temurin 17.0.21.1+2, Maven 3.9.11 and Python 3. Maven compiled the unchanged module's Java 8 source/target setting with Java 17; this is not Java 8 runtime certification. Module coordinates remain `com.rakovpublic:groupimp:1.0-SNAPSHOT`.

Use the tracked project root (the folder containing `groupimp/` and `tools/`). Put Java and Maven on PATH and set JAVA_HOME normally. The verifier uses Maven offline, so the module dependencies and standard Maven plugins must already be cached. In the execution environment that cache was `/tmp/ccdr-java-toolchain/m2`; a new environment must populate its own Maven cache first. No additional Python packages are needed for the independent reconstruction.

## Focused production flow and exact reconstruction

Choose new empty evidence/build locations:

```bash
python3 tools/session121/verify121.py \
  --build /tmp/session121-build \
  --evidence /tmp/session121-focused
```

For an explicit cached Maven repository add `--m2 /path/to/m2`; for a specific Maven executable add `--maven /path/to/mvn`. The runner records exact commands, file bindings and exit codes; it refuses to overwrite an existing epoch. It runs the actual registered operations through `Session105TypedGraph.transfer`, not a standalone demonstration engine. Every mathematical output is calculated from the supplied finite matrices and polynomial coefficients, not an SM comparison table.

The broader existing owner-chain regression is:

```bash
python3 tools/session121/verify121.py \
  --build /tmp/session121-chain-build \
  --evidence /tmp/session121-chain \
  --tests 'Session115*Test,Session116*Test,Session117*Test,Session118*Test,Session119*Test,Session120*Test,Session121*Test'
```

The runner supplies the inherited export-location properties needed by those tests. These are file-output destinations, not mathematical inputs. The independent step reconstructs the new Session121 outputs. Original Session120 independent scripts are also retained unchanged under `tools/session120/`; their historical input manifests bind the original predecessor state and must not be misrepresented as whole-source manifests of this extended repository.

## Inspectable outputs

- `exports/S121_ACTION_SYMMETRIES.json`: actual supplied D/M/G/X/I/R/K/V, complete computed real equation matrices, maximal bases, brackets, center/derived data, trace forms and graded anomaly tensors.
- `independent.json`: fresh independent exact reconstruction counts and comparison to those computed outputs.
- `receipt.json`: commands, changed-input hashes, return codes and timing.
- `maven.log` / `independent.log`: execution diagnostics. These are runtime evidence, not source files or a substitute for executing the code.

The independent Python driver consumes the native finite I/R and supplied equipped action as inputs. It does not independently recover physical CCDR geometry or promote equipment to physical source data. Its reusable Python arithmetic primitives come from the old standalone S120 verifier, not Java.

## Regression repair and limits

The shared exact operation inventory in `Session113GraphAssertions` now explicitly includes all four Session120 operations and both Session121 operations. The equality assertion was retained: no obsolete key, failed generator, arrow or compatibility condition was removed. The new test also calls this inventory assertion, so focused verification covers future inventory drift.

An initial broad owner-chain run exposed that inventory discrepancy. The execution deliverables retain the failed epoch separately from its repaired successor. A stopped unfiltered whole-module attempt is not a full-suite pass. See the external Session121 execution report/verification JSON for actual run counts, failures and limitations.

Physical terminal status remains `UNRESOLVED_ACTUAL_SOURCE[...]` as detailed in `DERIVATION.md` and `SOURCE_RECOVERY.md`. No anomaly-zero result, compact-type certificate, symmetry dimension or action quotient in these finite controls is a claim of physical families, a unique Higgs, complete physical gauging, global consistency or a derived Standard Model.
