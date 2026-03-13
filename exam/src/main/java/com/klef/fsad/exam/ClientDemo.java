package com.klef.fsad.exam;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo {
	public static void main(String args[]){
		ClientDemo cd = new ClientDemo();
		//cd.addUser();
		cd.displayUserById();
	}
	public void addUser(){
		Configuration cfg=new Configuration();
		cfg.configure("hibernate.cfg.xml");
		SessionFactory sf=cfg.buildSessionFactory();
		Session session=sf.openSession();
		Hospital h=new Hospital();
		h.setName("Srinivas");
		h.setDescription("Kidney trouble");
		h.setDate("14-01-2026");
		h.setStatus("Admitted");
		Transaction t=session.beginTransaction(); 
		session.persist(h);
		t.commit();
		System.out.println("Client Inserted Successfully");
		session.close();
		sf.close();
	}
	public void displayUserById(){
		Configuration cfg=new Configuration(); 
		cfg.configure("hibernate.cfg.xml");
		SessionFactory sf=cfg.buildSessionFactory();
		Session session=sf.openSession(); 
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Student ID:");
		int i=sc.nextInt();
		Hospital h=session.find(Hospital.class,i);
		if(h!=null){
			System.out.println("Client ID found");
			System.out.println(h.toString());
		}
		else{
			System.out.println("Client ID not found");
		}
		sc.close();
		sf.close();
	} 
}
