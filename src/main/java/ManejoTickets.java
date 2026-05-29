import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ManejoTickets {
    ArrayList<Ticket> tickets = new ArrayList<>();
    ArrayList<AjusteCaja> retiros = new ArrayList<>();
    private double ajustes = 0;

    public void addTicket(String cajero, String productos, double total){
        Ticket ticket = new Ticket(cajero, productos, total);
        ticket.generateTicket();
        tickets.add(ticket);
    }

    public void addAjuste(double add, String descripcion){
        ajustes = ajustes + add;
        AjusteCaja ajuste = new AjusteCaja(descripcion, add);
        retiros.add(ajuste);
    }

    public String generarCorte(Usuario usuario, double dinero){
        double totalDia = 0.0;
        int transacciones = tickets.size();

        for(Ticket ticket : tickets){
            totalDia = totalDia + ticket.getTotal();
        }
        double diferencia = dinero - totalDia + ajustes;
        double totalEfectivo = totalDia - ajustes;
        String corte =  "No. Transacciones: " + transacciones + "\nTotal de ventas: " + totalDia + "\nNombre del Cajero: " + usuario.getNombre() + "\nTotal de efectivo: " + totalEfectivo + "\nDiferencia respecto al total: " + diferencia;
        guardarCorte(corte);

        return corte;
    }

    private void guardarCorte(String corte) {
        try{
            FileWriter writer = new FileWriter("src/main/java/corte.txt");
            writer.write(corte);
            writer.close();

        }catch(IOException e){
            System.out.println("Valores writing ticket");
        }
    }

    private String getTickets(){
        String info = "";
        for(Ticket ticket : tickets){
            info = info + "\n" + ticket.getTicket();
        }
        return info;
    }

    private String getAjustes(){
        String info = "";
        for(AjusteCaja ajuste : retiros){
            info = info + "\n" + ajuste.getAjuste();
        }
        return info;
    }

    public void guardarCortecompleto(String corte, String ajustes){
        String corteCompleto = corte + "\nAjustes de inventario";
        corteCompleto = corteCompleto + ajustes + "\nAjustes de efectivo";
        corteCompleto = corteCompleto + getAjustes() + "\nTickets";
        corteCompleto = corteCompleto + getTickets();

        try{
            FileWriter writer = new FileWriter("src/main/java/corteCompleto.txt");
            writer.write(corteCompleto);
            writer.close();

        }catch(IOException e){
            System.out.println("Valores writing ticket");
        }
    }
}
