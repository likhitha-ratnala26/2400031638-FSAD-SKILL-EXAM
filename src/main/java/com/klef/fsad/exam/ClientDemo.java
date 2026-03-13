package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo
{
 public static void main(String[] args)
 {
  Configuration cfg=new Configuration();
  cfg.configure("hibernate.cfg.xml");
  
  SessionFactory sf=cfg.buildSessionFactory();
  Session session=sf.openSession();
  
  Transaction tx=session.beginTransaction();

  // INSERT RECORD
  Payment p=new Payment("Likhitha","2026-03-12","Completed");
  session.save(p);

  tx.commit();

  System.out.println("Record Inserted");

  // DELETE USING HQL NAMED PARAMETER

  session.beginTransaction();

  String hql="delete from Payment where id=:pid";

  Query q=session.createQuery(hql);
  q.setParameter("pid",1);

  int result=q.executeUpdate();

  session.getTransaction().commit();

  System.out.println("Deleted Rows : "+result);

  session.close();
  sf.close();
 }
}