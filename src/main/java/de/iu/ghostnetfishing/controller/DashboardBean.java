package de.iu.ghostnetfishing.controller;

import java.io.Serializable;
import java.util.List;
import java.util.stream.Collectors;

import de.iu.ghostnetfishing.dao.GeisternetzDAO;
import de.iu.ghostnetfishing.model.Geisternetz;
import de.iu.ghostnetfishing.model.NetzStatus;
import de.iu.ghostnetfishing.model.Person;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@ViewScoped
public class DashboardBean implements Serializable {

    @Inject
    private GeisternetzDAO geisternetzDAO;

    @Inject
    private AuthBean authBean;

    private List<Geisternetz> allNetze;
    private List<Geisternetz> netze;

    private String selectedFilter = "ALLE";

    @PostConstruct
    public void init() {
        loadNetze();
    }

    private void loadNetze() {
        allNetze = geisternetzDAO.findAll();
        applyFilter();
    }

    public void applyFilter() {
        if ("ALLE".equals(selectedFilter)) {
            netze = allNetze;
        } else {
            NetzStatus filterStatus = NetzStatus.valueOf(selectedFilter);
            netze = allNetze.stream()
                    .filter(n -> n.getStatus() == filterStatus)
                    .collect(Collectors.toList());
        }

    }

    public void bergungEintragenDirekt(Geisternetz netz) {
        if (netz != null && authBean.isLoggedIn()) {
            Person loggedInPerson = authBean.getLoggedInPerson();
            
            if (netz.getMeldendePerson() != null && netz.getMeldendePerson().getId().equals(loggedInPerson.getId())) {
                netz.setBergendePerson(netz.getMeldendePerson());
            } else {
                netz.setBergendePerson(loggedInPerson);
            }
            
            netz.setStatus(NetzStatus.BERGUNG_BEVORSTEHEND);
            geisternetzDAO.save(netz);
            loadNetze();
        }
    }
    public void markAsGeborgen(Geisternetz netz) {
        netz.setStatus(NetzStatus.GEBORGEN);
        geisternetzDAO.save(netz);
        loadNetze();
    }

    public void freigeben(Geisternetz netz) {
        netz.setBergendePerson(null);
        netz.setStatus(NetzStatus.GEMELDET);
        geisternetzDAO.save(netz);
        loadNetze();
    }

    public void eintragenAlsVerschollenDirekt(Geisternetz netz) {
        if (netz != null && authBean.isLoggedIn()) {
            Person loggedInPerson = authBean.getLoggedInPerson();

            if (netz.getMeldendePerson() != null && netz.getMeldendePerson().getId().equals(loggedInPerson.getId())) {
                netz.setVerschollendePerson(netz.getMeldendePerson());
            } else if (netz.getBergendePerson() != null
                    && netz.getBergendePerson().getId().equals(loggedInPerson.getId())) {
                netz.setVerschollendePerson(netz.getBergendePerson());
            } else {
                netz.setVerschollendePerson(loggedInPerson);
            }

            netz.setStatus(NetzStatus.VERSCHOLLEN);
            geisternetzDAO.save(netz);
            loadNetze();
        }

    }

    public void deleteNetz(Geisternetz netz) {
        geisternetzDAO.delete(netz);
        loadNetze();
    }

    public List<Geisternetz> getNetze() {
        return netze;
    }

    public void setNetze(List<Geisternetz> netze) {
        this.netze = netze;
    }

    public String getSelectedFilter() {
        return selectedFilter;
    }

    public void setSelectedFilter(String selectedFilter) {
        this.selectedFilter = selectedFilter;
    }

}
