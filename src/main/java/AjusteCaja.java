public class AjusteCaja {
    private String descripcion;
    double monto;

    public AjusteCaja(String descripcion, double monto){
        this.descripcion = descripcion;
        this.monto = monto;
    }

    public String getAjuste(){
        return "Razon: " + descripcion + "\nMonto: " + monto;
    }
}
