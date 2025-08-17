package com.controller;

import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import com.model.RemoteUser;

@ManagedBean(name = "person", eager = true)
@SessionScoped
public class Person implements Serializable {
    private static final long serialVersionUID = 1L;

    @NotNull
    private String name;
    @NotNull
    private String gender;
    @NotNull
    private String mobile;
    @NotNull
    private String email;
    @NotNull
    private String password;

    private boolean registrationSuccess;
    private boolean registrationAttempted;

    @EJB(mappedName = "java:global/Project2/Register!com.model.RemoteUser")
    RemoteUser ru;

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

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

    public boolean isRegistrationSuccess() {
        return registrationSuccess;
    }

    public void setRegistrationSuccess(boolean registrationSuccess) {
        this.registrationSuccess = registrationSuccess;
    }

    public boolean isRegistrationAttempted() {
        return registrationAttempted;
    }

    public void setRegistrationAttempted(boolean registrationAttempted) {
        this.registrationAttempted = registrationAttempted;
    }

    public String registerUser() {
        registrationAttempted = true;
        try {
            // Validate input
            if (name == null || name.isEmpty() || gender == null || gender.isEmpty() ||
                mobile == null || mobile.isEmpty() || email == null || email.isEmpty() ||
                password == null || password.isEmpty()) {
                registrationSuccess = false;
                return "register?faces-redirect=true"; // Stay on the same page if validation fails
            }

            // Perform registration
            ru.register(name, gender, mobile, email, password);
            registrationSuccess = true;

            // Clear fields
            name = "";
            gender = "";
            mobile = "";
            email = "";
            password = "";

            // Redirect to success page
            return "successPage?faces-redirect=true";
        } catch (Exception e) {
            e.printStackTrace();
            registrationSuccess = false;
            return "register?faces-redirect=true"; // Stay on the same page if an exception occurs
        }
    }

    public void resetRegistrationStatus() {
        FacesContext.getCurrentInstance().getExternalContext().getFlash().setKeepMessages(true);
        registrationSuccess = false;
    }
}
