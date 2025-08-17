package com.controller;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.faces.application.FacesMessage;
import java.io.Serializable;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@ManagedBean(name="loginBean",eager=true)

@SessionScoped
public class LoginBean implements Serializable {

    private static final long serialVersionUID = 1L;
    private String email;
    private String password;
    private boolean loginAttempted = false;
    private boolean loginSuccess = false;

    // Getters and setters for email and password

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isLoginAttempted() {
        return loginAttempted;
    }

    public boolean isLoginSuccess() {
        return loginSuccess;
    }

    public void setLoginAttempted(boolean loginAttempted) {
        this.loginAttempted = loginAttempted;
    }

    public void setLoginSuccess(boolean loginSuccess) {
        this.loginSuccess = loginSuccess;
    }

    public String signIn() {
        loginAttempted = true; // Set flag to indicate login attempt
        loginSuccess = checkUserInDatabase(email, password);

        if (loginSuccess) {
            resetLoginStatus(); // Reset login status after successful login
            return "welcome?faces-redirect=true"; // Redirect to welcome.xhtml
        } else {
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage( null));
            return null; // Stay on the current page
        }
    }

    private boolean checkUserInDatabase(String email, String password) {
        String sql = "SELECT * FROM person WHERE email = ? AND password = ?";
        try (Connection connection = DatabaseUtils.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, email);
            statement.setString(2, password);

            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next(); // If a result is found, user is valid
            }

        } catch (SQLException e) {
            e.printStackTrace(); // Handle the exception properly in real applications
            return false;
        }
    }

    public void resetLoginStatus() {
        // Reset fields and status
        email = "";
        password = "";
        loginAttempted = false;
        loginSuccess = false;
    }
}
