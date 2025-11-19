package usuarios;

//ATRIBUTOS
public class Usuario {
    private String nombreUsuario;
    private String contrasenya;
    private int id;
    private int anyoNacimiento;

    //CONSTRUCTOR COMPLETO
    public Usuario(String nombreUsuario, String contrasenya, int id, int anyoNacimiento) {
        this.nombreUsuario = nombreUsuario;
        this.contrasenya = contrasenya;
        this.id = id;
        this.anyoNacimiento = anyoNacimiento;
    }

    //CONSTRUCTOR VACIO
    public Usuario() {
    }

    //GETTERS Y SETTERS
    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getContrasenya() {
        return contrasenya;
    }

    public void setContrasenya(String contrasenya) {
        this.contrasenya = contrasenya;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAnyoNacimiento() {
        return anyoNacimiento;
    }

    public void setAnyoNacimiento(int anyoNacimiento) {
        this.anyoNacimiento = anyoNacimiento;
    }
    //METODOS EXTRA
    public boolean esAdulto (){
        return this.anyoNacimiento <= 2007;
    }

    //Usamos el metodo lenght.() para contar los caracteres de un String y compararlo con el límite que establece el ejercicio
    public boolean contrasenyaSegura (){
        return contrasenya.length() >= 10;
    }
    //toSTRING
    @Override
    public String toString() {
        return this.nombreUsuario + " (" + this.id + ")";
    }
}