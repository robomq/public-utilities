using RoboMQ.Extension.Core;
using Xunit;

public class H2rContextTests
{
    [Fact]
    public void ContextIsCopiedUnchanged()
    {
        const string context = """{"extensionFunctionName":"License","future":[1,2]}""";
        var reply = new Dictionary<string, object>();
        H2rContext.Copy(new Dictionary<string, object> { ["h2rContext"] = context }, reply);
        Assert.Equal(context, reply["h2rContext"]);
        Assert.Single(reply);
    }

    [Fact]
    public void OtherPropertiesAreNotCopied()
    {
        var reply = new Dictionary<string, object>();
        H2rContext.Copy(new Dictionary<string, object> { ["somethingElse"] = "x" }, reply);
        Assert.Empty(reply);
    }
}
