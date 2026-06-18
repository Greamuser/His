package com.neu.utils;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DataBase {
	private static String DRIVER = null;
	private static String URL = null;
	private static String USER = null;
	private static String PASSWORD = null;
	static {
		InputStream in = DataBase.class.getClassLoader().getResourceAsStream("dbconfig.properties");
		if (in == null) {
			throw new RuntimeException("未找到 dbconfig.properties 文件！"
					+ "请将 src/main/resources/dbconfig.example.properties 复制为 dbconfig.properties 并修改数据库连接信息。");
		}
		Properties p = new Properties();
		try {
			p.load(in);
			
			DRIVER = (String) p.getProperty("DRIVER");
			URL = (String) p.getProperty("URL");
			USER = (String) p.getProperty("USER");
			PASSWORD = (String) p.getProperty("PASSWORD");
			
			Class.forName(DRIVER);
		} catch (Exception e) {
			throw new RuntimeException("加载数据库配置失败：" + e.getMessage(), e);
		} finally {
			try {
				in.close();
			} catch (Exception e) {
				// ignore
			}
		}
	}
	public static Connection getConn() {
		Connection conn = null;
		try {
			conn = DriverManager.getConnection(URL, USER, PASSWORD);
		} catch (SQLException e) {
			System.err.println("数据库连接错误");
			e.printStackTrace();
		}
		return conn;
	}
}