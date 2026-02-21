package klh.lab3.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import klh.lab3.entity.Product;

public class HibernateUtil {

 static SessionFactory factory;

 static{
  factory=new Configuration()
   .configure()
   .addAnnotatedClass(Product.class)
   .buildSessionFactory();
 }

 public static SessionFactory getFactory(){
  return factory;
 }
}