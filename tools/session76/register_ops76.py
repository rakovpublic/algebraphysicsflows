#!/usr/bin/env python3
"""Session 76 administrative helper: (re)generate the *-76 registration file, typed flows in DAOModuleFlow and catalogue rows
from tools/session76/ops76.tsv (op name, fully-qualified static method, flow method). Administrative only; no algebra here."""
import re, sys
from pathlib import Path
ROOT = Path(__file__).resolve().parents[2]
ops = [l.split("\t") for l in (ROOT / "tools/session76/ops76.tsv").read_text().splitlines() if l.strip() and not l.startswith("#")]
reg = ROOT / "groupimp/src/main/java/algebra/concrete/CCDRFinitePathSession76Operations.java"
lines = ["package algebra.concrete;", "", "/**",
 " * Session 76 (T3981-T4150) registrations on the existing CCDRFinitePath algebra (same instance, same \"CCDRFinitePath.\" prefix).",
 " * Block B: invariant algebra, kinetic form, boundedness, purity vacuum, strip vacua (PR-ACT-1), no-link portal, selector Hessian, accidental symmetry.",
 " * Block C: transporter torsors, groupoid, Wilson functionals, covariant portal (PR-DT-8b). Block D: anti-splitting (PR-REG-1), protected kernel (PR-DT-7), carriers.",
 " * Blocks E-G: Yukawa CG, group-level stabiliser, family routes (PR-FAM-76), PR-P9-N8. Block H: typed graph v11 and STRUCT76 gate.",
 " * Rows begin with the certified task number.", " */",
 "final class CCDRFinitePathSession76Operations {", "    private CCDRFinitePathSession76Operations() {}",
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
if "CCDRFinitePathSession76Operations.register" not in t:
    t = t.replace("        CCDRFinitePathSession75Operations.register(this,math);\n", "        CCDRFinitePathSession75Operations.register(this,math);\n        CCDRFinitePathSession76Operations.register(this,math);\n")
    assert "CCDRFinitePathSession76Operations.register" in t
    alg.write_text(t)
flowf = ROOT / "groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java"
t = flowf.read_text()
t = re.sub(r"\n    // Session 76 typed flows BEGIN.*?// Session 76 typed flows END\n", "\n", t, flags=re.S)
block = ["    // Session 76 typed flows BEGIN"]
for name, meth, flow in ops:
    block.append(f"    public static IAlgebraFlow<RationalMatrix> {flow}(ConcreteMathematics m,RationalVector v) {{")
    block.append(f'        return m.flow(m.finiteVectors,Collections.singletonList(v)).performAlgebraTransfer("CCDRFinitePath.{name}");')
    block.append("    }")
block.append("    // Session 76 typed flows END")
idx = t.rstrip().rfind("}")
t = t[:idx].rstrip("\n") + "\n" + "\n".join(block) + "\n}\n"
flowf.write_text(t)
tsv = ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv"
rows = [r for r in tsv.read_text().splitlines() if not re.match(r"CCDRFinitePath\.[a-z0-9-]+-76\t", r)]
anchor = next(i for i, r in enumerate(rows) if r.startswith("CCDRFinitePath.struct-gate-75\t"))
new = [f"CCDRFinitePath.{n}\tCCDRFinitePathAlgebra\tCCDRFinitePath.{n}\tVec(Q)\t-\tMat(Q)\tSCALAR\tPARTIAL\tITransferOperation" for n, _, _ in ops]
rows = rows[:anchor + 1] + new + rows[anchor + 1:]
tsv.write_text("\n".join(rows) + "\n")
print(f"registered {len(ops)} *-76 operations")
# coverage manifest records (copied from the struct-gate-75 record; only ids / names / scope suffix change)
import json, copy
covf = ROOT / "mathematics-coverage.json"
cov = json.loads(covf.read_text())
tmpl = next(r for r in cov["concepts"] if r["id"] == "concrete-operation.CCDRFinitePath.struct-gate-75")
cov["concepts"] = [r for r in cov["concepts"] if not re.match(r"concrete-operation\.CCDRFinitePath\.[a-z0-9-]+-76$", r["id"])]
pos = next(i for i, r in enumerate(cov["concepts"]) if r["id"] == tmpl["id"])
recs = []
for n, meth, _ in ops:
    r = copy.deepcopy(tmpl); full = "CCDRFinitePath." + n
    r["id"] = "concrete-operation." + full; r["concept"] = full; r["runtime_operation_id"] = full; r["legacy_operation_name"] = full
    r["representation_scope"] = tmpl["representation_scope"].replace("CCDRFinitePath.struct-gate-75", full)
    src = "groupimp/src/main/java/" + meth.split("|")[0].rsplit(".", 1)[0].replace(".", "/") + ".java"
    if src not in r["implementation_paths"]: r["implementation_paths"] = r["implementation_paths"] + [src]
    t76 = "groupimp/src/test/java/mathematics/jordan/Session76CriticalDerivationTest.java"
    if t76 not in r["tests"]: r["tests"] = r["tests"] + [t76]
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
