package articulos;

    //ATRIBUTOS
    public class Articulo {
        protected String titulo;
        private int anyoLanzamiento;
        protected double precioPorDia;

    //CONSTRUCTOR COMPLETO
    public Articulo(String titulo, int anyoLanzamiento, double precioPorDia) {
        this.titulo = titulo;
        this.anyoLanzamiento = anyoLanzamiento;
        this.precioPorDia = precioPorDia;
    }

    //CONSTRUCTOR VACIO
    public Articulo() {
    }

    //GETTERS Y SETTERS

        public String getTitulo() {
            return titulo;
        }

        public void setTitulo(String titulo) {
            this.titulo = titulo;
        }

        public int getAnyoLanzamiento() {
            return anyoLanzamiento;
        }

        public void setAnyoLanzamiento(int anyoLanzamiento) {
            this.anyoLanzamiento = anyoLanzamiento;
        }

        public double getPrecioPorDia() {
            return precioPorDia;
        }

        public void setPrecioPorDia(double precioPorDia) {
            this.precioPorDia = precioPorDia;
        }

        //calcularPrecio(numArticulos, dias) que devuelva el precio total para un Nº de artículos y días
        public double calcularPrecio (int numArticulos, int dias) {
        return this.precioPorDia * numArticulos * dias;

        }
        //toSTRING
        @Override
        public String toString() {
            return "Articulo " + this.titulo + " (" + this.precioPorDia + " €/día)";
        }
    }