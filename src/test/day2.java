package test;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class day2 {

	
	@Test(groups={"Smoke"})
	public void ploan()
	{
		System.out.println("good");
	}
	
	@BeforeTest
	public void prerequiste()
	{
		System.out.println("I will execute first");
		System.out.println("I will execute first2");
		System.out.println("I will execute first3");
		System.out.println("I will execute first4");
		System.out.println("I will execute first5");
		System.out.println("I will execute first6");
	}
}
