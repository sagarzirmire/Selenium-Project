package testng_annotation;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestClass2 {


//	@BeforeClass
//	public void BeforeClass() {
//		
//		System.out.println("before class of Testclass 2");
//	}
//	
//	@BeforeMethod
//	public void BeforeMethod()	{
//		
//		System.out.println("Before method of Testclass 2");
//	}
//	
//	@Test 
//	public void TestA() {
//		
//		System.out.println("test A of test class 2");
//	}
//	
//	@Test 
//	public void TestB() {
//		
//		System.out.println("test B of Testclass 2");
//	}
//	
//	@Test
//	public void TestC() {
//		
//		System.out.println("test C of Testclass 2");
//	}


	@Test(groups= {"sanity"},priority=0)
	public void TestD() {
		
		System.out.println("test D of Testclass 2");
	}

	@Test(groups={"regression"},priority=-2)
	public void TestE() {
		
		System.out.println("test E of Testclass 2");
	}

	@Test(groups= {"sanity","regression"},priority=1)
	public void TestF() {
		
		System.out.println("test F of Testclass 2");
	}

//
//	@AfterMethod
//	public void AfterMethod()	{
//		
//		System.out.println("After method of Testclass 2");
//	}
//	
//	@AfterClass
//	public void AfterClass() {
//		
//		System.out.println("After class of Testclass 2");
//	}
}
