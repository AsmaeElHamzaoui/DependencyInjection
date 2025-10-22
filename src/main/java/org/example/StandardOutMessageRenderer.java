package org.example;

public class StandardOutMessageRenderer implements IMessageRendere {

private IMessageProvider provider;
    @Override
    public String render() {
        return "bonjour";
    }

    @Override
    public void setMessageProvider(IMessageProvider provider) {
        this.provider = provider;
    }

    @Override
    public IMessageProvider getMessageProvider() {
        return provider;
    }
}
