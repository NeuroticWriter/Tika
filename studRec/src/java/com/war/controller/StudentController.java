package com.war.controller;

import com.ejb.model.StudentService;
import com.ejb.entities.Students;
import com.war.utils.PasswordHasher;
import java.io.Serializable;
import java.util.List;
import javax.ejb.EJB;
import javax.enterprise.context.SessionScoped;
import javax.inject.Named;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;

@Named(value = "studentController")
@SessionScoped
public class StudentController implements Serializable {

    @EJB
    private StudentService studentService;
    private List<Students> allStudents;
    private Students currentStudent;
    private Integer studentId;

    public StudentController() {
        // Constructor - currentStudent is typically initialized by prepareCreate/initEditStudent
    }

    public void initEditStudent() {
        FacesContext fc = FacesContext.getCurrentInstance();
        String studentIdParam = fc.getExternalContext().getRequestParameterMap().get("studentId");
        if (studentIdParam != null) {
            try {
                studentId = Integer.parseInt(studentIdParam);
                currentStudent = studentService.find(studentId);
            } catch (NumberFormatException e) {
                // handle error
            }
        }
    }

    public List<Students> getAllStudents() {
        if (allStudents == null) {
            allStudents = studentService.findAllStudents();
        }
        return allStudents;
    }

    // --- Getters and Setters ---
    public Students getCurrentStudent() {
        if (currentStudent == null) {
            currentStudent = new Students();
        }
        return currentStudent;
    }

    public void setCurrentStudent(Students currentStudent) {
        this.currentStudent = currentStudent;
    }

    public Integer getStudentId() {
        return studentId;
    }

    public void setStudentId(Integer studentId) {
        this.studentId = studentId;
    }

    // --- CRUD Action Methods ---
    public String prepareCreate() {
        currentStudent = new Students();
        currentStudent.setIsAdmin(false);
        return "/addStudent.xhtml?faces-redirect=true";
    }

    public String prepareEdit(Students student) {
        this.currentStudent = studentService.find(student.getId());
        this.studentId = student.getId();
        return "/editStudent.xhtml?faces-redirect=true&studentId=" + student.getId();
    }

    public String saveStudent() {
        FacesContext context = FacesContext.getCurrentInstance();
        try {
            if (currentStudent.getId() == null) {
                String plainPassword = currentStudent.getPassword();
                if (plainPassword != null && !plainPassword.isEmpty()) {
                    currentStudent.setPassword(PasswordHasher.hashPassword(plainPassword));
                } else {
                    context.addMessage("password", new FacesMessage(FacesMessage.SEVERITY_ERROR, "Password is required for new student.", null));
                    return null;
                }
                studentService.create(currentStudent);
                // Moved success message to Flash scope to survive redirect
                context.getExternalContext().getFlash().setKeepMessages(true); // Keep messages across redirect
                context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Student created successfully!", null));
            } 
            else {
                Students existingStudent = studentService.find(currentStudent.getId());

                if (existingStudent == null) {
                    context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error: Student with ID " + currentStudent.getId() + " not found for update.", null));
                    return null;
                }

                // Manually copy fields
                existingStudent.setName(currentStudent.getName());
                existingStudent.setEmail(currentStudent.getEmail());
                existingStudent.setAddress(currentStudent.getAddress());
                existingStudent.setCity(currentStudent.getCity());
                existingStudent.setState(currentStudent.getState());
                existingStudent.setPhone(currentStudent.getPhone());

                // Password is untouched unless user gives new one
                String newPasswordInput = currentStudent.getPassword();
                if (newPasswordInput != null && !newPasswordInput.isEmpty()) {
                    existingStudent.setPassword(PasswordHasher.hashPassword(newPasswordInput));
                }

                studentService.edit(existingStudent);  // Merge managed object

                context.getExternalContext().getFlash().setKeepMessages(true);
                context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO,
                        "Student updated successfully!", null));
            }

            allStudents = null; // Clear the cache so it reloads on dashboard

            return "/dashboard.xhtml?faces-redirect=true";

        } catch (Exception e) {
            e.printStackTrace();
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error saving student: " + e.getMessage(), null));
            return null; // Stay on the current page to display the error message
        }
    }

    public String deleteStudent(Integer studentId) {
        FacesContext context = FacesContext.getCurrentInstance();
        try {
            studentService.remove(studentId);
            allStudents = null;
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Student deleted successfully!", null));
        } catch (Exception e) {
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error deleting student: " + e.getMessage(), null));
            // Keep this for debugging
        }
        return null;
    }

    public String cancel() {
        currentStudent = null;
        studentId = null;
        return "/dashboard.xhtml?faces-redirect=true";
    }
}