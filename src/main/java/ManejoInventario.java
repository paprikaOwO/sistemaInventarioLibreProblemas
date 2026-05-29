import com.google.gson.Gson;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class ManejoInventario {
    ArrayList<Item> items = new ArrayList<>();

    public ManejoInventario(){
        this.cargarInventario();
    }

    private void cargarInventario(){
        Gson gson = new Gson();
        WrapperItems tempItems;

        try(FileReader reader = new FileReader("src/main/java/inventario.json")){
            tempItems = gson.fromJson(reader, WrapperItems.class);
            items.addAll(Arrays.asList(tempItems.items));
        }catch(FileNotFoundException e){
            System.out.println("File was not found");
        }catch(IOException e){
            System.out.println("Something went wrong");
        }
    }

    public Item consultarNombre(String articulo){
        for(Item item : items){
            if(item.getNombre().equals(articulo)){
                return item;
            }
        }
        return null;
    }

    public String consultarPresentacion(String presentacion){
        String articulos = "NOMBRE | ID\n";
        presentacion = presentacion.substring(13);
        for(Item item : items){
            if(item.getPresentacion().equals(presentacion)){
                articulos = articulos + item.getNombre() + " | " + item.getId() + "\n";
            }
        }
        return articulos;
    }

    public Valores crearArticulo(String nombre, double precio, String presentacion, int minimo){
        if(identificarItem(nombre) >= 0){
            return Valores.ITEM_YA_EXISTE;
        }

        int tempId = Integer.parseInt(items.getLast().getId()) + 1;
        String id = String.valueOf(tempId);

        Item newItem = new Item(nombre, 0, precio, presentacion, id, minimo);
        items.add(newItem);

        this.actualizarArchivo();
        return Valores.CONTINUAR;
    }

    public Item consultarID(String articulo){
        for(Item item : items){
            if(item.getId().equals(articulo)){
                return item;
            }
        }
        return null;
    }

    public void cambiarMinimo(String nombre, int newMinimo){
        int id = this.identificarItem(nombre);
        items.get(id).setMinimo(newMinimo);
        this.actualizarArchivo();
    }

    public void cambiarPrecio(String nombre, double newPrecio){
        int id = this.identificarItem(nombre);
        items.get(id).setPrecio(newPrecio);
        this.actualizarArchivo();
    }

    public Valores addInventario(int cantidad, String articulo, int accion){
        int locArticulo;
        if(cantidad == -1){
            return Valores.NO_NUMERO;
        }
        locArticulo = this.identificarItem(articulo);
        if(items.get(locArticulo).modificarCantidad((cantidad * accion)) == Valores.INSUFICIENTE_STOCK){
            return Valores.INSUFICIENTE_STOCK;
        }
        this.actualizarArchivo();
        return Valores.CONTINUAR;
    }

    //se usa solo en el carrito para temporalmente modificar el inventario
    public Valores addInventarioC(int cantidad, String articulo, int accion){
        int locArticulo;
        if(cantidad == -1){
            return Valores.NO_NUMERO;
        }
        locArticulo = this.identificarItem(articulo);
        if(items.get(locArticulo).modificarCantidad((cantidad * accion)) == Valores.INSUFICIENTE_STOCK){
            return Valores.INSUFICIENTE_STOCK;
        }
        return Valores.CONTINUAR;
    }

    private int identificarItem(String articulo){
        for(int i = 0; i < items.size(); i++){
            if(items.get(i).getNombre().equals(articulo)){
                return i;
            }
        }
        return -1;
    }

    public void actualizarInventario(Carrito carrito){
        for(Item item : items){
            for(Item item1 : carrito.carrito.items){
                if(item.getNombre().equals(item1.getNombre())){
                    this.addInventario(item1.getCantidad(), item1.getNombre(), -1);
                }
            }
        }
        this.actualizarArchivo();
    }

    private void actualizarArchivo(){
        Gson gson = new Gson();
        Inventario inventario = new Inventario();
        inventario.items = items;

        try(FileWriter writer = new FileWriter("src/main/java/inventario.json")){
            gson.toJson(inventario, writer);
        }catch(IOException e){
            System.out.println("Something went wrong");
        }
    }

    public void generarLista(){
        String text = "Stock Bajo\n";
        for(Item item : items){
            if(!(item.checarStockCompleto())){
                text = text + "- " + item.getNombre() + "\n";
            }
        }

        try{
            FileWriter writer = new FileWriter("src/main/java/listaStockBajo.txt");
            writer.write(text);
            writer.close();
        }catch(IOException e){
            System.out.println("Valores writing ticket");
        }
    }
}