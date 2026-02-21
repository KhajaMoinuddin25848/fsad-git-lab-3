package klh.lab3.entity;

import jakarta.persistence.*;

@Entity
@Table(name="product")
public class Product {

 @Id
 @GeneratedValue(strategy=GenerationType.IDENTITY)
 private int id;

 private String name;
 private String description;
 private double price;
 private int quantity;

 public Product(){}

 public Product(String n,String d,double p,int q){
  name=n; description=d; price=p; quantity=q;
 }

 public String getName(){return name;}
 public double getPrice(){return price;}
 public int getQuantity(){return quantity;}
 public String getDescription(){return description;}
}