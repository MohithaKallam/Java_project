package com.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.ejb.Stateless;

@Stateless
public class Register implements RemoteUser {
    
    @Override
    public void register(String name, String gender, String mobile, String email, String password) {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection conn = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system", "admin");

            PreparedStatement ps = conn.prepareStatement("INSERT INTO person (name, gender, mobile, email, password) VALUES (?, ?, ?, ?, ?)");
            ps.setString(1, name);
            ps.setString(2, gender);
            ps.setString(3, mobile);
            ps.setString(4, email);
            ps.setString(5, password);
            ps.execute();
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }
}
