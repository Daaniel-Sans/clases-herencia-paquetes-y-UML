package usuarios;

import articulos.Articulo;

/* Se pide un atributo articulo (de tipo Articulo), así que importamos la clase Artículo con
"import articulos.Articulo;" Ahora todas las clases hijas de la clase padre Articulo
 se convierten en tipos de datos para la clase Cliente.
 */
public class Cliente extends Usuario {
private Articulo articulo;
private int numSocio;


//CONSTRUCTOR COMPLETO

    public Cliente(String nombreUsuario, String contrasenya, int id, int anyoNacimiento, Articulo articulo, int numSocio) {
        super(nombreUsuario, contrasenya, id, anyoNacimiento);
        this.articulo = articulo;
        this.numSocio = numSocio;
    }

//CONSTRUCTOR VACIO
    public Cliente() {
    }


//GETTERS Y SETTERS

    public Articulo getArticulo() {
        return articulo;
    }

    public void setArticulo(Articulo articulo) {
        this.articulo = articulo;
    }

    public int getNumSocio() {
        return numSocio;
    }

    public void setNumSocio(int numSocio) {
        this.numSocio = numSocio;
    }

    /*calcularPrecio(numArticulos, dias) que devuelva el precio total
     para un número de artículos y un número de días,
     teniendo en cuenta el artículo del cliente*/

    public double calcularPrecio (int numArticulos, int dias) {
        return this.articulo.getPrecioPorDia() * numArticulos * dias;
    }

    //toSTRING
    @Override
    public String toString() {
        return "Cliente " + this.getNombreUsuario() + " (" + this.getId() + ")";
    }
}
