"use strict";

// H2R may put a JSON string in the request's h2rContext application property. It is copied to the reply unchanged and
// never parsed, so H2R can add keys to it without a template change. You do not need to change this file.
const H2R_CONTEXT = "h2rContext";

/**
 * @param {Record<string, unknown>|undefined} requestProperties the request's application properties
 * @returns {Record<string, unknown>|undefined} the reply's application properties: h2rContext if the request has it
 */
function replyProperties(requestProperties) {
  const context = requestProperties?.[H2R_CONTEXT];
  return context == null ? undefined : { [H2R_CONTEXT]: context };
}

module.exports = { replyProperties };
