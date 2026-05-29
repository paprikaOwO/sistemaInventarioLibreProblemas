import javax.swing.*;
import java.awt.*;

//Version antigua de la GUI
public class GUIold extends JFrame {
    JButton botonVenta, botonSesion, botonInventario, botonReportes, botonSalir, botonOk, botonRegresar, botonOkSesionY,
            botonOkSesionN, botonGoInv, botonGestInv, botonBackGoInv, botonBuscar, botonGestMod, botonGestAdd, botonModInv, tempButton;
    JTextArea textTest, textoInfo;
    JPanel panelMenu, userPanel, panelGoInv, panelElementos, panelGeneral, panelTop, panelGestInv, panelModInv, panelBotonesInv, panelTemp;
    JCheckBox buscarCodigo, buscarNombre;
    JTextField buscarItem;
    ManejoInventario inventario = new ManejoInventario();
    Sesion sesion = new Sesion();
    Usuario usuario = null;
    Item item = null;
    Carrito carrito = null;
    ManejoTickets tickets = new ManejoTickets();

    public GUIold() {
        setTitle("Sistema de Inventario Limpio de Problemas");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        botonVenta = new JButton("Realizar venta");
        botonVenta.addActionListener(e ->{
            if(this.verificarSesion()){
                this.setUpVenta();
            }
        });
        botonSesion = new JButton("Iniciar sesión");
        botonSesion.addActionListener(e -> {
            if(usuario == null){
                this.seleccionarUsuario();
            }else{
                textTest.setText("La sesión ya fue iniciada con el usuario " + usuario.getNombre());
                textTest.setVisible(true);
            }
        });
        botonInventario = new JButton("Ingresar al inventario");
        botonInventario.addActionListener(e -> {
            if(this.verificarSesion()){
                this.setUpInventario();
            }
        });
        botonGoInv = new JButton("Consultar Inventario");
        botonGoInv.addActionListener(e ->{this.consultarInventario();});
        botonGestInv = new JButton("Gestionar Inventario");
        botonGestInv.addActionListener(e ->{
            if(this.verificarTipoAdmin()){
                this.gestionarInventario();
            }
        });
        botonReportes = new JButton("Generar reportes");
        botonReportes.addActionListener(e -> {
            if(this.verificarTipoAdmin()){
                this.setUpReporte();
            }
        });
        botonSalir = new JButton("Salir del programa");
        botonSalir.addActionListener(e ->{System.exit(0);});
        botonOk = new JButton("Aceptar");
        botonOkSesionY = new JButton("Aceptar");
        botonOkSesionY.addActionListener(f ->{
            this.setUpMenu();
            botonOkSesionY.setVisible(false);
        });
        botonOkSesionY.setVisible(false);
        botonOkSesionN = new JButton("Aceptar");
        botonOkSesionN.addActionListener(f ->{
            this.seleccionarUsuario();
            botonOkSesionN.setVisible(false);
        });
        botonRegresar = new JButton("Regresar");
        botonRegresar.addActionListener(e ->{this.setUpMenu();});
        botonBackGoInv = new JButton("Regresar");
        botonBackGoInv.addActionListener(e ->{
            this.setUpInventario();
            botonBackGoInv.setVisible(false);
            //tempButton.setVisible(false);
            item = null;
            textoInfo.setVisible(false);
            panelGestInv.setVisible(false);
        });
        add(botonBackGoInv, BorderLayout.SOUTH);
        botonBackGoInv.setVisible(false);
        botonBuscar = new JButton("Buscar");
        botonBuscar.addActionListener(e ->{
            if(!buscarNombre.isSelected() && !buscarCodigo.isSelected()){
                textTest.setText("Seleccione un método de busqueda");
                return;
            }else if(buscarNombre.isSelected() && buscarCodigo.isSelected()){
                textTest.setText("Seleccione solo uno de los métodos de busqueda");
                return;
            }else if(buscarNombre.isSelected()){
                item = inventario.consultarNombre(buscarItem.getText());
            }else if(buscarCodigo.isSelected()){
                item = inventario.consultarID(buscarItem.getText());
            }
            this.mostrarInfoItem(item);
        });
        botonGestMod = new JButton("Modificar Inventario");
        botonGestMod.addActionListener(e ->{
            this.modificarInventario();
        });
        botonGestAdd = new JButton("Añadir Artículo al Inventario");
        botonGestAdd.addActionListener(e ->{
            this.addInventario();
        });
        botonModInv = new JButton("Modificar un artículo del inventario");
        botonModInv.addActionListener(e ->{
            panelGestInv.setVisible(false);
            panelTop.setLayout(new BoxLayout(panelTop, BoxLayout.Y_AXIS));
            panelTop.add(textTest);
            panelTop.add(panelElementos);
            add(panelGeneral);
            panelGeneral.setVisible(true);
            botonRegresar.setVisible(true);
            add(panelTemp, BorderLayout.SOUTH);
            panelTemp.setVisible(true);
        });
        ;

        textTest = new JTextArea();
        textTest.setEditable(false);
        textoInfo = new JTextArea();
        textoInfo.setEditable(false);
        textoInfo.setVisible(false);

        buscarNombre = new JCheckBox("Nombre");
        buscarCodigo = new JCheckBox("ID");

        buscarItem = new JTextField(25);

        panelMenu = new JPanel();
        panelMenu.setLayout(new GridLayout(0, 1));
        panelMenu.add(botonVenta);
        panelMenu.add(botonInventario);
        panelMenu.add(botonSesion);
        panelMenu.add(botonReportes);
        panelMenu.add(botonSalir);
        add(panelMenu, BorderLayout.CENTER);
        add(textTest, BorderLayout.NORTH);
        userPanel = new JPanel();
        userPanel.setLayout(new GridLayout(0, 1));
        panelGoInv = new JPanel();
        panelGoInv.setLayout(new GridLayout(0, 1));
        panelElementos = new JPanel();
        panelElementos.add(buscarNombre);
        panelElementos.add(buscarCodigo);
        panelElementos.add(buscarItem);
        panelElementos.add(botonBuscar);
        panelTop = new JPanel();
        panelGeneral = new JPanel();
        panelGeneral.add(panelTop, BorderLayout.NORTH);
        panelGeneral.add(textoInfo, BorderLayout.CENTER);
        panelGestInv = new JPanel();
        panelGestInv.setLayout(new GridLayout(0, 1));
        panelGestInv.add(botonGestMod);
        panelGestInv.add(botonGestAdd);
        panelGestInv.add(botonModInv);
        panelGestInv.add(botonBackGoInv);
        panelModInv = new JPanel();
        panelModInv.setLayout(new GridLayout(0, 1));

        setVisible(true);
        this.setUpMenu();
    }

