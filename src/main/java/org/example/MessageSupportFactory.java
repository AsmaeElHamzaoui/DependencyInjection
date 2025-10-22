package org.example;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class MessageSupportFactory {
    private static MessageSupportFactory instance;
    private Properties pro;
    private IMessageProvider provider;
    private IMessageRendere render;
    public MessageSupportFactory(Properties pro,IMessageRendere render,IMessageProvider provider) throws IOException {
        Properties p=new Properties();
       try(InputStream inputStream=MessageSupportFactory.class.getClassLoader().getResourceAsStream("msf.properties")){
           p.load(inputStream);


       }
    }


    public static MessageSupportFactory getInstance() {
        return instance;
    }

    public static void setInstance(MessageSupportFactory instance) {
        MessageSupportFactory.instance = instance;
    }

    public Properties getPro() {
        return pro;
    }

    public void setPro(Properties pro) {
        this.pro = pro;
    }

    public IMessageProvider getProvider() {
        return provider;
    }

    public void setProvider(IMessageProvider provider) {
        this.provider = provider;
    }

    public IMessageRendere getRender() {
        return render;
    }

    public void setRender(IMessageRendere render) {
        this.render = render;
    }
}
