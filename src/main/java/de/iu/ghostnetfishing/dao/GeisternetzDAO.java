package de.iu.ghostnetfishing.dao;

import java.io.Serializable;
import java.util.List;

import de.iu.ghostnetfishing.model.Geisternetz;
import jakarta.enterprise.context.RequestScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@RequestScoped
public class GeisternetzDAO implements Serializable {

    @PersistenceContext(unitName = "GhostNetPU")
    private EntityManager em;

    @Transactional
    public void save(Geisternetz netz) {
        if (netz.getId() == null) {
            if (netz.getMeldendePerson() != null && netz.getMeldendePerson().getId() != null) {

                netz.setMeldendePerson(em.merge(netz.getMeldendePerson()));
            }
            if (netz.getBergendePerson() != null && netz.getBergendePerson().getId() != null) {
                netz.setBergendePerson(em.merge(netz.getBergendePerson()));
            }
            if (netz.getVerschollendePerson() != null && netz.getVerschollendePerson().getId() != null) {
                netz.setVerschollendePerson(em.merge(netz.getVerschollendePerson()));
            }

            em.persist(netz);
        } else {
            em.merge(netz);
        }

    }

    @Transactional
    public void delete(Geisternetz netz) {

        if (!em.contains(netz)) {
            netz = em.merge(netz);
        }
        em.remove(netz);

    }

    public List<Geisternetz> findAll() {
        return em.createQuery("SELECT g FROM Geisternetz g", Geisternetz.class).getResultList();
    }

    public boolean existsByStandort(String standort) {
        Long count = em.createQuery("SELECT COUNT(g) FROM Geisternetz g WHERE g.standort = :standort", Long.class)
                .setParameter("standort", standort)
                .getSingleResult();
        return count != null && count > 0;
    }

}
