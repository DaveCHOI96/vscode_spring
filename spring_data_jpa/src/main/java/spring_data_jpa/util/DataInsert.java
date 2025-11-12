package spring_data_jpa.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Timestamp;



public class DataInsert {
	
	public static void main(String[] args) {
		
		try {
			
			Class.forName("oracle.jdbc.OracleDriver");
			
			Connection conn = DriverManager.getConnection(
			  "jdbc:oracle:thin:@localhost:1521:XE",
			  "SPRINGJPA",
			  "SPRINGJPA"
			);
			
			String sql = " insert into posts values(hibernate_sequence.nextval, ?, ?, ?, ?)";
			
			PreparedStatement pstmt = conn.prepareStatement(sql);
			
			for (int i=10; i<756; i++) {
				pstmt.setString(1,"내용"+i);
				pstmt.setTimestamp(2, new Timestamp(System.currentTimeMillis()));
				pstmt.setString(3,"제목"+i);
				pstmt.setTimestamp(4, new Timestamp(System.currentTimeMillis()));
				pstmt.executeUpdate();
			}
			conn.commit();
			
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		
	}

}
