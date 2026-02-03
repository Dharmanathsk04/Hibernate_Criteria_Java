package hb_emp_mgt_2;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import hb_emp_mgt.Employee;



public class SelectClientAppHQL {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure();

        SessionFactory sf = cfg.buildSessionFactory();
        Session sessn = sf.openSession();

        Query<Employee> query =
                sessn.createQuery(
                        "from Employee where salary < 75000",
                        Employee.class
                );

        List<Employee> empList = query.list();
        empList.forEach(System.out::println);
        
        System.out.println("thanl****************************************");

        sessn.close();
        sf.close();
    }
}
