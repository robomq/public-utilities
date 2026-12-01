namespace RoboMQ.Extension.Core;

/// <summary>
/// H2R may put a JSON string in the request's <c>h2rContext</c> application property. It is copied to the reply
/// unchanged and never parsed, so H2R can add keys to it without a template change. You do not need to change this file.
/// </summary>
public static class H2rContext
{
    public const string PropertyName = "h2rContext";

    /// <summary>Copies <c>h2rContext</c> from the request's properties to the reply's, if the request has it.</summary>
    public static void Copy(IReadOnlyDictionary<string, object> requestProperties, IDictionary<string, object> replyProperties)
    {
        if (requestProperties.TryGetValue(PropertyName, out var context) && context is not null)
        {
            replyProperties[PropertyName] = context;
        }
    }
}
