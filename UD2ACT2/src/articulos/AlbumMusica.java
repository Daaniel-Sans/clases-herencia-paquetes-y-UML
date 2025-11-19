package articulos;

    //ATRIBUTOS
public class AlbumMusica extends Articulo {
    private String autor;
    private int numCanciones;
    private boolean single;

    //CONSTRUCTOR COMPLETO
    public AlbumMusica(String titulo, int anyoLanzamiento, double precioPorDia, String autor, int numCanciones, boolean single) {
        super(titulo, anyoLanzamiento, precioPorDia);
        this.autor = autor;
        this.numCanciones = numCanciones;
        this.single = single;
    }

    //CONSTRUCTOR VACIO
        public AlbumMusica() {
        }

    //GETTERS Y SETTERS
        public String getAutor() {
            return autor;
        }

        public void setAutor(String autor) {
            this.autor = autor;
        }

        public int getNumCanciones() {
            return numCanciones;
        }

        public void setNumCanciones(int numCanciones) {
            this.numCanciones = numCanciones;
        }

        public boolean isSingle() {
            return single;
        }

        public void setSingle(boolean single) {
            this.single = single;
        }

        //getDuracionTotal(duracion) que, dada una duración media en minutos, devuelva la duración total del álbum
        public int getDuracionTotal(int numMinutos) {
            return this.numCanciones * numMinutos;
        }
        //toSTRING
            @Override
            public String toString() {
                return "Album " + this.titulo + " de " + this.autor + "(" + this.precioPorDia + " €/día" + ")";
            }



        }
