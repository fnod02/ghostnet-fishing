package de.iu.ghostnetfishing.controller;

import java.io.Serializable;
import java.util.List;

import de.iu.ghostnetfishing.dao.PersonDAO;
import de.iu.ghostnetfishing.model.Person;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@ViewScoped
public class BenutzerBean implements Serializable {

    @Inject
    private PersonDAO personDAO;

    @Inject
    private AuthBean authBean;

    private List<Person> personen;
    private Person selectedPerson;
    
    // Die beiden Variablen sind nur für die Benutzerverwaltung falls die Daten geändert werden sollen
    private Person newPerson;
    private String newPassword;

    @PostConstruct
    public void init() {
        if (!authBean.isLoggedIn()) {
            return; 
        }
        loadPersonen();
        newPerson = new Person();
    }

    public void loadPersonen() {
        personen = personDAO.findAll();
    }

    public void prepareCreate() {
        this.newPerson = new Person();
    }

    public void saveNewPerson() {
        try {
            if (personDAO.findByEmail(newPerson.getEmail()) != null) {
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
                        "Fehler", "E-Mail bereits verwendet."));
                return;
            }
            newPerson.setPasswort(authBean.hashPassword(newPerson.getPasswort()));
            personDAO.save(newPerson);
            loadPersonen();
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO,
                    "Erfolg", "Nutzer erfolgreich angelegt."));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Fehler", "Nutzer konnte nicht angelegt werden: " + e.getMessage()));
        }
    }

    public void prepareChangePassword(Person person) {
        this.selectedPerson = person;
        this.newPassword = "";
    }

    public void changePassword() {
        if (selectedPerson != null && newPassword != null && !newPassword.trim().isEmpty()) {
            selectedPerson.setPasswort(authBean.hashPassword(newPassword));
            personDAO.save(selectedPerson);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO,
                    "Erfolg", "Passwort aktualisiert."));
        }
    }

    public void deletePerson(Person person) {
        try {
            personDAO.delete(person);
            loadPersonen();
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO,
                    "Erfolg", "Nutzer gelöscht."));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Fehler", "Fehler beim Löschen des Nutzers: " + e.getMessage()));
        }

    }

    public List<Person> getPersonen() {
        return personen;
    }

    public void setPersonen(List<Person> personen) {
        this.personen = personen;
    }

    public Person getSelectedPerson() {
        return selectedPerson;
    }

    public void setSelectedPerson(Person selectedPerson) {
        this.selectedPerson = selectedPerson;
    }

    public Person getNewPerson() {
        return newPerson;
    }

    public void setNewPerson(Person newPerson) {
        this.newPerson = newPerson;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }










}
