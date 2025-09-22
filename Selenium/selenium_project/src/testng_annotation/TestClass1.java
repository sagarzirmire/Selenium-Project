package testng_annotation;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestClass1 {

	
	@BeforeClass
	public void BeforeClass() {
		
		//System.out.println("before class of Testclass 1");
	}
	
	@BeforeMethod
	public void BeforeMethod()	{
		
		//System.out.println("Before method of Testclass 1");
	}
	
	@Test (priority=0,timeOut=3000)
	public void TestA() throws InterruptedException {
		
		System.out.println("test A of Test class 1");
		Thread.sleep(2000);
	}
	
	@Test (priority=2)
	public void TestB() {
		
		System.out.println("test B of Test class 1");
	}
	
	@Test(enabled=false)
	public void TestC() {
		
		System.out.println("test C of Test class 1"); //skip the test case but cannot count in skip
	}


	@Test(priority=1)
	public void TestD() {
		
		System.out.println("test D of Test class 1");
		Assert.fail(); //fail the test case forecefully
	}
	

	@Test(dependsOnMethods= {"TestD"})
	public void TestE() {
		
		System.out.println("test E of Test class 1"); //depends on test case d so this is skip bcz test case D is fail
	}
	
	@AfterMethod
	public void AfterMethod()	{
		
		//System.out.println("After method of Testclass 1");
	}
	
	@AfterClass
	public void AfterClass() {
		
		//System.out.println("After class of Testclass 1");
	}
}
