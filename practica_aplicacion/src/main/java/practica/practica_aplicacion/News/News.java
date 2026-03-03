package practica.practica_aplicacion.News;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import practica.practica_aplicacion.Juegos.Game;
import practica.practica_aplicacion.Usuarios.Usuario;

@Entity
public class News{

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @ManyToOne
    private Usuario user;
    @ManyToOne
    private Game realGame;
    private String title, game, company, content, photo;
    @Column(name = "release_date")
    private LocalDate year;

    public News() {}

    public News (String title, LocalDate year, String game, String company, String content, String photo) {
        this.title = title;
        this.game = game;
        this.company = company;
        this.year = year;
        this.content = content;
        this.photo=photo;
    }

    public News (String title, LocalDate year, String game, String company, String content, String photo, Usuario usuario) {
        this(title, year, game, company, content, photo);
        this.user = usuario;
    }
    
    public News (String title, LocalDate year, String game, String company, String content, String photo, Usuario usuario, Game realGame) {
        this(title, year, game, company, content, photo, usuario);
        this.realGame = realGame;
    }

    public String getTitle(){
        return this.title;
    }
    public LocalDate getYear(){
        return year;
    }
    public String getGame() {
        return game;
    }
    public String getCompany() {
        return company;
    }
    public String getContent(){
        return this.content;
    }
    public String getPhoto(){
        return this.photo;
    }
    public Long getId() {
        return this.id;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public void setYear(LocalDate year){
        this.year = year;
    }

    public void setGame(String game){
        this.game = game;
    }
    public void setContent(String content) {
        this.content = content;
    }
    
    public void setCompany(String company){
        this.company = company;
    }
    public void setPhoto(String photo){
        this.photo = photo;
    }
    public void setId(Long id) {
        this.id = id;
    }


    @Override
    public String toString(){
        return "Post id: " + id + "\n{Titulo: " + title + "\nAño de publicación: " + year.toString() + "\nCompañia: " + company + "\nJuego: " + game + "\nContenido:" + content + "\nPhoto:" + photo + "}";
    }

    public Usuario getUser() {
        return user;
    }

    public void setUser(Usuario user) {
        this.user = user;
    }

    public Game getRealGame() {
        return realGame;
    }

    public void setRealGame(Game realGame) {
        this.realGame = realGame;
    }
}
