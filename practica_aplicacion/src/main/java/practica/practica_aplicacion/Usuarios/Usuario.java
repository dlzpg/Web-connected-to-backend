package practica.practica_aplicacion.Usuarios;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import practica.practica_aplicacion.Juegos.Game;

@Entity
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)   
    private Long id;

    private String email, userName, name, password, genre;
    @ManyToMany
    private List<Game> games = new ArrayList<Game>();
    
    private boolean admin = false;

    public Usuario() {}

    public Usuario(String email, String userName, String genre, String name, String password){
        this.email = email;
        this.genre = genre;
        this.userName = userName;
        this.password = password;
        this.name = name;
        isAdmin(email);
    }
    
    public Usuario(String email, String userName, String genre, String name, String password, ArrayList<Game> games){
        this(email, userName, genre, name, password);
        this.games = games;
    }

    public boolean validity(String password){
		return this.password.equals(password);
	}

    @Override
    public String toString(){
        return "Post id: " + id + "\n{Nombre: " + name +  "\nNombre de Usuario: " + userName + "\nGénero: " + genre + "\nEmail: " + email + "\nJuegos: " + getGameNames() + "}";
    }

    private String getGameNames(){
        String gamesName = "";
        for(int i = 0; i < games.size()-1; i++){
            gamesName+=games.get(i).getTitle() + ", ";
        }
        gamesName+=games.get(games.size()-1);
        return gamesName;
    }

    public String getEmail() {
        return email;
    }



    public void setEmail(String email) {
        this.email = email;
    }



    public String getUserName() {
        return userName;
    }



    public void setUserName(String userName) {
        this.userName = userName;
    }



    public String getName() {
        return name;
    }



    public void setName(String name) {
        this.name = name;
    }



    public String getPassword() {
        return password;
    }



    public void setPassword(String password) {
        this.password = password;
    }



    public String getGenre() {
        return genre;
    }



    public void setGenre(String genre) {
        this.genre = genre;
    }



    public List<Game> getGames() {
        return games;
    }

    public void setGames(List<Game> games) {
        this.games = games;
    }

    public Long getId() {
        return id;
    }



    public void setId(Long id) {
        this.id = id;
    }

    public void insertGame(Game game){
        if(!games.contains(game))
            games.add(game);
    }

    public void deleteGame(Game game){
        if(games.contains(game))
            games.remove(games.indexOf(game));
    }

    public boolean getAdmin() {
        return admin;
    }

    public void setAdmin(boolean admin) {
        this.admin = admin;
    }
    public void isAdmin(String mail){
        this.admin=mail.endsWith("@admin");
    }
}
