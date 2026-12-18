import unittest
from Binary_Search import binary_search
from Selection_Sort import Selection_Sort

class Check(unittest.TestCase):
    def test_selection(self):
        for a in ([], [0], [1, 2], [4, 2, 4, -1]):
            self.assertEqual(Selection_Sort(a.copy()), sorted(a))

    def test_search(self):
        self.assertEqual(binary_search([], 8), -1)
        self.assertEqual(binary_search([1, 3, 5], 4), -1)
        self.assertIn(binary_search([1, 2, 2, 3], 2), (1, 2))
