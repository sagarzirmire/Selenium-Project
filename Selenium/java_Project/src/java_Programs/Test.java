package java_Programs;

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
	
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter employ id");
		
		int eid=sc.nextInt();
		
		System.out.println("Enter employ name");
		
		String ename= sc.next();
		
		System.out.println("enter employ salary");
		String salary= sc.next();
		
		Employ e= new Employ();
		
		e.setEid(eid);
		e.setEname(ename);
		e.setSalary(salary);
		
		
		
		System.out.println("enter company id");
		
		int cid= sc.nextInt();
		
		System.out.println("enter company name");
		
		String cname= sc.next();
		
		System.out.println("enter mobno");
		
		long mobno= sc.nextLong();
		
		
      
		Company c= new Company();
		c.setCid(cid);
		c.setCname(cname);
		c.setMobno(mobno);
		c.setEmp(e);
		
		
		System.out.println(c.getCid());
		System.out.println(c.getCname());
		System.out.println(c.getMobno());
		
		System.out.println(c.getEmp().getEid());
		System.out.println(c.getEmp().getEname());
		System.out.println(c.getEmp().getSalary());
		
	}

}
