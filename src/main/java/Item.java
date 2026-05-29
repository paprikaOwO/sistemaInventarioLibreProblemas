public class Item {
    private String nombre;
    private String presentacion;
    private int cantidad;
    private double precio;
    private String id;
    private int minimo;

    Item(String nombre, int cantidad, double precio, String presentacion, String id, int minimo){
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precio = precio;
        this.presentacion = presentacion;
        this.id = id;
        this.minimo = minimo;
    }

    public Valores modificarCantidad(int add){
        cantidad = cantidad + add;
        if(cantidad < 0 ){
            cantidad = cantidad + (add * -1);
            return Valores.INSUFICIENTE_STOCK;
        }
        return Valores.CONTINUAR;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public String getId() {
        return id;
    }

    public String getPresentacion() {
        return presentacion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setMinimo(int minimo1){
        minimo = minimo1;
    }

    public void setPrecio(double precio1){
        precio = precio1;
    }

    private String checarCantidad(){
        if(cantidad == 0){
            return "Sin existencia ❗";
        }else if(cantidad <= minimo){
            return cantidad + " (Stock Bajo) ⚠️";
        }
        return cantidad + "";
    }

    public boolean checarStockCompleto(){
        if(cantidad == 0){
            return false;
        }else if(cantidad <= minimo){
            return false;
        }
        return true;
    }

    private String checarMinimo(){
        if(cantidad <= minimo){
            return "0";
        }
        return (cantidad - minimo) + "";
    }

    @Override
    public String toString(){
        return "Nombre: " + nombre + "\nCantidad: " + checarCantidad() + "\nPrecio: " + precio + "\nPresentación: " + presentacion + "\nID: " + id + "\nCantidad minima: " + minimo + "\nUnidades restantes para el minimo: " + checarMinimo();
    }
}
