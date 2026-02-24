package com.ejb.model;

import com.ejb.entities.Applications;
import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

@Stateless
public class ApplicationService {

    @PersistenceContext(unitName = "studRecPU") 
    private EntityManager em;

    public void createApplication(Applications application) {
        em.persist(application);
    }

    public Applications findApplicationById(Integer id) {
        return em.find(Applications.class, id);
    }

    public List<Applications> findAllApplications() {
        return em.createNamedQuery("Applications.findAll", Applications.class).getResultList();
    }

    public void updateApplication(Applications application) {
        em.merge(application);
    }

    public void deleteApplication(Applications application) {
        em.remove(em.merge(application)); // Merge to ensure it's in the managed state before removal
    }
}