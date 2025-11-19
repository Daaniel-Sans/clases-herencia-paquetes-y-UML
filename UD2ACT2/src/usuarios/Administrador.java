package usuarios;


import articulos.Articulo;

//ATRIBUTOS
public class Administrador extends Usuario {
    public enum Rol {Jefe, Vendedor};
    private Rol rol;

//CONSTRUCTOR COMPLETO
    public Administrador(String nombreUsuario, String contrasenya, int id, int anyoNacimiento, Rol rol) {
        super(nombreUsuario, contrasenya, id, anyoNacimiento);
        this.rol = rol;
    }

//CONSTRUCTOR VACIO
    public Administrador() {
    }

//GETTERS Y SETTERS
    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }
    //asignarArticulo(cliente, articulo) que asigne un artículo a un usuario

    public void asignarArticulo(Cliente cliente, Articulo articulo) {
        cliente.setArticulo(articulo);
    }

    public void retirarArticulo(Cliente cliente) {
        cliente.setArticulo(null);
    }
    //toSTRING
    @Override
    public String toString() {
        return "Administrador " + this.getNombreUsuario() + " (" + this.getId() + ")";
    }
}

