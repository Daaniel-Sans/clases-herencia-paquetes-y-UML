package articulos;

//ATRIBUTOS
public class Videojuego extends Articulo {
    private String director;
    private String plataformas;
    private int pegi;


    //CONSTRUCTOR COMPLETO

    public Videojuego(String titulo, int anyoLanzamiento, double precioPorDia, String director, String plataformas, int pegi) {
        super(titulo, anyoLanzamiento, precioPorDia);
        this.director = director;
        this.plataformas = plataformas;
        this.pegi = pegi;
    }
    //CONSTRUCTOR VACÍO

    public Videojuego() {
    }

    //GETTERS Y SETTERS
    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getPlataformas() {
        return plataformas;
    }

    public void setPlataformas(String plataformas) {
        this.plataformas = plataformas;
    }

    public int getPegi() {
        return pegi;
    }

    public void setPegi(int pegi) {
        this.pegi = pegi;
    }

    /*paraAdultos() que devuelva true si el PEGI es mayor o igual que 18
    esApto(edad) que devuelva true si la edad es mayor o igual que el PEGI*/

    public boolean paraAdultos (){
        return this.pegi >= 18;
        }
    public boolean esApto (int edad){
        return edad >= this.pegi;
    }

    //toSTRING
    @Override
    public String toString() {
        return "Videojuego " + this.titulo + " de " + this.director + "(" + this.precioPorDia + " €/día" + ")";
    }
}
