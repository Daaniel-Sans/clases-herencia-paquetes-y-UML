import articulos.Libro;
import articulos.Pelicula;
import articulos.Videojuego;
import articulos.AlbumMusica;
import usuarios.Administrador;
import usuarios.Cliente;
import usuarios.Usuario;


public class Main {
    public static void main(String[] args) {
        //2 Artículos de cada tipo
        Videojuego videojuego1 = new Videojuego("Tombi!", 1997,20,"Takashi Tezuka", "Steam", 3);
        Videojuego videojuego2 = new Videojuego("The Legend of Zelda: Link's Awakening", 1993,7,"Tokuro Fujiwara", "Steam", 7);

        Pelicula pelicula1 = new Pelicula ("El padrino", 1972,6,"Francis Ford Coppola", 177);
        Pelicula pelicula2 = new Pelicula ("El padrino II", 1974,10,"Francis Ford Coppola", 200);

        Libro libro1 = new Libro ("A sanfre fría", 1965,3,"Truman Capote", Libro.Genero.MISTERIO);
        Libro libro2 = new Libro ("La fundación", 1951,5,"Isaac Asimov", Libro.Genero.FANTASIA);

        AlbumMusica Album1 = new AlbumMusica("Thriller", 1982, 4, "Michael Jackson", 9, true );
        AlbumMusica Album2 = new AlbumMusica("The Wall", 1979, 6, "Michael Jackson", 26, true );

        //2 Clientes

        Cliente Manuel = new Cliente ("Manuel", "bonobus19", 2, 2005, videojuego1, 2);
        Cliente Julian = new Cliente ("Julian", "Cal1Cal1Cal", 3, 2001, videojuego2, 3);

        //1 Administrador + artículo asignado a cliente

        Administrador Melisa = new Administrador ("Melisa", "234567890", 01, 1979, Administrador.Rol.Jefe);
        Melisa.asignarArticulo(Julian, videojuego2);

        //Verificación de asignación a cliente

        System.out.println(Manuel);
        System.out.println("El cliente 1 tiene asignado el artículo " + "'" + Manuel.getArticulo().getTitulo() + "'");



    }

}
