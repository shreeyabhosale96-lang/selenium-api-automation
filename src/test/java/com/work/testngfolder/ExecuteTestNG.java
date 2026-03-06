package com.work.testngfolder;

import org.testng.annotations.Test;

public class ExecuteTestNG {
	int count=1;

	@Test(invocationCount=10)
	public void tester() {
		System.out.println("I am executing "+count);
		count++;
	}
}
