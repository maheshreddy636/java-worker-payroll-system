"""Exercise the compiled program through the same menu a user sees."""
import subprocess
import unittest


def menu(lines):
    return subprocess.run(["java", "WorkersApp"], input=lines, capture_output=True,
                          text=True, check=True, timeout=5).stdout


class PayrollTests(unittest.TestCase):
    def test_documented_daily_and_salaried_results(self):
        output = menu("1\nAsha Rao\n85.50\n4\n2\nRavi\n20.25\n12\n3\n")
        self.assertIn("Asha Rao, Weekly Pay: $342.00", output)
        self.assertIn("Ravi, Weekly Pay: $810.00", output)

    def test_round_only_after_multiplying(self):
        self.assertIn("$1.01", menu("1\nA\n0.335\n3\n3\n"))
        self.assertIn("$0.00", menu("1\nA\n85.50\n0\n3\n"))

    def test_bad_input_returns_to_menu_and_a_later_record_succeeds(self):
        output = menu("oops\n1\n   \n1\nA\nwrong\n1\nA\n-1\n"
                      "2\nB\n12.34\n-1\n1\nB\n10\n1.5\n1\nC\n.50\n2\n3\n")
        for message in ["Choose 1", "worker name", "decimal pay rate", "non-negative pay rate",
                        "non-negative number of actual hours", "whole number of days", "C, Weekly Pay: $1.00"]:
            self.assertIn(message, output)

    def test_end_of_input_during_a_record(self):
        self.assertIn("Input ended", menu("1\nAsha\n"))
