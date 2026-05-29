import java.time.LocalDateTime;

public class Ajuste{
    private String producto, motivo, ajuste, usuario;
    private int cantidad, cantidadInicial;
    private LocalDateTime fecha;

    public Ajuste(String producto, String motivo, int cantidad, int cantidadInicial, Valores tipoAjuste, String usuario){
        this.producto = producto;
        this.motivo = motivo;
        this.cantidad = cantidad;
        this.cantidadInicial = cantidadInicial;
        this.fecha = LocalDateTime.now();
        this.usuario = usuario;
        setAjuste(tipoAjuste);
    }

    public void setAjuste(Valores tipoAjuste){
        if(tipoAjuste == Valores.AJUSTE_MERMA){
            ajuste = cantidadInicial + " -> " + (cantidadInicial - cantidad);
        }else{
            ajuste =  cantidadInicial + " -> " + (cantidadInicial + cantidad);
        }
        ajuste = ajuste + " (" + cantidad + ")" + " | " + producto + " | " + motivo + " | " + usuario + " | " + fecha;
    }

    public String getAjuste(){
        return ajuste;
    }
}
