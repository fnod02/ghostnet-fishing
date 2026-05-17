package de.iu.ghostnetfishing.dao;

import java.io.Serializable;
import java.util.List;

import de.iu.ghostnetfishing.model.Geisternetz;
import de.iu.ghostnetfishing.model.Person;
import jakarta.enterprise.context.RequestScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@RequestScoped
public class PersonDAO implements Serializable {

    @PersistenceContext(unitName = "GhostNetPU")
    private EntityManager em;

    @Transactional
    public Person findOrCreatePerson(String vorname, String nachname, String telefonnummer, String email) {
        try {
            return em.createQuery("SELECT p FROM Person p WHERE p.vorname = :v AND p.nachname = :n AND p.telefonnummer = :t AND p.email = :e", Person.class)
                    .setParameter("v", vorname)
                    .setParameter("n", nachname)
                    .setParameter("t", telefonnummer)
                    .setParameter("e", email)
                    .getSingleResult();

        } catch (jakarta.persistence.NoResultException ex) {
            Person p = new Person();
            p.setVorname(vorname);
            p.setNachname(nachname);
            p.setTelefonnummer(telefonnummer);
            p.setEmail(email);
            em.persist(p);
            return p;
        }

    }

    @Transactional
    public void save(Person person) {
        if (person.getId() == null) {
            em.persist(person);
        } else {
            em.merge(person);
        }
    }

    public Person findByEmail(String email) {
        try {
            return em.createQuery("SELECT p FROM Person p WHERE p.email = :e", Person.class)
                    .setParameter("e", email)
                    .getSingleResult();
        } catch (jakarta.persistence.NoResultException ex) {
            return null;
        }
    }

    public List<Person> findAll() {
        return em.createQuery("SELECT p FROM Person p", Person.class).getResultList();
    }

    @Transactional
    public void delete(Person person) {
        if (!em.contains(person)) {
            person = em.merge(person);
        }
        
        List<Geisternetz> netzeAsBerger = em.createQuery("SELECT g FROM Geisternetz g WHERE g.bergendePerson = :p", Geisternetz.class)
            .setParameter("p", person)
            .getResultList();

        for (Geisternetz g : netzeAsBerger) {
            g.setBergendePerson(null);
            g.setStatus(de.iu.ghostnetfishing.model.NetzStatus.GEMELDET);
            em.merge(g);
        }

        List<Geisternetz> netzeAsMelder = em.createQuery("SELECT g FROM Geisternetz g WHERE g.meldendePerson = :p", Geisternetz.class)
            .setParameter("p", person)
            .getResultList();

        for (Geisternetz g : netzeAsMelder) {
            g.setMeldendePerson(null);
            em.merge(g);
        }

        List<Geisternetz> netzeAsVerscholler = em.createQuery("SELECT g FROM Geisternetz g WHERE g.verschollendePerson = :p", Geisternetz.class)
            .setParameter("p", person)
            .getResultList();

        for (Geisternetz g : netzeAsVerscholler) {
            g.setVerschollendePerson(null);
            em.merge(g);
        }

        em.remove(person);
    }

}
