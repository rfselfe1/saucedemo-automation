package com.saucedemo.tests;

import com.saucedemo.utils.ExcelReader;

import org.testng.Assert;
import org.testng.annotations.Test;

public final class ExcelDataTest {

    @Test
    public void canReadLoginDataFromExcel() {

        String username = ExcelReader.getCellValue(
                "loginData.xlsx",
                "Sheet1",
                1,
                0
        );

        String password = ExcelReader.getCellValue(
                "loginData.xlsx",
                "Sheet1",
                1,
                1
        );

        System.out.println("Username: " + username);
        System.out.println("Password: " + password);

        Assert.assertEquals(
                username,
                "standard_user"
        );

        Assert.assertEquals(
                password,
                "secret_sauce"
        );
    }
}