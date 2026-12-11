"""Session 37 independent control runner.

`task919_plus_independent.py` re-derives every T919/T920/T921 statement from the written
separator-slot definitions with its own exact Fraction linear algebra and no repository
Java. This wrapper makes that control part of full unittest discovery and asserts that
every individual check ran, not merely that the process exited zero.
"""
import subprocess
import sys
import unittest
from pathlib import Path

CONTROL = Path(__file__).resolve().parent / "task919_plus_independent.py"


class Session37IndependentControl(unittest.TestCase):
    def test_all_exact_assertions(self):
        run = subprocess.run([sys.executable, str(CONTROL)], capture_output=True, text=True, timeout=1800)
        self.assertEqual(run.returncode, 0, run.stdout + run.stderr)
        # 19 checks for each orientation and a final aggregate PASS.
        self.assertEqual(run.stdout.count("PASS "), 38)
        self.assertEqual(run.stdout.count("FAIL"), 0)
        self.assertTrue(run.stdout.strip().endswith("PASS"))


if __name__ == "__main__":
    unittest.main()
