package com.nour.film.entities;

import jakarta.persistence.*;
import java.util.Date;

@Entity
public class Film {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idFilm;
    private String titre;
    private Double budget;
    private Date dateSortie;

    public Film() {
    	super();
    }

    public Film(String titre, Double budget, Date dateSortie) {
        this.titre = titre;
        this.budget = budget;
        this.dateSortie = dateSortie;
    }

    @Override
    public String toString() {
        return "Film [idFilm=" + idFilm +
               ", titre=" + titre +
               ", budget=" + budget +
               ", dateSortie=" + dateSortie + "]";
    }

    public Long getIdFilm() { return idFilm; }
    public String getTitre() { return titre; }
    public Double getBudget() { return budget; }
    public Date getDateSortie() { return dateSortie; }

    public void setIdFilm(Long idFilm) { this.idFilm = idFilm; }
    public void setTitre(String titre) { this.titre = titre; }
    public void setBudget(Double budget) { this.budget = budget; }
    public void setDateSortie(Date dateSortie) { this.dateSortie = dateSortie; }
}
