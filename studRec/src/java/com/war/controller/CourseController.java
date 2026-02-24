package com.war.controller;

import com.ejb.entities.Courses;
import com.ejb.model.CourseService;
import java.io.Serializable;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.enterprise.context.SessionScoped; // Changed to SessionScoped for better state management
import javax.inject.Named;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;

@Named(value = "courseController")
@SessionScoped // Changed to SessionScoped to retain course data across requests within a session
public class CourseController implements Serializable {

    @EJB
    private CourseService courseService;

    private Courses newCourse;
    private Courses selectedCourse;
    private List<Courses> courseList;

    @PostConstruct
    public void init() {
        newCourse = new Courses();
        loadCourses();
    }

    public void loadCourses() {
        courseList = courseService.findAllCourses();
    }

    public String addNewCourse() {
        try {
            courseService.createCourse(newCourse);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Success", "Course added successfully!"));
            newCourse = new Courses(); // Reset for new entry
            loadCourses(); // Refresh the list
            return "courses?faces-redirect=true"; // Redirect back to courses list
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Failed to add course: " + e.getMessage()));
            return null; // Stay on the same page
        }
    }

    public Courses getSelectedCourse() {
        if (selectedCourse == null) {
            selectedCourse = new Courses(); // or fetch it from DB/session
        }
        return selectedCourse; 
    }

    public String editCourse(Courses course) {
        this.selectedCourse = course;
        return "editCourse?faces-redirect=true";
    }

    public String updateCourse() {
        try {
            courseService.updateCourse(selectedCourse);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Success", "Course updated successfully!"));
            loadCourses(); // Refresh the list
            selectedCourse = null; // Clear selected course
            return "courses?faces-redirect=true"; // Redirect back to courses list
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Failed to update course: " + e.getMessage()));
            return null; // Stay on the same page
        }
    }

    public String cancelUpdate() {
        selectedCourse = null; // Clear selected course
        return "courses?faces-redirect=true"; // Redirect back to courses list
    }

    public void deleteCourse(Courses course) {
        try {
            courseService.deleteCourse(course);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Success", "Course deleted successfully!"));
            loadCourses(); // Refresh the list
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Failed to delete course: " + e.getMessage()));
        }
    }

    // Getters and Setters
    public Courses getNewCourse() {
        return newCourse;
    }

    public void setNewCourse(Courses newCourse) {
        this.newCourse = newCourse;
    }

    public void setSelectedCourse(Courses selectedCourse) {
        this.selectedCourse = selectedCourse;
    }

    public List<Courses> getCourseList() {
        return courseList;
    }

    public void setCourseList(List<Courses> courseList) {
        this.courseList = courseList;
    }

}