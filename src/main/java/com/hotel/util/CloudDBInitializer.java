package com.hotel.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class CloudDBInitializer {
    public static void main(String[] args) {
        String host = "gateway01.ap-southeast-1.prod.aws.tidbcloud.com";
        String port = "4000";
        String user = "369XhSWJK8SKCnU.root";
        String pass = "mMcu2WZEFsw53Inz";
        String dbName = "test";

        // TiDB / MySQL URL
        String url = "jdbc:mysql://" + host + ":" + port + "/" + dbName
                + "?sslMode=VERIFY_IDENTITY&enabledTLSProtocols=TLSv1.2,TLSv1.3";

        try {
            System.out.println("Connecting to TiDB Cloud...");
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(url, user, pass)) {
                System.out.println("Connected successfully!");

                String sql = "CREATE TABLE IF NOT EXISTS reservations (" +
                        "reservation_id INT AUTO_INCREMENT PRIMARY KEY, " +
                        "guest_name VARCHAR(255) NOT NULL, " +
                        "room_number INT NOT NULL, " +
                        "contact_number VARCHAR(20) NOT NULL, " +
                        "reservation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                        ")";

                try (Statement stmt = conn.createStatement()) {
                    stmt.execute(sql);
                    System.out.println("Table 'reservations' created (or already exists).");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
