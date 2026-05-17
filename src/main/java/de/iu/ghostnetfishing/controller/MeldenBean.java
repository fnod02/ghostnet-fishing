package de.iu.ghostnetfishing.controller;

import java.io.Serializable;

import de.iu.ghostnetfishing.dao.GeisternetzDAO;
import de.iu.ghostnetfishing.dao.PersonDAO;
import de.iu.ghostnetfishing.model.Geisternetz;
import de.iu.ghostnetfishing.model.NetzStatus;
import de.iu.ghostnetfishing.model.Person;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

@Named
@RequestScoped
public class MeldenBean implements Serializable {

    @Inject
    private GeisternetzDAO geisternetzDAO;

    @Inject
    private PersonDAO personDAO;

    @Inject
    private AuthBean authBean;

    private boolean anonymMelden;

    private String standort;
    private Double groesse;

    @Size(max = 75, message = "Vorname darf maximal 75 Zeichen lang sein.")
    private String reporterVorname;

    @Size(max = 75, message = "Nachname darf maximal 75 Zeichen lang sein.")
    private String reporterNachname;

    @Size(max = 75, message = "Telefonnummer darf maximal 75 Zeichen lang sein.")
    private String reporterTelefonnummer;

    @Email(message = "Bitte eine gültige E-Mail-Adresse eingeben.", regexp = "^$|.+@.+")
    @Size(max = 75, message = "E-Mail darf maximal 75 Zeichen lang sein.")
    private String reporterEmail;

    public String melden() {
        if (geisternetzDAO.existsByStandort(standort)) {

            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
              "Ein Geisternetz an diesem exakten Standort wurde bereits gemeldet. Bitte überprüfe die Koordinaten.",
                "Ein Geisternetz an diesem exakten Standort wurde bereits gemeldet. Bitte überprüfe die Koordinaten."));
            return null;
        }

        Geisternetz netz = new Geisternetz();

        netz.setStandort(standort);
        netz.setGroesse(groesse);
        netz.setStatus(NetzStatus.GEMELDET);

        if (authBean.isLoggedIn() && !anonymMelden) {
            netz.setMeldendePerson(authBean.getLoggedInPerson());

        } else {

            if ((reporterVorname != null && !reporterVorname.trim().isEmpty())
                    || (reporterNachname != null && !reporterNachname.trim().isEmpty())) {
                Person person = personDAO.findOrCreatePerson(reporterVorname, reporterNachname, reporterTelefonnummer,
                        reporterEmail);
                netz.setMeldendePerson(person);
            }
        }

        geisternetzDAO.save(netz);

        return "dashboard?faces-redirect=true";
    }

    public boolean isAnonymMelden() {
        return anonymMelden;
    }

    public void setAnonymMelden(boolean anonymMelden) {
        this.anonymMelden = anonymMelden;
    }

    public String getStandort() {
        return standort;
    }

    public void setStandort(String standort) {
        this.standort = standort;
    }

    public Double getGroesse() {
        return groesse;
    }

    public void setGroesse(Double groesse) {
        this.groesse = groesse;
    }
    public String getReporterVorname() {
        return reporterVorname;
    }

    public void setReporterVorname(String reporterVorname) {
        this.reporterVorname = reporterVorname;
    }

    public String getReporterNachname() {
        return reporterNachname;
    }

    public void setReporterNachname(String reporterNachname) {
        this.reporterNachname = reporterNachname;
    }

    public String getReporterTelefonnummer() {
        return reporterTelefonnummer;
    }

    public void setReporterTelefonnummer(String reporterTelefonnummer) {
        this.reporterTelefonnummer = reporterTelefonnummer;
    }

    public String getReporterEmail() {
        return reporterEmail;
    }
    public void setReporterEmail(String reporterEmail) {
        this.reporterEmail = reporterEmail;
    }
}
