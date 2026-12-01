"""H2R may put a JSON string in the request's h2rContext application property. It is copied to the reply unchanged and
never parsed, so H2R can add keys to it without a template change. You do not need to change this file."""

H2R_CONTEXT = "h2rContext"


def reply_properties(request_properties):
    """Returns the reply's application properties: {"h2rContext": ...} if the request has it, otherwise None.

    The Service Bus SDK returns received property names and string values as bytes, so both forms are accepted.
    """
    if not request_properties:
        return None
    context = request_properties.get(H2R_CONTEXT, request_properties.get(H2R_CONTEXT.encode()))
    if context is None:
        return None
    return {H2R_CONTEXT: context.decode("utf-8") if isinstance(context, bytes) else context}
