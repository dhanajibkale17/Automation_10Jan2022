package javaPackage;

import org.testng.SkipException;
import org.testng.annotations.Test;

public class TestNG5 {

	// @Test
	public void a() {
		System.out.println("a test method");
	}

	// Industry mostly use - Recommended
	@Test(enabled = false)
	public void b() {
		System.out.println("b test method");
	}

	// Test case will execute 2 times
	@Test(invocationCount = 2)
	public void c() {
		System.out.println("c method");
	}

	// Test case will execute 0 times - Means test case will skip
	@Test(invocationCount = 0)
	public void d() {
		System.out.println("d method");
	}

	// Correct Way but not recommended
	@Test
	public void e() {
		System.out.println("e test method");
		throw new SkipException("Skipping e method");
		//System.out.println("Unreachable Code");
	}
}
