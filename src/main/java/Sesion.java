import com.google.gson.Gson;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class Sesion {
    ArrayList<Usuario> usuarios = new ArrayList<>();

    public Sesion(){
        this.cargarSesiones();
    }

    private void cargarSesiones(){
        Gson gson = new Gson();
        WrapperUsuarios tempUsuarios;

        try(FileReader reader = new FileReader("src/main/java/usuarios.json")){
            tempUsuarios = gson.fromJson(reader, WrapperUsuarios.class);
            usuarios.addAll(Arrays.asList(tempUsuarios.usuarios));
        }catch(FileNotFoundException e){
            System.out.println("File was not found");
        }catch(IOException e){
            System.out.println("Something went wrong");
        }
    }

    public Valores verificarSesion(Usuario usuario){
        if(usuario == null){
            return Valores.USUARIO_NULL;
        }else if(usuario.getTipo().equals("admin")) {
            return Valores.USUARIO_ADMIN;
        }
        return Valores.USUARIO_INICIADO;
    }
}
