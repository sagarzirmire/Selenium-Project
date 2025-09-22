package program_practice;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Test {

	
	public static void main(String[] args) {
		
		List<Company> comp= new ArrayList<Company>();
		
		Scanner sc= new Scanner(System.in);
		
		for(int i=0;i<5;i++) {
			
			System.out.println("enter company id");
			
			int id	=sc.nextInt();
			
			System.out.println("enter company name");
			
			String name= sc.next();
			
			System.out.println("enter mobno"	);
			long mobno=sc.nextLong();
			
			Company c= new Company();
			
			c.setCid(id);
			c.setCname(name);
			c.setMobno(mobno);
			
			
			comp.add(c);
			
		}
		
		List<Employee> emp= new ArrayList<Employee>();
		
		for(int i=0;i<5;i++) {
			
			System.out.println("employee id");
			int id=sc.nextInt();
			
			System.out.println("employee name");
			String name= sc.next();
			
			System.out.println("enter salary");
			
			String salary= sc.next();
			
			
			Employee e= new Employee();
			
			e.setId(id);
			e.setName(name);
			e.setSalary(salary);
			
			emp.add(e);
			
		}
		
		
		for(Company c:comp) {
			
			System.out.println(c.getCid());
			System.out.println(c.getCname());
			System.out.println(c.getMobno());
		}
		
		for(Employee e1:emp) {
			
			System.out.println(e1.getId());
			System.out.println(e1.getName());
			System.out.println(e1.getSalary());
			
		}
		
		
	}

}
