package com.ejb.model;

import com.ejb.entities.Courses;
import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

@Stateless
public class CourseService {

    @PersistenceContext(unitName = "studRecPU") // Replace with your actual persistence unit name
    private EntityManager em;

    public void createCourse(Courses course) {
        em.persist(course);
    }

    public Courses findCourseById(Integer id) {
        return em.find(Courses.class, id);
    }

    public List<Courses> findAllCourses() {
        return em.createNamedQuery("Courses.findAll", Courses.class).getResultList();
    }

    public void updateCourse(Courses course) {
        em.merge(course);
    }

    public void deleteCourse(Courses course) {
        em.remove(em.merge(course)); // Merge to ensure it's in the managed state before removal
    }
}