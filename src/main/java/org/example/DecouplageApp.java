package org.example;

public class DecouplageApp {
    HelloMessageProvider messageProvider=new HelloMessageProvider();
    MessageRender messageRender=new MessageRender();
    ScannerMessageProvider scannerMessageProvider=new ScannerMessageProvider();

    String message=messageProvider.getMessage();
    String str1=scannerMessageProvider.getMessage1();
    String str=messageRender.render(str1);


}
