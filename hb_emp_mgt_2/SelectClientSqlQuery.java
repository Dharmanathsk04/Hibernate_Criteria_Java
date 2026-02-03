package hb_emp_mgt_2;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class SelectClientSqlQuery {

    public static void main(String[] args) {

        System.out.println("select * ----------------------------");

    
        Configuration cfg = new Configuration();
        cfg.configure(); 

       
        SessionFactory sf = cfg.buildSessionFactory();

      
        Session sessn = sf.openSession();

       
        Query<Object[]> query =
                sessn.createSQLQuery("select * from employee");

       
        List<Object[]> resultList = query.list();

        System.out.println("------------------------------------");

       
        for (Object[] row : resultList) {
            for (Object col : row) {
                System.out.print(col + " ");
            }
            System.out.println();
        }

        System.out.println("\n\nThank *****************************");

        
        sessn.close();
        sf.close();
    }
}
