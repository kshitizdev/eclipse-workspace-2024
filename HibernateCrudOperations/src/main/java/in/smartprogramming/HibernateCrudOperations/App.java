package in.smartprogramming.HibernateCrudOperations;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import in.smartprogramming.entities.User;



/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
//    	User user1 = new User();
//    	user1.setId(3);
//    	user1.setName("deepak");
//    	user1.setEmail("deepak@gmail.com");
//    	user1.setPassword("deepak123");
//    	user1.setCity("chandigarh");
    	
//    	User user2 = new User();
//    	user2.setId(2);
//    	user2.setName("amit");
//    	user2.setEmail("amit@gmail.com");
//    	user2.setPassword("amit123");
//    	user2.setCity("Pune");
    	
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        
        SessionFactory sessionFactory = cfg.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        
//      Insert operation  
//        try {
//        	session.save(user1);
//            transaction.commit();
//            
//            System.out.println("user details added successfully");
//        }catch(Exception e) {
//        	transaction.rollback();
//        	e.printStackTrace();
//        	System.out.println("user details not added ");
//        }
        
//      Select Operation
//        try {
//			
//        	User user = session.get(User.class, 3);
//        	System.out.println(user.getId());
//        	System.out.println(user.getName());
//        	System.out.println(user.getEmail());
//        	System.out.println(user.getCity());
//        	System.out.println(user.getPassword());
//        	
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
    	
//      update operation  
      try {
      	
      	User user = session.get(User.class, 3);
      	user.setCity("Chennai");
    	  
      	session.saveOrUpdate(user);
          transaction.commit();
          
          System.out.println("user details updated successfully");
      }catch(Exception e) {
      	transaction.rollback();
      	e.printStackTrace();
      	System.out.println("user details not updated ");
      }
    	
    }
}
