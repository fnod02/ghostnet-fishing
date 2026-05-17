package de.iu.ghostnetfishing.model;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "Person")
public class Person implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(max = 75, message = "Der Vorname darf maximal 75 Zeichen lang sein.")
    private String vorname;

    @Size(max = 75, message = "Der Nachname darf maximal 75 Zeichen lang sein.")
    private String nachname;

    @Size(max = 75, message = "Die Telefonnummer darf maximal 75 Zeichen lang sein.")
    private String telefonnummer;

    @Column(unique = true)
    @Email(message = "Bitte eine gültige E-Mail-Adresse eingeben.")
    @Size(max = 75, message = "Die E-Mail Adresse darf maximal 75 Zeichen lang sein.")
    private String email;

    private String passwort;

    public Person() {}

    public String getFullName() {
        String fName = (vorname != null) ? vorname.trim() : "";
        String lName = (nachname != null) ? nachname.trim() : "";
        if (fName.isEmpty() && lName.isEmpty()) return "Anonym";
        return (fName + " " + lName).trim();
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getVorname() {
        return vorname;
    }
    public void setVorname(String vorname) {
        this.vorname = vorname;
    }
    public String getNachname() {
        return nachname;
    }
    public void setNachname(String nachname) {
        this.nachname = nachname;
    }
    public String getTelefonnummer() {
        return telefonnummer;
    }
    public void setTelefonnummer(String telefonnummer) {
        this.telefonnummer = telefonnummer;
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
}
