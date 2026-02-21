package klh.lab3;

import org.hibernate.*;
import klh.lab3.entity.Product;
import klh.lab3.util.HibernateUtil;

public class App {

 public static void main(String[] args){

  Session s = HibernateUtil.getFactory().openSession();
  Transaction tx = s.beginTransaction();

  s.save(new Product("Pen","Blue",10,50));
  s.save(new Product("Book","Note",40,20));
  s.save(new Product("Bag","School",500,5));

  tx.commit();
  s.close();

  System.out.println("Inserted Successfully");
 }
}