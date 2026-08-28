package com.saucedemo.tests.database;

import com.saucedemo.utils.DatabaseHelper;
import com.saucedemo.utils.SqlHelper;

import org.testng.Assert;
import org.testng.annotations.Test;

public final class SqlOperationsTest {
	@Test
	public void userExistsInDatabase() {

	    String query =
	            SqlHelper.countUserByEmail();

	    Object count =
	            DatabaseHelper.executeScalar(
	                    query,
	                    "john@test.com"
	            );

	    System.out.println(
	            "User count: " + count
	    );

	    Assert.assertTrue(
	            Integer.parseInt(
	                    count.toString()
	            ) > 0
	    );
	}
}