public class Usuario {
    private String nombre;
    private String tipo;
    private String password;

    Usuario(String nombre, String tipo, String password){
        this.nombre = nombre;
        this.tipo = tipo;
        this.password = password;
    }

    public boolean verificar(String password){
        return password.equals(this.password);
    }

    public String getNombre() {
        return nombre;
    }

    public String getPassword() {
        return password;
    }

    public String getTipo() {
        return tipo;
    }

    @Override
    public String toString(){
        return nombre;
    }
}
