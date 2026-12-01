import unittest

from core.h2r_context import reply_properties

CONTEXT = '{"extensionFunctionName":"License","future":[1,2]}'


class H2rContextTest(unittest.TestCase):
    def test_context_is_copied_unchanged(self):
        self.assertEqual(reply_properties({"h2rContext": CONTEXT}), {"h2rContext": CONTEXT})

    def test_bytes_from_the_sdk_are_returned_as_text(self):
        self.assertEqual(reply_properties({b"h2rContext": CONTEXT.encode()}), {"h2rContext": CONTEXT})

    def test_other_properties_are_not_copied(self):
        self.assertIsNone(reply_properties({"somethingElse": "x", b"other": b"y"}))

    def test_missing_properties_are_fine(self):
        self.assertIsNone(reply_properties(None))


if __name__ == "__main__":
    unittest.main()
