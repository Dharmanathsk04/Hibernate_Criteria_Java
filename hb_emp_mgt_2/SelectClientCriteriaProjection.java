package hb_emp_mgt_2;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import hb_emp_mgt.Employee;

public class SelectClientCriteriaProjection {

    public static void main(String[] args) {

        System.out.println("select name, salary ----------------");

        Configuration cfg = new Configuration();
        cfg.configure(); 

        SessionFactory sf = cfg.buildSessionFactory();
        Session sessn = sf.openSession();
        Criteria cri = sessn.createCriteria(Employee.class);

       
        cri.add(Restrictions.le("salary", 80_000.00));
        cri.add(Restrictions.eq("dept", "Tester")); 
        cri.add(Restrictions.like("name", "%"));    

      
        cri.setProjection(
                Projections.projectionList()
                        .add(Projections.property("name"))
                        .add(Projections.property("salary"))
        );

        List<Object[]> resultList = cri.list();

        System.out.println("------------------------------------");

        for (Object[] row : resultList) {
            System.out.println(row[0] + " , " + row[1]);
        }

        System.out.println("\n\nThank *****************************");

        sessn.close();
        sf.close();
    }
}