package de.iu.ghostnetfishing.model;

import java.io.Serializable;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "Geisternetz")
public class Geisternetz implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Bitte gebe einen Standort an.")
    @Size(max = 75, message = "Der Standort darf maximal 75 Zeichen lang sein.")
    private String standort;

    @NotNull(message = "Bitte gebe eine Größe des Geisternetzes an.")
    @Positive(message = "Die Größe muss größer als 0 sein.")
    private Double groesse;

    @Enumerated(EnumType.STRING)
    private NetzStatus status;

    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinColumn(name = "meldende_person_id")
    private Person meldendePerson;

    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinColumn(name = "bergende_person_id")
    private Person bergendePerson;

    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinColumn(name = "verschollende_person_id")
    private Person verschollendePerson;

    public Geisternetz() {}
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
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
    public NetzStatus getStatus() {
        return status;
    }
    public void setStatus(NetzStatus status) {
        this.status = status;
    }
    public Person getMeldendePerson() {
        return meldendePerson;
    }
    public void setMeldendePerson(Person meldendePerson) {
        this.meldendePerson = meldendePerson;
    }
    public Person getBergendePerson() {
        return bergendePerson;
    }
    public void setBergendePerson(Person bergendePerson) {
        this.bergendePerson = bergendePerson;
    }
    public Person getVerschollendePerson() {
        return verschollendePerson;
    }
    public void setVerschollendePerson(Person verschollendePerson) {
        this.verschollendePerson = verschollendePerson;
    }
}
