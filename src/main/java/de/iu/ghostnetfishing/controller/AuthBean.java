package de.iu.ghostnetfishing.controller;

import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import de.iu.ghostnetfishing.dao.PersonDAO;
import de.iu.ghostnetfishing.model.Person;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@SessionScoped
public class AuthBean implements Serializable {

    @Inject
    private PersonDAO personDAO;

    private Person loggedInPerson;

    private String email;
    private String passwort;

    private Person newPerson = new Person();

    public String login() {
        Person p = personDAO.findByEmail(email);
        if (p != null && p.getPasswort() != null && p.getPasswort().equals(hashPassword(passwort))) {
            loggedInPerson = p;
            return "dashboard?faces-redirect=true";
        }
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
                "Login fehlgeschlagen", "E-Mail oder Passwort falsch."));
        return null;
    }

    public String logout() {
        loggedInPerson = null;
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "index?faces-redirect=true";
    }

    public String register() {
        try {
            if (personDAO.findByEmail(newPerson.getEmail()) != null) {
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
                        "Fehler", "Diese E-Mail wurde bereits verwendet."));
                return null;
            }
            newPerson.setPasswort(hashPassword(newPerson.getPasswort()));
            personDAO.save(newPerson);
            
            loggedInPerson = newPerson;
            newPerson = new Person();
            
            return "dashboard?faces-redirect=true";
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Fehler bei der Registrierung", e.getMessage()));
            return null;
        }

    }

    public boolean isLoggedIn() {
        return loggedInPerson != null;
    }

    //SHA Hashing für die Passwörter, die hauptsache für mich war, dass die Passwörter nicht im Klartext gespeichert werden.
    public String hashPassword(String clearText) {
        if (clearText == null) return null;
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(clearText.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 Algorithmus nicht gefunden", e);
        }

    }

    public Person getLoggedInPerson() {
        return loggedInPerson;
    }

    public void setLoggedInPerson(Person loggedInPerson) {
        this.loggedInPerson = loggedInPerson;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswort() {
        return passwort;
    }

    public void setPasswort(String passwort) {
        this.passwort = passwort;
    }

    public Person getNewPerson() {
        return newPerson;
    }
    public void setNewPerson(Person newPerson) {
        this.newPerson = newPerson;
    }

}
