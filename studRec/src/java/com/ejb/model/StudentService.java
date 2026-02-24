package com.ejb.model;

import com.ejb.entities.Students; 
import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

@Stateless
public class StudentService {

    @PersistenceContext(unitName = "studRecPU")
    private EntityManager em;

    public StudentService() {
        // Default constructor
    }

    public Students find(Integer id) {
        return em.find(Students.class, id);
    }

    /**
     * @param student The Students entity to create.
     */
    public void create(Students student) {
        em.persist(student);
    }

    /**    
     * @param student The Students entity with updated data.
     * @return 
     */
    public Students edit(Students student) {
        System.out.println("Merging student: " + student.getId());
        return em.merge(student);        
    }
    /**
     * @param id The ID of the student to remove.
     */
    public void remove(Integer id) {
        Students student = em.find(Students.class, id);
        if (student != null) {
            em.remove(student);
        }
    }

    public List<Students> findAllStudents() {
        return em.createNamedQuery("Students.findAll", Students.class).getResultList();
    }
      
    public Students findStudentById(Integer id) {
        return em.find(Students.class, id);
    }

    public Students findByUsername(String username) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
            
}
