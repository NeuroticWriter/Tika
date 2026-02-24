package com.ejb.model;

import com.ejb.entities.Students; 
import javax.ejb.Stateless;
import javax.persistence.EntityManager; 
import javax.persistence.NoResultException; 
import javax.persistence.PersistenceContext; 

@Stateless
public class LoginService {

    @PersistenceContext(unitName = "studRecPU") 
    private EntityManager em;

    public Students authenticate(String username, String password) {
        try {
            return em.createNamedQuery("Students.findByUsernameAndPassword", Students.class)
                     .setParameter("username", username)
                     .setParameter("password", password)
                     .getSingleResult();
        } catch (NoResultException e) {
            return null; 
        }
    }

    public Students findStudentById(Integer id) {
        return em.find(Students.class, id);
    }
    
}