    //done
    public void setUpReporte(){

        JTextField textReporte = new JTextField();

        JButton botonReporte = new JButton("Generar Reporte");
        JButton botonRegresar = new JButton("Regresar");
        botonRegresar.setVisible(true);

        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(0, 1));
        panelBotones.add(botonReporte);
        panelBotones.add(botonRegresar);
        add(panelBotones);
        panelBotones.setVisible(true);
        panelMenu.setVisible(false);

        botonRegresar.addActionListener(e ->{
            botonRegresar.setVisible(false);
            panelBotones.setVisible(false);
            textReporte.setVisible(false);
            this.setUpMenu();
        });

        botonReporte.addActionListener(e ->{
            panelBotones.setVisible(false);
            //textReporte.setText(tickets.generarCorte(usuario));
            add(textReporte);
            add(botonRegresar, BorderLayout.SOUTH);
        });
    }

    //done
    public void setUpVenta(){
        carrito = new Carrito();

        JButton botonAddCar = new JButton("Añadir al carrito");
        botonAddCar.addActionListener(e ->{
            if(item == null){
                textTest.setText("Busque un artículo");
            }else{
                this.verificarCarrito();
            }
        });
        JButton botonQuitarCar = new JButton("Quitar del carrito");
        botonQuitarCar.addActionListener(e ->{
            if(item == null){
                textTest.setText("Busque un artículo");
            }else{
                carrito.quitarCarrito(item);
            }
        });
        JButton botonGoCar = new JButton("Ir al carrito");
        JButton botonAtras = new JButton("Regresar");
        JButton botonAtras2 = new JButton("Regresar");
        JButton botonCompletar = new JButton("Completar compra");

        JTextArea textCantidad = new JTextArea();
        JPanel panelBotones2 = new JPanel();
        panelBotones2.add(botonAtras2);
        panelBotones2.add(botonCompletar);

        JPanel panelBotones = new JPanel();
        panelBotones.add(botonAddCar);
        panelBotones.add(botonQuitarCar);
        panelBotones.add(botonGoCar);
        panelBotones.add(botonAtras);
        add(panelBotones, BorderLayout.SOUTH);
        panelBotones.setVisible(true);

        botonAtras2.addActionListener(e ->{
            panelBotones2.setVisible(false);
            textCantidad.setVisible(false);
            panelBotones.setVisible(true);
            panelGeneral.setVisible(true);
        });

        botonCompletar.addActionListener(e ->{
            panelBotones2.setVisible(false);
            textCantidad.setVisible(false);
            panelBotones.setVisible(false);
            panelGeneral.setVisible(false);
            tickets.addTicket(usuario.getNombre(), carrito.mostrarCarrito(), carrito.getTotal());
            inventario.actualizarInventario(carrito);
            this.setUpMenu();

        });

        botonAtras.addActionListener(e ->{
            carrito = null;
            panelBotones.setVisible(false);
            panelGeneral.setVisible(false);
            this.setUpMenu();
        });
        botonGoCar.addActionListener(e ->{
            if(carrito.tempCarrito.isEmpty()){
                textTest.setText("No hay productos en la venta");
            }else{
                panelBotones.setVisible(false);
                panelGeneral.setVisible(false);
                add(panelBotones2, BorderLayout.SOUTH);
                panelBotones2.setVisible(true);
                add(textTest, BorderLayout.NORTH);
                textTest.setVisible(true);
                textCantidad.setText(carrito.mostrarCarrito());
                add(textCantidad);
                textCantidad.setVisible(true);
            }
        });


        panelTop.setLayout(new BoxLayout(panelTop, BoxLayout.Y_AXIS));
        panelTop.add(textTest);
        panelTop.add(panelElementos);
        add(panelGeneral);
        panelGeneral.setVisible(true);

        panelMenu.setVisible(false);
    }

    //done
    public void verificarCarrito(){
        switch (carrito.addCarrito(item)){
            case Valores.INSUFICIENTE_STOCK -> textTest.setText("Cantidad de stock insuficiente");
            case Valores.CONTINUAR -> textTest.setText("Artículo: " + item.getNombre() + " añadido al carrito");
        }
    }

    //done
    public void setUpMenu(){
        textTest.setText("Seleccione una acción");
        botonSesion.setVisible(true);
        panelMenu.setVisible(true);
        userPanel.setVisible(false);
        panelGoInv.setVisible(false);
    }

    //done
    public void setUpInventario(){
        panelGeneral.setVisible(false);
        panelMenu.setVisible(false);
        panelGoInv.add(botonGoInv);
        panelGoInv.add(botonGestInv);
        panelGoInv.add(botonRegresar);
        add(panelGoInv);
        panelGoInv.setVisible(true);
        add(textTest, BorderLayout.NORTH);
    }

    //done
    public void consultarInventario(){
        panelBotonesInv = new JPanel();
        panelBotonesInv.setLayout(new GridLayout(0, 1));
        JButton botonGenerarLista = new JButton("Generar listado de bajo stock");
        botonGenerarLista.addActionListener(e ->{
            inventario.generarLista();
            item = null;
            panelBotonesInv.setVisible(false);
            botonGenerarLista.setVisible(false);
            panelGeneral.setVisible(false);
            this.setUpInventario();
        });
        if(verificarTipoAdmin()){
            botonGenerarLista.setVisible(true);
        }
        botonBackGoInv.setVisible(true);
        panelGoInv.setVisible(false);

        tempButton = botonGenerarLista;

        panelTop.setLayout(new BoxLayout(panelTop, BoxLayout.Y_AXIS));
        panelTop.add(textTest);
        panelTop.add(panelElementos);
        add(panelGeneral);
        panelGeneral.setVisible(true);
        panelBotonesInv.add(botonGenerarLista);
        panelBotonesInv.add(botonBackGoInv);
        add(panelBotonesInv, BorderLayout.SOUTH);
    }

    //done
    public void gestionarInventario(){
        JPanel panelBotones = new JPanel();
        JButton botonRegresar = new JButton("Regresar");
        botonRegresar.addActionListener(e ->{
            item = null;
            panelBotones.setVisible(false);
            botonRegresar.setVisible(false);
            panelGeneral.setVisible(false);
            panelGestInv.setVisible(true);
            this.gestionarInventario();
        });
        JButton botonModMinimo = new JButton("Modificar cantidad minima");
        botonModMinimo.addActionListener(e ->{
            String cantidad = JOptionPane.showInputDialog("Ingrese la nueva cantidad minima: ");
            double newMinimo = this.checkString(cantidad);
            if(newMinimo == -1){
                textTest.setText("Ingrese un numero");
            }else{
                inventario.cambiarMinimo(item.getNombre(), ((int) newMinimo));
            }
        });
        JButton botonModPrecio = new JButton("Modificar precio");
        botonModPrecio.addActionListener(e ->{
            String precio = JOptionPane.showInputDialog("Ingrese el nuevo precio: ");
            double newPrecio = this.checkString(precio);
            if(newPrecio == -1){
                textTest.setText("Ingrese un numero");
            }else{
                inventario.cambiarPrecio(item.getNombre(), newPrecio);
            }
        });


        panelBotones.add(botonModMinimo);
        panelBotones.add(botonModPrecio);
        panelBotones.add(botonRegresar);
        add(panelBotones, BorderLayout.SOUTH);
        panelBotones.setVisible(false);
        botonBackGoInv.setVisible(true);
        panelGoInv.setVisible(false);

        panelTemp = panelBotones;

        //panelGestInv.add(botonBackGoInv);
        add(panelGestInv);
        panelGestInv.setVisible(true);
    }

    //done
    public double checkString(String texto){
        try{
            return Double.parseDouble(texto);
        }catch(NumberFormatException e){
            System.out.println("Valores");
        }
        return -1;
    }

    //done
    public void modificarInventario(){
        JPanel panelInv = new JPanel();
        panelInv.setLayout(new GridLayout(0, 1));

        JTextField textCantidad = new JTextField("Escriba la cantidad");

        JButton botonAdd = new JButton("Añadir");
        botonAdd.addActionListener(e ->{
            if(!(item == null)){
                //this.atraparErrMod(inventario.addInventario(this.verificarMod(textCantidad.getText()), item.getNombre(), 1));
            }else{
                textTest.setText("Busque un objeto para añadir");
            }
        });
        JButton botonQuitar = new JButton("Quitar (Mermas)");
        botonQuitar.addActionListener(e ->{
            if(!(item == null)){
                //this.atraparErrMod(inventario.addInventario(this.verificarMod(textCantidad.getText()), item.getNombre(), -1));
            }else{
                textTest.setText("Busque un objeto para quitar");
            }
        });
        JButton botonModRegresar = new JButton("Regresar");
        botonModRegresar.addActionListener(e -> {
            panelInv.setVisible(false);
            botonAdd.setVisible(false);
            botonQuitar.setVisible(false);
            botonModRegresar.setVisible(false);
            panelGeneral.setVisible(false);
            this.gestionarInventario();
        });

        panelInv.add(textCantidad);
        panelInv.add(botonAdd);
        panelInv.add(botonQuitar);
        panelInv.add(botonModRegresar);
        add(panelInv, BorderLayout.SOUTH);
        panelInv.setVisible(true);

        panelGestInv.setVisible(false);
        botonBackGoInv.setVisible(false);

        panelTop.setLayout(new BoxLayout(panelTop, BoxLayout.Y_AXIS));
        panelTop.add(textTest);
        panelTop.add(panelElementos);
        add(panelGeneral);
        panelGeneral.setVisible(true);

    }

    //done
    public int verificarMod(String texto){
        try{
            return Integer.parseInt(texto);
        }catch(NumberFormatException e){
            textTest.setText("Ingrese una cantidad valida");
            return -1;
        }
    }

    //done
    public void atraparErrMod(int dato){
        switch(dato){
            case -2 -> textTest.setText("La cantidad es mayor a la existencia");
            //case -1 -> ;
            case 0 -> textTest.setText("Modificación realizada con éxito");
        }
    }

    //done
    public void addInventario(){
        JTextField textNombre = new JTextField("Ingrese el nombre");
        JTextField textPrecio = new JTextField("Ingrese el precio");
        JTextField textPresentacion = new JTextField("Ingrese la presentacion");
        JTextField textMinimo = new JTextField("Ingrese la cantidad minima");

        JPanel panelTextos = new JPanel();
        panelTextos.setLayout(new GridLayout(0, 1));
        panelTextos.add(textNombre);
        panelTextos.add(textPrecio);
        panelTextos.add(textPresentacion);
        panelTextos.add(textMinimo);
        panelTextos.setVisible(true);
        add(panelTextos);
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(0, 1));

        JButton botonCrear = new JButton("Crear Artículo");
        botonCrear.addActionListener(e ->{verificarNewItem(textNombre.getText(), textPrecio.getText(), textPresentacion.getText(), textMinimo.getText());});
        JButton botonModRegresar = new JButton("Regresar");
        botonModRegresar.addActionListener(e -> {
            panelTextos.setVisible(false);
            panelBotones.setVisible(false);
            textNombre.setVisible(false);
            textPrecio.setVisible(false);
            textPresentacion.setVisible(false);
            textMinimo.setVisible(false);
            botonModRegresar.setVisible(false);
            panelGeneral.setVisible(false);
            this.gestionarInventario();
        });

        panelBotones.add(botonCrear);
        panelBotones.add(botonModRegresar);
        add(panelBotones, BorderLayout.SOUTH);
        panelBotones.setVisible(true);

        panelGestInv.setVisible(false);
        botonBackGoInv.setVisible(false);
    }

    //done
    public void verificarNewItem(String nombre, String precio, String presentacion, String minimo){
        int itemMinimo = 0;
        double itemPrecio = 0.0;
        String error = "";

        try{
            itemPrecio = Double.parseDouble(precio);
        }catch(NumberFormatException e){
            error = error + "Precio no es un numero ";
        }

        try{
            itemMinimo = Integer.parseInt(minimo);
        }catch(NumberFormatException e){
            error = error + "Minimo no es un numero";
        }

        if(!error.isEmpty()){
            textTest.setText(error);
            return;
        }

        //if(inventario.crearArticulo(nombre, itemPrecio, presentacion, itemMinimo) == -1){
        //    textTest.setText("El artículo ya existe");
        //}else {
        //    textTest.setText("Artículo creado con éxito");
        //}
    }

    //done
    public void mostrarInfoItem(Item item){
        if(item == null){
            textTest.setText("No se encontró el artículo");
            return;
        }
        textTest.setText("");
        textoInfo.setText(item.toString());
        textoInfo.setVisible(true);
    }

    //done
    public void seleccionarUsuario(){
        textTest.setVisible(true);
        panelMenu.setVisible(false);
        userPanel.setVisible(true);
        userPanel.removeAll();

        for(Usuario usuario1 : sesion.usuarios){
            JButton button = getJButton(usuario1, userPanel);
            userPanel.add(button);
        }
        userPanel.add(botonRegresar);
        textTest.setText("Seleccione un usuario");
        add(userPanel, BorderLayout.CENTER);
    }

    //done
    private JButton getJButton(Usuario usuario1, JPanel userPanel) {
        JButton button = new JButton(usuario1.getNombre());
        button.addActionListener(e ->{
            userPanel.setVisible(false);
            String password = JOptionPane.showInputDialog("Iniciado Sesión con el usuario: " + usuario1.getNombre() + "\nIngrese una contraseña: ");
            if(usuario1.verificar(password)){
                usuario = usuario1;
                textTest.setText("Sesión iniciada, " + usuario.getNombre());
                botonOkSesionY.setVisible(true);
                add(botonOkSesionY, BorderLayout.CENTER);
            }else{
                textTest.setText("Credenciales incorrectos, vuelva a intentarlo");
                botonOkSesionN.setVisible(true);
                add(botonOkSesionN, BorderLayout.CENTER);
            }
        });
        return button;
    }

    //done
    private boolean verificarTipoAdmin(){
        if(usuario == null){
            textTest.setText("No ha iniciado sesión con un usuario");
            return false;
        }else if(!usuario.getTipo().equals("admin")){
            textTest.setText("Necesita permisos de Administrador");
            return false;
        }
        return true;
    }

    //done
    public boolean verificarSesion(){
        if(usuario == null){
            textTest.setText("No ha iniciado sesión con un usuario");
            return false;
        }
        return true;
    }
}