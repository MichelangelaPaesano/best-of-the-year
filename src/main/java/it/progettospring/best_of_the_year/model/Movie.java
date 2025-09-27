package it.progettospring.best_of_the_year.model;

public class Movie {
    private int id; 
    private String titolo;

    public Movie (int id, String titolo) {
        this.id = id;
        this.titolo = titolo;
    }

    public int  getId() {
        return id;
    }

    public String getTitolo () {
        return titolo;

    }
}
