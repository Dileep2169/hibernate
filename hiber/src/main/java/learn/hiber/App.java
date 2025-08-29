package learn.hiber;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
		Student st = new Student(2, "Ace", "jp_nagar", 2025);
		Configuration cfg = new Configuration();
		cfg.configure();
		
		SessionFactory fact = cfg.buildSessionFactory();
		Session sess = fact.openSession();
		
//		Student st = sess.get(Student.class, 2);
//		st.setYop(2019);
		Transaction tx = sess.beginTransaction();
//		sess.delete(st);
//		sess.update(st);
		sess.persist(st);
		tx.commit();
//		System.out.println(tx);
    }
}
