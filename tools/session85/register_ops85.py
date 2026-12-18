#!/usr/bin/env python3
"""Session 85 administrative helper: (re)generate the *-85 registration file, typed flows in DAOModuleFlow and catalogue rows
from tools/session85/ops85.tsv (op name, fully-qualified static method, flow method). Administrative only; no algebra here."""
import re, sys
from pathlib import Path
ROOT = Path(__file__).resolve().parents[2]
ops = [l.split("\t") for l in (ROOT / "tools/session85/ops85.tsv").read_text().splitlines() if l.strip() and not l.startswith("#")]
reg = ROOT / "groupimp/src/main/java/algebra/concrete/CCDRFinitePathSession85Operations.java"
lines = ["package algebra.concrete;", "", "/**",
 " * Session 85 (T5511-T5680) registrations on the existing CCDRFinitePath algebra (same instance, same \"CCDRFinitePath.\" prefix).",
 " * Stream T: CCDR dimensional transition (state, trigger, selectors, eigen-multiplicity, isotropic boxes, re-trigger, successor, collapse-glue, fold link, terminal).",
 " * Block C: U85-CX, moment maps, scheme incidence, derived Tor, derived descent. Block D: highest weights, Tannaka, quiver, K-theory, spectral sequence, ISO_CARRIER, census.",
 " * Block E: bundle, holonomy, Chern-Weil / bordism (BLOCKED), derived deformation, gauge terminal. Block F: k = 4 resolution, Z/5 little Weyl group.",
 " * Block G: gate v20, STRUCT85 matrix, ledger R85, SST-85 certificate, premise classes. Rows begin with the certified task number.", " */",
 "final class CCDRFinitePathSession85Operations {", "    private CCDRFinitePathSession85Operations() {}",
 "    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {"]
for name, meth, flow in ops:
    if "|" in meth:  # Rational[] signature: method|arity|message
        m, ar, msg = meth.split("|")
        lines.append(f'        a.unary("{name}",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{m}(CCDRFinitePathAlgebra.s45Array(v,{ar},"{msg}")));')
    else:
        lines.append(f'        a.unary("{name}",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->{meth}(v));')
lines += ["    }", "}", ""]
reg.write_text("\n".join(lines))
alg = ROOT / "groupimp/src/main/java/algebra/concrete/CCDRFinitePathAlgebra.java"
t = alg.read_text()
if "CCDRFinitePathSession85Operations.register" not in t:
    t = t.replace("        CCDRFinitePathSession84Operations.register(this,math);\n", "        CCDRFinitePathSession84Operations.register(this,math);\n        CCDRFinitePathSession85Operations.register(this,math);\n")
    assert "CCDRFinitePathSession85Operations.register" in t
    alg.write_text(t)
flowf = ROOT / "groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java"
t = flowf.read_text()
t = re.sub(r"\n    // Session 85 typed flows BEGIN.*?// Session 85 typed flows END\n", "\n", t, flags=re.S)
block = ["    // Session 85 typed flows BEGIN"]
for name, meth, flow in ops:
    block.append(f"    public static IAlgebraFlow<RationalMatrix> {flow}(ConcreteMathematics m,RationalVector v) {{")
    block.append(f'        return m.flow(m.finiteVectors,Collections.singletonList(v)).performAlgebraTransfer("CCDRFinitePath.{name}");')
    block.append("    }")
block.append("    // Session 85 typed flows END")
idx = t.rstrip().rfind("}")
t = t[:idx].rstrip("\n") + "\n" + "\n".join(block) + "\n}\n"
flowf.write_text(t)
tsv = ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv"
NAMES = {n for n, _, _ in ops}
rows = [r for r in tsv.read_text().splitlines() if not (re.match(r"CCDRFinitePath\.[a-z0-9-]+-85\t", r) or r.split("\t")[0].replace("CCDRFinitePath.", "") in NAMES)]
anchor = next(i for i, r in enumerate(rows) if r.startswith("CCDRFinitePath.premise-classes-84\t"))
new = [f"CCDRFinitePath.{n}\tCCDRFinitePathAlgebra\tCCDRFinitePath.{n}\tVec(Q)\t-\tMat(Q)\tSCALAR\tPARTIAL\tITransferOperation" for n, _, _ in ops]
rows = rows[:anchor + 1] + new + rows[anchor + 1:]
tsv.write_text("\n".join(rows) + "\n")
print(f"registered {len(ops)} *-85 operations")
# coverage manifest records (copied from the struct-gate-79 record; only ids / names / scope suffix change)
import json, copy
covf = ROOT / "mathematics-coverage.json"
cov = json.loads(covf.read_text())
tmpl = next(r for r in cov["concepts"] if r["id"] == "concrete-operation.CCDRFinitePath.struct-gate-79")
cov["concepts"] = [r for r in cov["concepts"] if not (re.match(r"concrete-operation\.CCDRFinitePath\.[a-z0-9-]+-85$", r["id"]) or r["id"].replace("concrete-operation.CCDRFinitePath.", "") in NAMES)]
pos = next(i for i, r in enumerate(cov["concepts"]) if r["id"] == "concrete-operation.CCDRFinitePath.premise-classes-84")
recs = []
for n, meth, _ in ops:
    r = copy.deepcopy(tmpl); full = "CCDRFinitePath." + n
    r["id"] = "concrete-operation." + full; r["concept"] = full; r["runtime_operation_id"] = full; r["legacy_operation_name"] = full
    r["representation_scope"] = tmpl["representation_scope"].replace("CCDRFinitePath.struct-gate-79", full)
    src = "groupimp/src/main/java/" + meth.split("|")[0].rsplit(".", 1)[0].replace(".", "/") + ".java"
    if src not in r["implementation_paths"]: r["implementation_paths"] = r["implementation_paths"] + [src]
    t77 = "groupimp/src/test/java/mathematics/jordan/Session85CriticalDerivationTest.java"
    if t77 not in r["tests"]: r["tests"] = r["tests"] + [t77]
    recs.append(r)
cov["concepts"] = cov["concepts"][:pos + 1] + recs + cov["concepts"][pos + 1:]
covf.write_text(json.dumps(cov, indent=2, ensure_ascii=False) + "\n")
print(f"coverage records: {len(recs)} added, total {len(cov['concepts'])}")
# domain participation (Vec(Q) -> Mat(Q))
cov = json.loads(covf.read_text())
for d in cov["domains"]:
    if d["id"] in ("Vec(Q)", "Mat(Q)"):
        s = set(d.get("supported_operations", [])) | {"CCDRFinitePath." + n for n, _, _ in ops}
        d["supported_operations"] = sorted(s)
covf.write_text(json.dumps(cov, indent=2, ensure_ascii=False) + "\n")
