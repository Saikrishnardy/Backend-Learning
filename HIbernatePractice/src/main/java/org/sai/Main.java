package org.sai;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        SessionFactory factory=new Configuration()

                .addAnnotatedClass(StudentL2.class)
                .configure()
                .buildSessionFactory();
        Session session1=factory.openSession();
        var stats = factory.getStatistics();
        stats.clear();

        StudentL2 s1=session1.find(StudentL2.class,1);

        session1.close();
        Session session2=factory.openSession();
        StudentL2 s2=session2.find(StudentL2.class,1);
        session2.close();

        System.out.println("L2 hits: "
                + stats.getSecondLevelCacheHitCount());

        System.out.println("L2 misses: "
                + stats.getSecondLevelCacheMissCount());

        System.out.println("L2 puts: "
                + stats.getSecondLevelCachePutCount());

        factory.close();

    }
}