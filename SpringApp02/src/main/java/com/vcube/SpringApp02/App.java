package com.vcube.SpringApp02;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        ApplicationContext context=new ClassPathXmlApplicationContext("beans.xml");
        
        Laptop obj=(Laptop)context.getBean("lap1");
        System.out.println("singletonescope: "+obj);
        Laptop ob=(Laptop)context.getBean("lap1");
        System.out.println("singletonescope: "+ob);
        System.out.println(obj==ob);
        System.out.println("_________________");
        System.out.println(obj.getBrand());
        System.out.println(obj.getModel());
        System.out.println(obj.getPrice());
        System.out.println("**************");
        Laptop obj1=(Laptop)context.getBean("lap2");
        System.out.println("prototypescope: "+obj1);
        Laptop ob2=(Laptop)context.getBean("lap2");
        System.out.println("prototypescope: "+ob2);
        System.out.println(obj1==ob2);
        System.out.println("_________________"); 
        System.out.println(obj1.getBrand());
        System.out.println(obj1.getModel());
        System.out.println(obj1.getPrice());
        System.out.println("**************");
        Laptop obj2=(Laptop)context.getBean("lap3");
        System.out.println(obj2.getBrand());
        System.out.println(obj2.getModel());
        System.out.println(obj2.getPrice());
    }
}
