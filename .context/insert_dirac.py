from pathlib import Path

root = Path(__file__).resolve().parents[1]
target = root / "groupimp/src/main/java/mathematics/numbers/FiniteDiracSpectralAction.java"
snippet = Path(__file__).with_name("dirac_method.java").read_text(encoding="utf-8")
text = target.read_text(encoding="utf-8")
old_imports = "import mathematics.linear.RationalMatrix;\nimport java.io.Serializable;\nimport java.util.Arrays;\n"
new_imports = (
    "import mathematics.linear.RationalMatrix;\n"
    "import mathematics.linear.RationalVector;\n"
    "import java.io.Serializable;\n"
    "import java.util.ArrayList;\n"
    "import java.util.Arrays;\n"
    "import java.util.List;\n"
)
if old_imports not in text:
    raise SystemExit("import anchor missing")
text = text.replace(old_imports, new_imports, 1)
anchor = "        return new RationalMatrix(d);\n    }\n    public static FiniteDiracSpectralAction model(){return MODEL;}\n"
if anchor not in text:
    raise SystemExit("method anchor missing")
text = text.replace(anchor, snippet, 1)
if "\x00" in text or "frobenius" not in text or "unorderedDoubleSwapDirac" not in text:
    raise SystemExit("sanity check failed")
target.write_text(text, encoding="utf-8", newline="\n")
print("ok", text.count("\n"))
