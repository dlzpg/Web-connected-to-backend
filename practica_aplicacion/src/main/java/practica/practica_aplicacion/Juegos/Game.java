package practica.practica_aplicacion.Juegos;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Game{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String title, genre, description, company, image;
    @Column(name = "release_year", nullable = false)
    private LocalDate year;
    private boolean newGame;

    public Game() {}
    
    public Game(String title, LocalDate year , String genre, String description, String company, String image){
        this.title = title;
        this.genre= genre;
        this.year = year;
        this.description = description;
        this.company = company;
        this.image= image;
        newGame();
    }

    //getters
    public Long getId(){
        return id;
    }
    public String getTitle(){
        return title;
    }
    public String getGenre(){
        return genre;
    }
    public LocalDate getYear(){
        return year;
    }
    public String getDescription(){
        return description;
    }
    public String getCompany(){
        return company;
    }
    public String getImage(){
        return image;
    }

    //setters
    public void setId(Long id){
        this.id=id;
    }
    public void setTitle(String title){
        this.title=title;
    }
    public void setGenre(String genre){
        this.genre=genre;
    }
    public void setYear(LocalDate year){
        this.year=year;
        newGame();
    }
    public void setDescription(String description){
        this.description= description;
    }
    public void setCompany(String company){
        this.company=company;
    }
    public void setImage(String image){
        this.image=image;
    }

    @Override
    public String toString(){
        return "Post id: " + id + "\n{Titulo: " + title + "\nGenero: " + genre + "\nDescripcion: " + description + "\nCompañia: " + company + "\nAño de Salida: " + year.toString() + "}";
    }

    public boolean isNewGame() {
        return newGame;
    }

    public void setNewGame(boolean newGame) {
        this.newGame = newGame;
    }
    public void newGame(){
        this.newGame = year.isAfter(LocalDate.now().minusMonths(3));
    }
}
