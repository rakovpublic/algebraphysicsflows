"""Session 78 (T4321-T4490, structural mode AD-13, close-out of S74-S78) task records. Exactly one record per task; titles are NOT stored here: they are
extracted verbatim (the bold lead of each task, star marker removed) from the committed prompt docs/prompts/SESSION78_PROMPT_T4321-T4490.md by title().
Closed verdict enum, NO_GO sub-labels, CONDITIONAL_ON[...] dependencies, one primary path tag (P1, P7, P8, P9 or CROSS_PATH), STRUCT components,
statistics tag, AD branch, prereg reference, evidence and next dependency. Row ids ("row 4336") are certificate rows of the registered *-78 operations
(DAOModuleFlow typed flows, Session78CriticalDerivationTest)."""
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
PROMPT = ROOT / "docs/prompts/SESSION78_PROMPT_T4321-T4490.md"
ENUM = ["PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PARTIALLY_PROVEN", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO",
        "BLOCKED_WITH_EXACT_REASON", "OPEN"]
SUBLABELS = ["UNDERDETERMINED", "NO_GO_SCOPED"]
PATHS = ["P1", "P7", "P8", "P9", "CROSS_PATH"]
STATS = ["FERMIONIC_W", "BOSONIC_A0", "BOSONIC_SELECTOR", "GEOMETRIC", "NOT_APPLICABLE"]
PREREG = "6ee648fc"
PI, PC, PP, CO, NU, FA, NG, BL, OP = ENUM
NS, UD = "NO_GO_SCOPED", "UNDERDETERMINED"
F, A0, SEL, GEO, NA = STATS
X = "CROSS_PATH"
def op(name, rows=""): return "op CCDRFinitePath.%s-78%s; typed flow DAOModuleFlow; Session78CriticalDerivationTest" % (name, (" rows " + rows) if rows else "")
TG = "docs/audit/TASK4321_PLUS_TYPED_GRAPH.json (Session78TypedGraph v13)"
IND = "tools/session78/check_independent78.py"
RED = "docs/audit/TASK4321_PLUS_SELECTION_REDUCTION.md"
REP = "SESSION78_REPORT_T4321_PLUS.md"
MAIN = "docs/audit/TASK4321_PLUS_STRUCTURAL_SM_REPORT.md"
FAL = "TASK4321_PLUS_FALSIFICATIONS.json"
TIM = "docs/audit/TASK4321_PLUS_EVIDENCE_BUNDLE.json (timing)"
CMP = "verify_session78 comparator check"
PKT = "docs/audit/TASK4321_PLUS_AUTHOR_DECISION_PACKET.md"
CONS = "docs/audit/TASK4321_PLUS_AUTHOR_DECISION_PACKET_CONSEQUENCES.md"
CORR = "docs/audit/CORRESPONDENCE_DICTIONARY.md"
CLOSE = "docs/audit/STRATEGY_CLOSEOUT_S74_S78.md"
CONV = "docs/audit/TASK4321_PLUS_STABILISER_CONVENTIONS.md"
PR = {k: "%s @ %s" % (k, PREREG) for k in ("PR-LINE-2", "PR-OCT-1", "PR-MAXISO-1", "PR-FOLD-1", "PR-WPT-1", "PR-NM-1", "PR-KD-1", "PR-FAM-78")}
SEL_PREM = ["A1 or (X22, X23b)", "X23a (AUTHOR_DEFINITION)", "A3", "X10"]
ONE_FAMILY_PREM = SEL_PREM + ["X17-min", "X22-BG", "X20", "fermionic MAP (X-Witt splitting + graviGUT Lorentz embedding)"]
_tasks = None
def tasks():
    global _tasks
    if _tasks is None:
        t = PROMPT.read_text(encoding="utf-8"); _tasks = {}
        for m in re.finditer(r"^\*\*T(\d{4})\.\s*(.*?)\*\*", t, re.M):
            g = m.group(2).strip(); _tasks[int(m.group(1))] = (re.sub(r"★\s*", "", g).strip(), g.startswith("★"))
    return _tasks
def title(n): return tasks()[n][0]
def star(n): return tasks()[n][1]
def sg(): return op("struct-gate") + "; " + op("typed-graph") + "; " + TG
