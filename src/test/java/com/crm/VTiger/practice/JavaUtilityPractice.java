package com.crm.VTiger.practice;

import genericUtility.javaUtility;

public class JavaUtilityPractice {
	public static void main(String[] args) {
		javaUtility jutil = new javaUtility();

		String dateTimeStamp = jutil.getCalendarDetails("dd-MM-YY hh-mm-ss");

		String dateStamp = jutil.getCalendarDetails("dd-MM-YY");

		int num1 = jutil.getRandomNumbers(1000);

		int num2 = jutil.getRandomNumbers(10);

		System.out.println(dateTimeStamp);

		System.out.println(dateStamp);

		System.out.println(num1);

		System.out.println(num2);
	}

}
