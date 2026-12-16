#!/usr/bin/env python3
"""Session 74 administrative helper: (re)generate the *-74 registration file, typed flows in DAOModuleFlow and catalogue rows
from tools/session74/ops74.tsv (op name, fully-qualified static method, flow method). Administrative only; no algebra here."""
import re, sys
from pathlib import Path
ROOT = Path(__file__).resolve().parents[2]
ops = [l.split("\t") for l in (ROOT / "tools/session74/ops74.tsv").read_text().splitlines() if l.strip() and not l.startswith("#")]
reg = ROOT / "groupimp/src/main/java/algebra/concrete/CCDRFinitePathSession74Operations.java"
lines = ["package algebra.concrete;", "", "/**",
 " * Session 74 (T3641-T3810) registrations on the existing CCDRFinitePath algebra (same instance, same \"CCDRFinitePath.\" prefix).",
 " * Block B (gated, written before any Block C-G code): W-valued Kaehler-Dirac, generic background, Regge holonomy, reduction residual, edge-frame and CFS transports.",
 " * Blocks C-G: pure-spinor cone and line criterion, point + line stabilisers, PR-P7/P8/P9-LIN, overlap/frustration, statistics-consistent spectral triple (PR-SH-2),",
 " * scalar-only doublet-triplet operators (PR-DT-3), Yukawa CG, families, P1 bridge over Q(i, sqrt 3) (PR-P1-BR2). Block H: typed graph v9 and STRUCT74 gate.",
 " * Rows begin with the certified task number.", " */",
 "final class CCDRFinitePathSession74Operations {", "    private CCDRFinitePathSession74Operations() {}",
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
if "CCDRFinitePathSession74Operations.register" not in t:
    t = t.replace("        CCDRFinitePathSession73Operations.register(this,math);\n", "        CCDRFinitePathSession73Operations.register(this,math);\n        CCDRFinitePathSession74Operations.register(this,math);\n")
    alg.write_text(t)
flowf = ROOT / "groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java"
t = flowf.read_text()
t = re.sub(r"\n    // Session 74 typed flows BEGIN.*?// Session 74 typed flows END\n", "\n", t, flags=re.S)
block = ["    // Session 74 typed flows BEGIN"]
for name, meth, flow in ops:
    block.append(f"    public static IAlgebraFlow<RationalMatrix> {flow}(ConcreteMathematics m,RationalVector v) {{")
    block.append(f'        return m.flow(m.finiteVectors,Collections.singletonList(v)).performAlgebraTransfer("CCDRFinitePath.{name}");')
    block.append("    }")
block.append("    // Session 74 typed flows END")
idx = t.rstrip().rfind("}")
t = t[:idx].rstrip("\n") + "\n" + "\n".join(block) + "\n}\n"
flowf.write_text(t)
tsv = ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv"
rows = [r for r in tsv.read_text().splitlines() if not re.match(r"CCDRFinitePath\.[a-z0-9-]+-74\t", r)]
anchor = next(i for i, r in enumerate(rows) if r.startswith("CCDRFinitePath.struct-gate-73\t"))
new = [f"CCDRFinitePath.{n}\tCCDRFinitePathAlgebra\tCCDRFinitePath.{n}\tVec(Q)\t-\tMat(Q)\tSCALAR\tPARTIAL\tITransferOperation" for n, _, _ in ops]
rows = rows[:anchor + 1] + new + rows[anchor + 1:]
tsv.write_text("\n".join(rows) + "\n")
print(f"registered {len(ops)} *-74 operations")
