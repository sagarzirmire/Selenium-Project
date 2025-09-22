package testng_annotation;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestClass3 {

//
//	@BeforeClass
//	public void BeforeClass() {
//		
//		System.out.println("before class of Testclass 3");
//	}
//	
//	@BeforeMethod
//	public void BeforeMethod()	{
//		
//		System.out.println("Before method of Testclass 3");
//	}
	
	@Test (groups= {"regression"})
	public void TestA() {
		
		System.out.println("test A of test class 3");
	}
	
	@Test (groups= {"sanity"})
	public void TestB() {
		
		System.out.println("test B of Testclass 3");
	}
	
	@Test
	public void TestC() {
		
		System.out.println("test C of Testclass 3");
	}
	
//
//	@AfterMethod
//	public void AfterMethod()	{
//		
//		System.out.println("After method of Testclass 3");
//	}
//	
//	@AfterClass
//	public void AfterClass() {
//		
//		System.out.println("After class of Testclass 3");
//	}
}
