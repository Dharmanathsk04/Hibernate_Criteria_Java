package hb_emp_mgt_2;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import hb_emp_mgt.Employee;




public class SelectClientCriteria2 {

    public static void main(String[] args) {

        System.out.println("select * ----------------------------");

       
        Configuration cfg = new Configuration();
        cfg.configure(); 

       
        SessionFactory sf = cfg.buildSessionFactory();

        
        Session sessn = sf.openSession();

        
        Criteria cri = sessn.createCriteria(Employee.class);

        
        List<Employee> empList = cri.list();

        
        empList.forEach(System.out::println);

        System.out.println("\n\nThank *****************************");

        
        sessn.close();
        sf.close();
    }
}
