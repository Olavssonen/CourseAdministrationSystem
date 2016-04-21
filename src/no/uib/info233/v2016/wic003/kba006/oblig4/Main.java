package no.uib.info233.v2016.wic003.kba006.oblig4;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String host = "bigfoot.uib.no";
		String dbName = "gr8_16";
		int port = 3306;
		String mySqlUrl = "jdbc:mysql://" + host + ":" + port + "/" + dbName;
		System.out.println(mySqlUrl);
 
		try {
			Class.forName("com.mysql.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// TODO: handle exception
			System.out.println("Feil i lasting av jdbc-driver" + e);
		}
		System.out.println("yo");

		Properties userInfo = new Properties();
		userInfo.put("user", "i233_16_gr8");
		userInfo.put("password", "lgkhsf");

		Connection conn = null;

		try {
			conn = DriverManager.getConnection(mySqlUrl, userInfo);
		} catch (Exception e) {
			System.out.println("Feil i oppkobling");
			e.printStackTrace();
			// TODO: handle exception
			return;
		}
		if (conn != null) {
			System.out.println("Oppkobling OK.");
		} else {
			System.out.println("Kunne ikke koble opp");
		}
		
	}

}
