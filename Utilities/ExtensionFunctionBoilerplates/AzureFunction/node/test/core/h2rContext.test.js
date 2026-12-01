"use strict";

const test = require("node:test");
const assert = require("node:assert");
const { replyProperties } = require("../../src/core/h2rContext");

test("h2rContext is copied unchanged", () => {
  const context = '{"extensionFunctionName":"License","future":[1,2]}';
  assert.deepStrictEqual(replyProperties({ h2rContext: context }), { h2rContext: context });
});

test("other properties are not copied", () => {
  assert.strictEqual(replyProperties({ somethingElse: "x" }), undefined);
});

test("missing properties are fine", () => {
  assert.strictEqual(replyProperties(undefined), undefined);
});
