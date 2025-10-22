package org.example;

import java.io.InputStream;
import java.util.Scanner;

public class ScannerMessageProvider {
    Scanner sc=new Scanner(System.in);

   public String getMessage1(){
       System.out.println("enter un chiffre");
       String message=sc.nextLine();
       return message;
   }
}
