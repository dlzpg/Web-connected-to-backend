package practica.practica_aplicacion.BD;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import practica.practica_aplicacion.Juegos.Game;
import practica.practica_aplicacion.Juegos.GamesRepository;
import practica.practica_aplicacion.News.News;
import practica.practica_aplicacion.News.NewsRepository;
import practica.practica_aplicacion.Usuarios.UserRepository;
import practica.practica_aplicacion.Usuarios.Usuario;

@Component
@Profile("local")
public class DataBasePopulator {
    @Autowired
    private GamesRepository gamesRepository;

    @Autowired
    private NewsRepository newsRepository;

    @Autowired
    private UserRepository userRepository;

    Usuario admin = new Usuario("admin@soyadmin.es", "Admin", "aventura", "Admin", "1234");
    Game juegoAdmin = new Game("Hollow Knight", LocalDate.of(2017, 2, 24), "accion", "El mejor metroidvania de la historia", "Team Cherry", "https://ksr-ugc.imgix.net/assets/020/108/042/722ae9a8bcadd5ca2b87b687d341d8a8_original.jpg?ixlib=rb-4.1.0&w=700&fit=max&v=1517649022&auto=format&frame=1&q=92&s=3482d105f812928f8052ecdaf66033ce");

    @PostConstruct
    public void populateDB(){
        gamesRepository.saveAll(
                Arrays.asList(
                    new Game("Elden Ring", LocalDate.of(2022, 2, 25), "accion", "El mejor souls de la historia", "FromSoftware", "https://i.ytimg.com/vi/E3Huy2cdih0/sddefault.jpg"),
                    juegoAdmin,
                    new Game("Sekiro: Shadows Die Twice", LocalDate.of(2019, 3, 22), "accion", "Imposible que no te guste", "FromSoftware", "https://img.asmedia.epimg.net/resizer/v2/MINCNXPZGBKJTLOB64HSBJYV4M.jpg?auth=d475ab1d5cfcd7a0902d1807094d74badede6335a848c46be2305883308143d1&width=1472&height=828&smart=true"),
                    new Game("Dark Souls 3", LocalDate.of(2016, 3, 24), "accion", "El segundo mejor souls de la historia", "FromSoftware", "https://cdn.akamai.steamstatic.com/steam/apps/374320/capsule_616x353.jpg?t=1700587390"),
                    new Game("Hades", LocalDate.of(2018, 12, 6), "accion", "Muy buen juego de mazmorras de accion", "Supergiant Games", "https://noespaisparafrikis.com/wp-content/uploads/2021/08/analisis-hades-PS5-portada.jpg"),
                    new Game("Lethal Company", LocalDate.of(2023, 10, 9), "suspense", "Buen juego cooperativo para jugar con amigos", "Zeekerss", "https://cdn.akamai.steamstatic.com/steam/apps/1966720/header.jpg?t=1700231592"),
                    new Game("Alan Wake 2", LocalDate.of(2023, 10, 27), "suspense", "Buen juego policiaco sobre un caso de asesinato", "Remedy Entertainment", "https://cdn2.unrealengine.com/egs-alanwake2-remedyentertainment-g1c-00-1920x1080-cc2e0448df74.jpg?h=270&quality=medium&resize=1&w=480"),
                    new Game("Little Nightmares", LocalDate.of(2017, 4, 28), "suspense", "Buen juego experimental con buenos puzzles", "Tarsier Studios", "https://cdn.akamai.steamstatic.com/steam/apps/424840/capsule_616x353.jpg?t=1701889428"),
                    new Game("Alien: Isolation", LocalDate.of(2014, 10, 6), "suspense", "Muy buen juego de suspense, ha envejecido muy bien para tener 10 años", "The Creative Assembly", "https://assets.nintendo.com/image/upload/c_fill,w_1200/q_auto:best/f_auto/dpr_2.0/ncom/software/switch/70010000020818/12e8099c149a839a3a1e9255e65a9857629017fc6cd36e74cfc4a2f4f4c2e5c8"),
                    new Game("Phasmofobia", LocalDate.of(2020, 9, 4), "suspense", "Si quieres darte un par de sustos con tus amigos, este es el juego que buscas", "Kinetic Games", "https://elcomercio.pe/resizer/HZF9doywRznakgd74Syrze0wF_8=/1200x800/smart/filters:format(jpeg):quality(75)/cloudfront-us-east-1.images.arcpublishing.com/elcomercio/ASGS2UL7HJEK5DXPLV7Q53R75E.jpg"),
                    new Game("Resident Evil VII", LocalDate.of(2017, 1, 24), "miedo", "Uno de los mejores juegos de teror de la historia", "Capcom", "https://static-abcblogs.abc.es/wp-content/uploads/sites/97/2018/04/resident-evil-7-biohazard-en-espanol-D_NQ_NP_990715-MLA26546800369_122017-F.jpg"),
                    new Game("Outlast 2", LocalDate.of(2017, 4, 24), "miedo", "Mítico juego de terror que inicio los juegos de terror psicológico", "Red Barrels", "https://www.nintendo.com/eu/media/images/10_share_images/games_15/nintendo_switch_download_software_1/H2x1_NSwitchDS_Outlast2_image1600w.jpg"),
                    new Game("Silent Hill 2", LocalDate.of(2001, 9, 24), "miedo", "El precursor de los juegos de terror", "Konami", "https://www.mundodeportivo.com/alfabeta/hero/2023/09/silent-hill-2-remake.1695018740.7956.jpg?width=1200"),
                    new Game("Visage", LocalDate.of(2018, 10, 2), "miedo", "El primer juego de terror ultra-realista", "SadSquare Studio", "https://cdn.akamai.steamstatic.com/steam/apps/594330/header.jpg?t=1607559678"),
                    new Game("Resident Evil 4", LocalDate.of(2005, 1, 11), "miedo", "Uno de los mejores shooter de terror de la historia", "Capcom", "https://fs-prod-cdn.nintendo-europe.com/media/images/10_share_images/games_15/nintendo_switch_download_software_1/H2x1_NSwitchDS_ResidentEvil4_image1600w.jpg"),
                    new Game("Dark Souls Remastered", LocalDate.of(2024, 4, 21), "accion", "El comienzo de la mejor saga de juegos de la historia con mejores graficos que el original", "FromSoftware", "https://i.blogs.es/591b5a/280518-darksouls-review/1366_2000.jpg"),
                    new Game("Doom Eternal", LocalDate.of(2024, 4, 21), "accion", "El mejor juego de accion de la historia", "id Software", "https://s1.abcstatics.com/media/tecnologia/2020/01/23/doom-ko7G--1248x698@abc.jpg"),
                    new Game("Super Mario Galaxy", LocalDate.of(2024, 4, 21), "aventura", "La infancia y adolescencia de mucha gente, un juego iconico", "Nintendo", "https://www.nintendo.com/eu/media/images/10_share_images/games_15/wii_24/SI_Wii_SuperMarioGalaxy_image1600w.jpg")
                )
        );

        userRepository.saveAll(
            Arrays.asList(
                new Usuario("ameliogutierrez@gmail.com", "XxAmelitoxX", "accion", "Amelio Gutiérrez", "1234"),
                new Usuario("josecarlos@gmail.com", "Carlitoxs", "aventura", "Jose Carlos", "amoafromsoftware;"),
                new Usuario("mariajo@hotmail.com", "Mariajo76", "rpg", "María José", "albiononlineesunmmorpgnolineal"),
                admin
            )
        );

        newsRepository.saveAll(
            Arrays.asList(
                new News("Hollow Knight Silksong se retrasa a 2057", LocalDate.of(2024, 4, 21), "Hollow Knight", "Team Cherry", "Por lo visto, a Team Cherry no le apetece currar y han decidido que el futuro mejor metroidvania de la historia no salga nunca, por lo visto les sale rentable economicamente", "https://cdn.mos.cms.futurecdn.net/X9knWAgyqXzZfeu2sx52KZ.jpg", admin, juegoAdmin),
                new News("Cyberpunk 2077 recibirá la actualización 1.0 para dejar de ser una beta", LocalDate.of(2024, 4, 21), "Cyberpunk 2077", "CD Projekt RED", "CD Projekt RED ha decidido finalmente terminar su juego y esta vez parece de verdad", "https://hips.hearstapps.com/hmg-prod/images/cyberpunk-2077-fecha-precio-gameplay-requisitos-keanu-reeves-1-1601891846.jpeg", admin),
                new News("La serie de Amazon Prime: Fallout está siendo todo un éxito internacional", LocalDate.of(2024, 4, 21), "Fallout", "Bethesda", "La famosa franquicia de videojuegos Fallout ha recibido su adaptación en una serie original de Amazon Prime, y esta siendo la serie top trending en el puesto #1", "https://s2.ppllstatics.com/lasprovincias/www/multimedia/2024/04/17/fallout-k8gH--1920x1080@Las%20Provincias.jpg", admin),
                new News("Se rumorea la salida de BioShock 4 para 2024", LocalDate.of(2024, 4, 21), "BioShock", "2K Games", "Según varios filtradores, tras el 5º reinicio en el desarrollo de BioShock 4, se rumorea que tendrá fecha de salida para este 2024", "https://images.ctfassets.net/wn7ipiv9ue5v/77bg0HHfOEyguyCSgyVI4m/87050c45dcf4f264f7d593a9bcc8cccc/2KGMKT_BIOSHOCK_Remastered_Metadata_HeroBanner_3840x2160__1___1_.jpg", admin),
                new News("Disney compra The Pokémon Company", LocalDate.of(2024, 4, 21), "Pokémon", "The Pokémon Company", "Nadie sabe de donde sigue sacando tanto beneficio Disney pero lo ha hecho una vez más, la famosa empresa Disney compra los derechos de Pokémon por 100.000 millones de dólares", "https://assetsio.gnwcdn.com/the-pokemon-company.png?width=1200&height=1200&fit=bounds&quality=70&format=jpg&auto=webp", admin),
                new News("El conocido streamer Illojuan stremea Subnautica después de varios años de peticiones", LocalDate.of(2024, 4, 21), "Subnautica", "Unknown Worlds Entertainment", "Por fin, despues de tantos año, el streamer Illojuan dejará de cagarse encima venciendo su talasofobia y jugará al famoso juego Subnautica", "https://i.redd.it/adivina-el-juego-por-la-rese%C3%B1a-en-steam-v0-h7d3kv4r8gja1.jpg?width=615&format=pjpg&auto=webp&s=628ad270ee0d4e051386dd7a0ca889fbee285cf1", admin)
            )
        );

        Usuario joseCarlos = userRepository.findByEmail("josecarlos@gmail.com");

        if (joseCarlos != null) {
            ArrayList<Game> juegosAmelio = new ArrayList<>();
            juegosAmelio.add(gamesRepository.findByTitle("Elden Ring"));
            juegosAmelio.add(gamesRepository.findByTitle("Sekiro: Shadows Die Twice"));
            juegosAmelio.add(gamesRepository.findByTitle("Dark Souls Remastered"));
            juegosAmelio.add(gamesRepository.findByTitle("Dark Souls 3"));
            joseCarlos.setGames(juegosAmelio);
            userRepository.save(joseCarlos);
        }
    }
}
