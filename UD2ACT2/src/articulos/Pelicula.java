package articulos;
    //ATRIBUTOS
    public class Pelicula extends Articulo {
    private String director;
    private int duracionMinutos;

    //CONSTRUCTOR COMPLETO
    public Pelicula(String titulo, int anyoLanzamiento, double precioPorDia, String director, int duracionMinutos) {
        super(titulo, anyoLanzamiento, precioPorDia);
        this.director = director;
        this.duracionMinutos = duracionMinutos;
    }

    //CONSTRUCTOR VACIO
    public Pelicula() {
    }

    //GETTER Y SETTERS
    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }
    //getDuracionHorasYMinutos() que muestre duración de la película en formato “X horas y Y minutos”
    public void getDuracionHorasYMinutos () {
        int numHoras = this.duracionMinutos / 60;
        int numMinutos = this.duracionMinutos % 60;
        System.out.println(numHoras + " horas" + " y " + numMinutos + " minutos");
    }
    //getDuracionSegundos() que devuelva la duración en segundos
    public void getDuracionSegundos () {
       int numSegundos = duracionMinutos * 60;
    }

    //toSTRING
    @Override
    public String toString() {
            return "Pelicula " + this.titulo + " de " + this.director + "(" + this.precioPorDia + " €/día" + ")";
        }

}
