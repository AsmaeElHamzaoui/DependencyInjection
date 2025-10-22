package org.example;

public class DecouplageAppWithInterfaces {
    public static void main(String[] args) {
        HelloMessageProvider helloMessageProvider = new HelloMessageProvider();
        IMessageRendere render=new StandardOutMessageRenderer();
        IMessageProvider message=new HelloWorldMessageProvider();
       render.setMessageProvider(message);

    }
}
