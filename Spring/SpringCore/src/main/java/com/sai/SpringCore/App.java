package com.sai.SpringCore;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        ApplicationContext context =
                new ClassPathXmlApplicationContext("spring.xml");
        Alien alien = context.getBean("alien",Alien.class);
       alien.run();
       Alien alien1 = context.getBean("alien1",Alien.class);
       alien1.run();
       
        
    }
}
