package it.progettospring.best_of_the_year.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import it.progettospring.best_of_the_year.model.Movie; 
import it.progettospring.best_of_the_year.model.Song; 


@Controller
public class HomeController {
    
    @GetMapping("/") 
        public String home(Model model) {
            model.addAttribute("nome", "Michelangela");
            return "index";
        }
    
    //CREO METODO PRIVATO PER RESTITUIRE UNA LISTA DI OGGETTI TIPO MOVIE
    private List<Movie> getBestMovies() {
        List<Movie> film = new ArrayList<>();
        film.add(new Movie (1, "Twilight"));
        film.add(new Movie (2, "Pirati Dei Caraibi"));
        film.add(new Movie(3, "The Nightmare before Christmas"));
        return film;
    }

    //Adesso uso GetMapping per preparare la view 
    @GetMapping("/movies")
    public String moviesPage (Model model) {
        List<Movie> film = getBestMovies();

        String titoliFilm = "";
        for (int i = 0; i < film.size(); i++) {
            titoliFilm += film.get(i).getTitolo();
            if (i < film.size() - 1) { 
                titoliFilm += ",";

            }
        }
        model.addAttribute("moviesTitles", titoliFilm);
        return "movies";
    }

    //CREO METODO PRIVATO PER LE CANZONI
    private List<Song> getBestSongs() {
        List<Song> canzone = new ArrayList<>();
        canzone.add(new Song (1, "You're never over"));
        canzone.add(new Song (2, "Mockingbird"));
        canzone.add(new Song (3, "When I'm gone"));
        return canzone;
    }

    //GetMapping per preparare la view
    @GetMapping("/songs")
    public String songsPage(Model model) {
        List<Song> canzone = getBestSongs();

        String titoliCanzoni = "";
        for (int i = 0; i < canzone.size(); i++) {
            titoliCanzoni += canzone.get(i).getTitolo();
            if (i < canzone.size() - 1) {
                titoliCanzoni += ",";

            }
        }
        model.addAttribute("songsTitles", titoliCanzoni);
        return "songs";
    }

      //metodo tramite id
    @GetMapping("/movies/{id}")
    public String moviesById (@PathVariable("id") int id, Model model) {
        List<Movie> film = getBestMovies();
        for (Movie m : film) {
            if (m.getId() == id) {
                model.addAttribute("title", m.getTitolo());
                break;
                }
        }
            return "moviedetails";

        }
    
    @GetMapping("/songs/{id}")
    public String songsById (@PathVariable("id") int id, Model model) {
        List<Song> canzone = getBestSongs();
        for (Song s : canzone) {
            if (s.getId() == id) {
                model.addAttribute("title", s.getTitolo());
                break;
                }
        }
            return "songdetails";

        }
    
    
    
    
}

