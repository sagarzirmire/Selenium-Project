package java_Programs;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Pm {

	public static void main(String[] args) {
		
        // sarpanch object
		
		Sarpanch s= new Sarpanch();
		
		s.setName("yash");
		s.setAge(21);
		s.setSalary(10000);
		
		
		
		// Tahasildar list
		
		List<Sarpanch> Tahasildar = new ArrayList<Sarpanch>();
		
		Tahasildar.add(s);
		
	
		
		// Mla list
		
		List<List<Sarpanch>> Mla= new ArrayList<List<Sarpanch>>();
		
		Mla.add(Tahasildar);
		
	
	
		
		//Mp list
		
		List<Object> Mp= new ArrayList <Object>();
		
		Mp.add("sagar");
		Mp.add(101);
		Mp.add("Dharashiv");
		Mp.add(85000d);
		Mp.add(413501f);
		
		// Irs list
		
		List<Object> Irs = new ArrayList <Object>();
		
		Irs.add("china");
		Irs.add("America");
		Irs.add("Russia");
		Irs.add("France");
		Irs.add("Israel");
		
		//Si list
		
		List<Object> Si = new ArrayList<Object>();
		
		Si.add("prashant");
		Si.add("60000");
		Si.add("154");
		Si.add("latur");
		Si.add("44685");
		
		List<List<Object>> Api = new ArrayList <List<Object>>();
		
		Api.add(Si);
		
		List<List<List<Object>>> Ips= new ArrayList <List<List<Object>>>();
		
		Ips.add(Api);
		
		List<Object> Dc= new ArrayList <Object>();
		
		Dc.add("pavan");
		Dc.add("401");
		Dc.add("Gondia");
		Dc.add("441601");
		Dc.add("88000");
		
		
		List<Object> Cm = new ArrayList <Object>();
		
		Cm.add(Irs); 
		Cm.add(Ips);
		Cm.add(Dc);
		
		
		// Employee value set
		
		Employee e= new Employee();
		
		e.setId(201);
		e.setName("shanakar");
		e.setSalary(50000d);
		
		
		// Company list
		
		List<Object> Company = new ArrayList <Object>();
		
		Company.add(e);
		
	    List<Object> Vp= new ArrayList <Object>();
	     
	     Vp.add(Company);
	     Vp.add(e);
	     
	     
	    List<Object> Pm= new ArrayList <Object>();
	     Pm.add(Mla);
	     Pm.add(Mp);
	     Pm.add(Cm);
	     Pm.add(Vp);
	     
	     
	   
	     
	     System.out.println();
	       
	     //Mla, Tahasildar, Sarpanch data 
	     
	    	   for(List<Sarpanch> s1:Mla) {
	    		  
	    		
	    		   
	    		   for(Sarpanch s2:s1) {
	    			   
	    			   System.out.println(s2.getAge()); //21
	    			   System.out.println(s2.getName()); //yash
	    			   System.out.println(s2.getSalary()); //10000
	    		   }
	    		   
	    		   System.out.println();
	    		   
	    		   // Mp data
	    		   
	    		   for(Object m:Mp) {
	    			   
	    			   System.out.println(m);
	    		   }
	    		   System.out.println();
	    	
	    
	    		   // Cm,Irs,Ips,Dc, Api, si, data
	    		   
	    		   // for each loop for CM
	    		   
	  Iterator<Object> itr =Cm.iterator();
	  
	  while (itr.hasNext()) {
		  
		  Object a=itr.next();
		//  System.out.println(a);
		  
		Object a1 =Irs.iterator();
		  
		  System.out.println();
	  }
	    			   
	    					   }
	    					   
	    				   
	     }				     
	}


	    	

	    		
	


	    	 
	       
	    	 

	    	
	    		 
	
