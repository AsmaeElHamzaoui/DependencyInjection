package org.example;

public interface IMessageRendere {
    String render();
    void setMessageProvider(IMessageProvider provider);
    IMessageProvider getMessageProvider();
}
