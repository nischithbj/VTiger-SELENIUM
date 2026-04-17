package com.crm.VTiger.practice;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.LintenersImplementation;
@Listeners(LintenersImplementation.class)

public class nischith {
	@Test(priority=1)
	public void nischithEats() {
		System.out.println("nischith eats mango");
	}
	@Test(priority=4)
	public void nischithLoves() {
		Assert.fail();
		System.out.println("nischit likes sweets");
	}
	@Test(priority=2,dependsOnMethods= {"nischithLoves"})
	public void nischithwatch() {
		System.out.println("nischith watch tv");
	}
	@Test(priority=3)
	public void nischithstalk() {
		System.out.println("nischith go to gym");
	}
	@Test(priority=5)
	public void nischithCheats() {
		System.out.println("nischith dont quite");
	}
	

}
