import java.io.FileWriter;
import java.io.IOException;
import java.time.*;
public class Ticket {
     private String cajero, nombreEmpresa, productos, poliza;
     private LocalDateTime fecha;
     private static int numFolio = 0;
     private int folio;
     private double total;

    public Ticket(String cajero, String productos, double total){
        this.nombreEmpresa = "Productos de Limpieza";
        folio = numFolio;
        numFolio++;
        this.fecha = LocalDateTime.now();
        this.productos = productos;
        this.poliza = "Los productos tienen un tiempo de una semana para devoluciones";
        this.total = total;
        this.cajero = cajero;
    }

    public void generateTicket(){
        try{
            FileWriter writer = new FileWriter("src/main/java/ticket.txt");
            writer.write(this.toString());
            writer.close();

        }catch(IOException e){
            System.out.println("Valores writing ticket");
        }
    }

    @Override
    public String toString(){
        return nombreEmpresa + "\n" + folio + "\n" + fecha + "\n" + productos + "\n" + poliza + "\n" + "Atendido por: " + cajero;
    }

    public double getTotal() {
        return total;
    }

    public String getTicket(){
        return folio + "\n" + fecha + "\n" + productos + "\n" + "Atendido por: " + cajero;
    }
}