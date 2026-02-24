package com.war.controller;

import com.ejb.entities.Applications;
import com.ejb.entities.Courses;
import com.ejb.entities.Students;
import com.ejb.model.ApplicationService;
import com.ejb.model.CourseService;
import com.ejb.model.StudentService;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.enterprise.context.SessionScoped;
import javax.inject.Named;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import java.util.ArrayList;

@Named(value = "applicationController")
@SessionScoped // Use SessionScoped to retain selected data for editing
public class ApplicationController implements Serializable {

    @EJB
    private ApplicationService applicationService;
    @EJB
    private StudentService studentService;
    @EJB
    private CourseService courseService; // Inject your CourseService

    private Applications newApplication;
    private Applications selectedApplication;
    private List<Applications> applicationList;
    private List<Students> studentList;
    private List<Courses> courseList;

    private Integer selectedStudentId;
    private Integer selectedCourseId;

    private List<String> statusOptions;

    @PostConstruct
    public void init() {
        newApplication = new Applications();
        newApplication.setApplicationDate(new Date());
        loadApplications();
        loadStudents();
        loadCourses();

        statusOptions = new ArrayList<>();
        statusOptions.add("Pending");
        statusOptions.add("Approved");
        statusOptions.add("Rejected");
    }

    public void loadApplications() {
        applicationList = applicationService.findAllApplications();
    }

    public void loadStudents() {
        studentList = studentService.findAllStudents();
    }

    public void loadCourses() {
        courseList = courseService.findAllCourses();
    }

    public String submitApplication() {
        try {
            if (selectedStudentId != null) {
                Students student = studentService.findStudentById(selectedStudentId);
                newApplication.setStudentId(student);
            }
            if (selectedCourseId != null) {
                Courses course = courseService.findCourseById(selectedCourseId);
                newApplication.setCourseId(course);
            }

            applicationService.createApplication(newApplication);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Success", "Application submitted successfully!"));
            newApplication = new Applications();
            newApplication.setApplicationDate(new Date());
            selectedStudentId = null;
            selectedCourseId = null;
            loadApplications();
            return "applications?faces-redirect=true";
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Failed to submit application: " + e.getMessage()));
            return null;
        }
    }

    public Applications getSelectedApplication() {
        if (selectedApplication == null) {
            selectedApplication = new Applications(); // initialize to avoid null
        }
        return selectedApplication;
    }

    public String editApplication(Applications application) {
        this.selectedApplication = application;
        if (application.getStudentId() != null) {
            this.selectedStudentId = application.getStudentId().getId();
        } else {
            this.selectedStudentId = null;
        }
        if (application.getCourseId() != null) {
            this.selectedCourseId = application.getCourseId().getCourseId();
        } else {
            this.selectedCourseId = null;
        }
        return "editApplication.xhtml?faces-redirect=true";
    }

    public String updateApplication() {
        try {
            if (selectedStudentId != null) {
                Students student = studentService.findStudentById(selectedStudentId);
                selectedApplication.setStudentId(student);
            } else {
                selectedApplication.setStudentId(null);
            }
            if (selectedCourseId != null) {
                Courses course = courseService.findCourseById(selectedCourseId);
                selectedApplication.setCourseId(course);
            } else {
                selectedApplication.setCourseId(null);
            }

            applicationService.updateApplication(selectedApplication);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Success", "Application updated successfully!"));
            loadApplications();
            selectedApplication = null;
            selectedStudentId = null;
            selectedCourseId = null;
            return "applications?faces-redirect=true";
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Failed to update application: " + e.getMessage()));
            // Log for debugging
            return null;
        }
    }

    public String cancelUpdate() {
        selectedApplication = null;
        selectedStudentId = null;
        selectedCourseId = null;
        return "applications?faces-redirect=true";
    }

    public void deleteApplication(Applications application) {
        try {
            applicationService.deleteApplication(application);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Success", "Application deleted successfully!"));
            loadApplications();
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Failed to delete application: " + e.getMessage()));
        }
    }

    public Applications getNewApplication() {
        return newApplication;
    }

    public void setNewApplication(Applications newApplication) {
        this.newApplication = newApplication;
    }

    public void setSelectedApplication(Applications selectedApplication) {
        this.selectedApplication = selectedApplication;
    }

    public List<Applications> getApplicationList() {
        return applicationList;
    }

    public void setApplicationList(List<Applications> applicationList) {
        this.applicationList = applicationList;
    }

    public List<Students> getStudentList() {
        return studentList;
    }

    public void setStudentList(List<Students> studentList) {
        this.studentList = studentList;
    }

    public List<Courses> getCourseList() {
        return courseList;
    }

    public void setCourseList(List<Courses> courseList) {
        this.courseList = courseList;
    }

    public Integer getSelectedStudentId() {
        return selectedStudentId;
    }

    public void setSelectedStudentId(Integer selectedStudentId) {
        this.selectedStudentId = selectedStudentId;
    }

    public Integer getSelectedCourseId() {
        return selectedCourseId;
    }

    public void setSelectedCourseId(Integer selectedCourseId) {
        this.selectedCourseId = selectedCourseId;
    }

    public List<String> getStatusOptions() {
        return statusOptions;
    }

    public void setStatusOptions(List<String> statusOptions) {
        this.statusOptions = statusOptions;
    }
}
