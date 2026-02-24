package com.war.controller;

import com.ejb.entities.Students;
import com.ejb.model.LoginService; 
import java.io.Serializable;
import javax.ejb.EJB;
import javax.enterprise.context.SessionScoped;
import javax.inject.Named;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;

@Named("loginController")
@SessionScoped
public class LoginController implements Serializable {

    @EJB
    private LoginService loginService; // Correctly injecting LoginService

    private String username;
    private String password;
    private Students loggedInUser;

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public Students getLoggedInUser() { return loggedInUser; }

    public String login() {
        FacesContext context = FacesContext.getCurrentInstance();
        Students authenticatedStudent = loginService.authenticate(username, password);
        // The rest of your logic remains the same
        if (authenticatedStudent != null) {
            this.loggedInUser = authenticatedStudent;
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Login Successful!", null));
            return "/dashboard.xhtml?faces-redirect=true";
        } else {
            this.loggedInUser = null;
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Invalid username or password.", null));
            return null;
        }
    }

    public String logout() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        this.loggedInUser = null;
        return "/login.xhtml?faces-redirect=true";
    }

    public boolean isLoggedIn() {
        return loggedInUser != null;
    }

    public boolean isAdmin() {
        return loggedInUser != null && loggedInUser.getIsAdmin();
    }
}