package com.neu.dao;

import java.sql.SQLException;

import org.junit.Test;

public class RegisterDaoTest {
	@Test
	public void getRegistCaseNumberTest() {
		String caseNumber;
		try {
			caseNumber = new RegisterDao().getRegistCaseNumber();
			System.out.println(caseNumber);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
}
