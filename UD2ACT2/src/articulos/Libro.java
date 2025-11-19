package articulos;
//ATRIBUTOS
public class Libro extends Articulo {
    private String autor;
    private int numPaginas;
    public enum Genero {MISTERIO, TERROR, ACCION, HISTORIA, FANTASIA}
    private Genero genero;

//CONSTRUCTOR COMPLETO
public Libro(String titulo, int anyoLanzamiento, double precioPorDia, String autor, int numPaginas, Genero genero) {
      super(titulo, anyoLanzamiento, precioPorDia);
      this.autor = autor;
      this.numPaginas = numPaginas;
      this.genero = genero;
      }

//CONSTRUCTOR VACIO
public Libro() {
      }

//CONSTRUCTOR CON titulo, anyoLanzamiento, autor, precioPorDia y genero, que ponga numPaginas a 100.
public Libro(String titulo, int anyoLanzamiento, double precioPorDia, String autor, Genero genero) {
    super(titulo, anyoLanzamiento, precioPorDia);
    this.autor = autor;
    this.genero = genero;
    this.numPaginas = 100;
    }

//GETTERS Y SETTERS
    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getNumPaginas() {
        return numPaginas;
    }

    public void setNumPaginas(int numPaginas) {
        this.numPaginas = numPaginas;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

//METODO EXTRA: esLargo() que devuelva true si tiene más de 200 páginas
public boolean esLargo () {
    return this.numPaginas > 200;
}

//toSTRING
@Override
public String toString() {
    return this.getTitulo() + "[Libro], " + "de " + this.autor + " (" + this.getPrecioPorDia() + " €/día)";

    }
}
