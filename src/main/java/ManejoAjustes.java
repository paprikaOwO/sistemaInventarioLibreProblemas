import java.util.ArrayList;
public class ManejoAjustes {
    ArrayList<Ajuste> ajustes = new ArrayList<>();

    public Valores addAjuste(String producto, String motivo, int cantidad, int cantidadInicial, Valores tipoAjuste, String usuario){
        if(cantidad == -1){
            return Valores.NO_NUMERO;
        }
        Ajuste ajuste = new Ajuste(producto, motivo, cantidad, cantidadInicial, tipoAjuste, usuario);
        ajustes.add(ajuste);
        return Valores.CONTINUAR;
    }

    public String getAjustes(){
        String info = "";
        for(Ajuste ajuste : ajustes){
            info = info + "\n" + ajuste.getAjuste();
        }
        return info;
    }
}
