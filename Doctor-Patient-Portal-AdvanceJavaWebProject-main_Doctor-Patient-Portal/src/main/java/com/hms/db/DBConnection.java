//package com.hms.db;
//
//import java.sql.Connection;
//import java.sql.DriverManager;
//
//public class DBConnection {
//
//	private static Connection conn;
//	
//	public static Connection getConn() {
//		
//		try {
//			
//			//step:1 for connection - load the driver class 
//			Class.forName("com.mysql.cj.jdbc.Driver");
//			
//			//step:2- create a connection
//			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospital","root","6049");
//			
//		} catch (Exception e) {
//			e.printStackTrace();
//			// TODO: handle exception
//		}
//		
//		return conn;
//	}
//}

//package com.hms.db;
//
//import java.sql.Connection;
//import java.sql.DriverManager;
//
//public class DBConnection {
//
//    private static Connection conn;
//
//    public static Connection getConn() {
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//            conn = DriverManager.getConnection(
//                "jdbc:mysql://localhost:3306/hospital",
//                "root",
//                "6049"
//            );
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return conn;
//    }
//}
//

package com.hms.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static Connection conn;

    public static Connection getConn() {
        try {
            System.out.println("🔥 DBConnection CALLED 🔥");

            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospital?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                "root",
                "6049"
            );

            System.out.println("✅ DATABASE CONNECTED SUCCESSFULLY");

        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }
}

