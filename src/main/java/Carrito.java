import java.util.ArrayList;

public class Carrito {
    ArrayList<Item> tempCarrito = new ArrayList<>();
    ManejoInventario carrito = new ManejoInventario();
    ManejoInventario inventario;
    private double total = 0;

    public Valores addCarrito(Item item) {
        inventario = new ManejoInventario();
        if (inventario.addInventarioC(1, item.getNombre(), -1) == Valores.INSUFICIENTE_STOCK) {
            return Valores.INSUFICIENTE_STOCK;
        }
        tempCarrito.add(item);
        return Valores.CONTINUAR;
    }

    public Valores quitarCarrito(Item item){
        int ind = 0;
        for(Item item1 : tempCarrito){
            if(item1.getNombre().equals(item.getNombre())){
                break;
            }
            ind++;
        }
        try{
            tempCarrito.remove(ind);
        }catch(IndexOutOfBoundsException e){
            return Valores.ITEM_NO_EN_CARRITO;
        }

        return  Valores.CONTINUAR;
    }

    public String mostrarCarrito() {
        total = 0;
        String text = "CANT. | PRECIO | ARTICULO | TOTAL\n";
        double precio;
        this.ajustarCantidades();
        for (Item item : carrito.items) {
            if (item.getCantidad() > 0) {
                precio = item.getCantidad() * item.getPrecio();
                total = total + precio;
                text = text + item.getCantidad() + " | " + item.getPrecio() + " | " + item.getNombre() + " | " + precio + "\n";
            }
        }
        text = text + "Total: " + total;
        return text;
    }

    private void ajustarCantidades() {
        for (Item item : carrito.items) {
            item.modificarCantidad((item.getCantidad() * -1));
        }

        for (Item item : tempCarrito) {
            for (Item item1 : carrito.items) {
                if (item.getNombre().equals(item1.getNombre())) {
                    carrito.addInventarioC(1, item1.getNombre(), 1);
                }
            }
        }
    }

    public double getTotal(){
        return total;
    }
}
