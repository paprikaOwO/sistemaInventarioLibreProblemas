import javax.swing.*;
import java.awt.*;
public class GUIBetter extends JFrame {
    JTextArea textInfo;
    JPanel panel;
    ManejoInventario inventario = new ManejoInventario();
    Sesion sesion = new Sesion();
    Usuario usuario = null;
    Item item = null;
    Carrito carrito = null;
    ManejoTickets tickets = new ManejoTickets();
    ManejoAjustes ajustes = new ManejoAjustes();

    //bugs:

    public GUIBetter() {
        setTitle("Sistema de Inventario Limpio de Problemas");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        textInfo = new JTextArea();
        add(textInfo, BorderLayout.NORTH);
        textInfo.setEditable(false);

        setUpMenu();
    }

    private void setUpMenu() {
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(0, 1));

        JButton botonVenta = new JButton("Realizar venta");
        botonVenta.addActionListener(e -> {
            if (sesion.verificarSesion(usuario) == Valores.USUARIO_INICIADO || sesion.verificarSesion(usuario) == Valores.USUARIO_ADMIN) {
                panelBotones.setVisible(false);
                setUpVenta();
            } else {
                textInfo.setText("Inicia sesión primero");
            }
        });
        JButton botonInventario = new JButton("Consultar inventario");
        botonInventario.addActionListener(e -> {
            if (sesion.verificarSesion(usuario) == Valores.USUARIO_INICIADO || sesion.verificarSesion(usuario) == Valores.USUARIO_ADMIN) {
                panelBotones.setVisible(false);
                setUpInventario();
            } else {
                textInfo.setText("Inicia sesión primero");
            }
        });
        JButton botonSesion = new JButton("Iniciar sesión");
        botonSesion.addActionListener(e -> {
            if (sesion.verificarSesion(usuario) == Valores.USUARIO_INICIADO || sesion.verificarSesion(usuario) == Valores.USUARIO_ADMIN) {
                textInfo.setText("Sesión iniciado con usuario " + usuario.getNombre());
            } else {
                panelBotones.setVisible(false);
                setUpSesion();
            }
        });
        JButton botonReporte = new JButton("Generar reporte");
        botonReporte.addActionListener(e -> {
            if (sesion.verificarSesion(usuario) == Valores.USUARIO_ADMIN) {
                panelBotones.setVisible(false);
                setUpReportes();
            } else {
                textInfo.setText("Inicia sesión con Administrador");
            }
        });
        JButton botonSalir = new JButton("Salir del programa");
        botonSalir.addActionListener(e -> {
            System.exit(0);
        });
        panelBotones.add(botonVenta);
        panelBotones.add(botonInventario);
        panelBotones.add(botonSesion);
        panelBotones.add(botonReporte);
        panelBotones.add(botonSalir);
        add(panelBotones);
        panelBotones.setVisible(true);

        textInfo.setText("Seleccione una acción");

        setVisible(true);

    }

    private void setUpSesion() {
        JPanel panelUser = new JPanel();
        panelUser.setLayout(new GridLayout(0, 1));
        panelUser.setVisible(true);
        panelUser.removeAll();

        JButton botonRegresar = new JButton("Regresar");
        botonRegresar.addActionListener(e -> {
            panelUser.setVisible(false);
            setUpMenu();
        });

        for (Usuario usuario1 : sesion.usuarios) {
            JButton button = getJButton(usuario1, panelUser);
            panelUser.add(button);
        }
        panelUser.add(botonRegresar);
        textInfo.setText("Seleccione un usuario");
        add(panelUser, BorderLayout.CENTER);
        panelUser.setVisible(true);
    }

    private JButton getJButton(Usuario usuario1, JPanel userPanel) {
        JButton botonOkY = new JButton("Aceptar");
        botonOkY.addActionListener(e -> {
            botonOkY.setVisible(false);
            setUpMenu();
        });
        JButton botonOkN = new JButton("Aceptar");
        botonOkN.addActionListener(e -> {
            botonOkN.setVisible(false);
            setUpSesion();
        });
        JButton button = new JButton(usuario1.getNombre());
        button.addActionListener(e -> {
            userPanel.setVisible(false);
            String password = JOptionPane.showInputDialog("Iniciado Sesión con el usuario: " + usuario1.getNombre() + "\nIngrese una contraseña: ");
            if (usuario1.verificar(password)) {
                usuario = usuario1;
                textInfo.setText("Sesión iniciada, " + usuario.getNombre());
                botonOkY.setVisible(true);
                add(botonOkY, BorderLayout.CENTER);
            } else {
                textInfo.setText("Credenciales incorrectos, vuelva a intentarlo");
                textInfo.setVisible(true);
                add(botonOkN, BorderLayout.CENTER);
            }
        });
        return button;
    }

    private void setUpInventario() {
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(0, 1));

        JButton botonConsultar = new JButton("Consultar inventario");
        botonConsultar.addActionListener(e -> {
            panelBotones.setVisible(false);
            setUpConsultar();
        });
        JButton botonGestionar = new JButton("Gestionar inventario");
        botonGestionar.addActionListener(e -> {
            if (sesion.verificarSesion(usuario) == Valores.USUARIO_ADMIN) {
                panelBotones.setVisible(false);
                setUpGestionar();
            } else {
                textInfo.setText("Necesita permisos de administrador");
            }
        });
        JButton botonRegresar = new JButton("Regresar");
        botonRegresar.addActionListener(e -> {
            panelBotones.setVisible(false);
            setUpMenu();
        });

        panelBotones.add(botonConsultar);
        panelBotones.add(botonGestionar);
        panelBotones.add(botonRegresar);
        add(panelBotones);
        panelBotones.setVisible(true);
    }

    private void setUpVenta() {
        carrito = new Carrito();

        JButton botonAddCar = new JButton("Añadir al carrito");
        botonAddCar.addActionListener(e ->{
            if(item == null){
                textInfo.setText("Busque un artículo");
            }else{
                verificarCarritoAdd();
            }
        });
        JButton botonQuitarCar = new JButton("Quitar del carrito");
        botonQuitarCar.addActionListener(e ->{
            if(item == null){
                textInfo.setText("Busque un artículo");
            }else{
                verificarCarritoQuitar();
            }
        });
        JButton botonGoCar = new JButton("Ir al carrito");
        JButton botonAtras = new JButton("Regresar");
        botonAtras.setVisible(true);
        JButton botonAtras2 = new JButton("Regresar");
        botonAtras2.setVisible(true);
        JButton botonCompletar = new JButton("Completar compra");

        JTextArea textCantidad = new JTextArea();

        JPanel panelBotones2 = new JPanel();
        panelBotones2.setLayout(new GridLayout(0, 1));
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(0, 1));

        botonAtras2.addActionListener(e ->{
            botonAtras.setVisible(false);
            botonAtras2.setVisible(false);
            panelBotones2.setVisible(false);
            textCantidad.setVisible(false);
            panelBotones.setVisible(true);
            setUpBusqueda(botonAtras, panelBotones);
        });
        botonCompletar.addActionListener(e ->{
            panelBotones2.setVisible(false);
            textCantidad.setVisible(false);
            panelBotones.setVisible(false);
            tickets.addTicket(usuario.getNombre(), carrito.mostrarCarrito(), carrito.getTotal());
            inventario.actualizarInventario(carrito);
            this.setUpMenu();
        });
        botonAtras.addActionListener(e ->{
            botonAtras.setVisible(false);
            carrito = null;
            panelBotones.setVisible(false);
            panelBotones.remove(panelBotones.getComponentCount() - 1);
            this.setUpMenu();
        });
        botonGoCar.addActionListener(e ->{
            item = null;
            if(carrito.tempCarrito.isEmpty()){
                textInfo.setText("No hay productos en la venta");
            }else{
                botonAtras2.setVisible(true);
                botonAtras.setVisible(false);
                //add(textInfo, BorderLayout.NORTH);
                //setUpBusqueda(new JButton(), new JPanel(), Valores.DESTRUIR);
                panel.setVisible(false);
                panelBotones.setVisible(false);
                panelBotones.remove(panelBotones.getComponentCount() - 1);
                add(panelBotones2, BorderLayout.SOUTH);
                panelBotones2.setVisible(true);
                textCantidad.setText(carrito.mostrarCarrito()); //kkkkkkkkk
                add(textCantidad);
                textCantidad.setVisible(true);
            }
        });

        panelBotones.add(botonAddCar);
        panelBotones.add(botonQuitarCar);
        panelBotones.add(botonGoCar);
        panelBotones.setVisible(true);
        botonAtras.setVisible(true);
        setUpBusqueda(botonAtras, panelBotones);

        add(panelBotones, BorderLayout.SOUTH);
        panelBotones.setVisible(true);

        panelBotones2.add(botonCompletar);
        panelBotones2.add(botonAtras2);
        botonAtras2.setVisible(true);
    }

    private void verificarCarritoAdd(){
        switch (carrito.addCarrito(item)){
            case Valores.INSUFICIENTE_STOCK -> textInfo.setText("Cantidad de stock insuficiente");
            case Valores.CONTINUAR -> textInfo.setText("Artículo: " + item.getNombre() + " añadido al carrito");
        }
    }

    private void verificarCarritoQuitar(){
        switch (carrito.quitarCarrito(item)){
            case Valores.ITEM_NO_EN_CARRITO -> textInfo.setText("El item no esta en el carrito");
            case Valores.CONTINUAR -> textInfo.setText("Artículo: " + item.getNombre() + " retirado del carrito");
        }
    }

    private void setUpBusqueda(JButton botonRegresarT, JPanel panelBottom) {
        JPanel panelBusqueda = new JPanel();
        JPanel panelGeneral = new JPanel();
        panelGeneral.setLayout(new GridLayout(0, 1));

        JCheckBox checkCodigo = new JCheckBox("ID");
        JCheckBox checkNombre = new JCheckBox("Nombre");

        JTextField textoBusqueda = new JTextField(25);

        JTextArea textoInfo = new JTextArea();

        JButton botonBuscar = new JButton("Buscar");
        botonBuscar.addActionListener(e -> {
            if (!checkNombre.isSelected() && !checkCodigo.isSelected()) {
                textInfo.setText("Seleccione un método de busqueda");
            } else if (checkNombre.isSelected() && checkCodigo.isSelected()) {
                textInfo.setText("Seleccione solo uno de los métodos de busqueda");
            } else if (checkNombre.isSelected()) {
                if(textoBusqueda.getText().startsWith("PRESENTACION:")){
                    textoInfo.setText(inventario.consultarPresentacion(textoBusqueda.getText()));
                }else{
                    item = inventario.consultarNombre(textoBusqueda.getText());
                }
            } else if (checkCodigo.isSelected()) {
                item = inventario.consultarID(textoBusqueda.getText());
            }
            if (item == null) {
                textInfo.setText("No se encontró el artículo");
            }else{
                textInfo.setText("");
                textoInfo.setText(item.toString());
                textoInfo.setVisible(true);
            }
            textInfo.setText("");
        });

        JButton botonRegresar = new JButton("Regresar");
        botonRegresar.addActionListener(e -> {
            botonRegresar.setVisible(false);
            item = null;
            botonRegresarT.doClick();
            panelBusqueda.setVisible(false);
            panelGeneral.setVisible(false);
            panelBottom.setVisible(false);
        });

        panelBusqueda.add(checkNombre);
        panelBusqueda.add(checkCodigo);
        panelBusqueda.add(textoBusqueda);
        panelBusqueda.add(botonBuscar);
        add(panelBusqueda);
        panelBusqueda.setVisible(true);

        panelGeneral.add(panelBusqueda);
        panelGeneral.add(textoInfo);
        add(panelGeneral);
        panelGeneral.setVisible(true);
        panel = panelGeneral;
        panel.setVisible(true);

        panelBottom.add(botonRegresar);
        add(panelBottom, BorderLayout.SOUTH);
        panelBottom.setVisible(true);
    }

    private void setUpReportes() {
        JTextArea textReporte = new JTextArea();
        textReporte.setVisible(true);

        JButton botonReporte = new JButton("Generar Reporte");
        JButton botonRegresar = new JButton("Regresar");
        JButton botonMenos = new JButton("Registrar Salida de efectivo");
        botonRegresar.setVisible(true);

        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(0, 1));
        panelBotones.add(botonReporte);
        panelBotones.add(botonRegresar);
        add(panelBotones);
        panelBotones.setVisible(true);
        JPanel panelBot = new JPanel();
        panelBot.setLayout(new GridLayout(0, 1));
        panelBot.setVisible(false);

        botonMenos.addActionListener(e ->{
            String descripcion = JOptionPane.showInputDialog("Ingrese una descripción para la salida");
            String stringMont = JOptionPane.showInputDialog("Ingrese el monto");
            if(verificarNum(stringMont) == -1){
                textInfo.setText("Ingrese un monto válido");
            }else{
                tickets.addAjuste(verificarNum(stringMont), descripcion);
                botonReporte.doClick();
            }
        });
        botonRegresar.addActionListener(e ->{
            panelBot.setVisible(false);
            botonRegresar.setVisible(false);
            panelBotones.setVisible(false);
            textReporte.setVisible(false);
            setUpMenu();
        });
        botonReporte.addActionListener(e ->{
            String stringDinero = JOptionPane.showInputDialog("Ingrese el efectivo físico");
            if((checkString(stringDinero) == -1)){
                textInfo.setText("Ingrese un numero válido");
            }else{
                double dinero = checkString(stringDinero);
                panelBot.add(botonMenos);
                panelBot.add(botonRegresar);
                add(panelBot, BorderLayout.SOUTH);
                panelBot.setVisible(true);
                panelBotones.setVisible(false);
                String corte = tickets.generarCorte(usuario, dinero);
                textReporte.setText(corte);
                add(textReporte);
                tickets.guardarCortecompleto(corte, ajustes.getAjustes());
                //add(botonRegresar, BorderLayout.SOUTH);
            }
        });
    }

    private void setUpConsultar() {
        JPanel panelBottom = new JPanel();
        panelBottom.setLayout(new GridLayout(0, 1));
        JButton botonRegresar = new JButton("test");
        botonRegresar.addActionListener(e -> {
            botonRegresar.setVisible(false);
            setUpInventario();
        });

        JButton botonReporte = new JButton("Generar reporte de stock bajo");
        botonReporte.addActionListener(e -> {
            botonReporte.setVisible(false);
            inventario.generarLista();
        });
        botonReporte.setVisible(true);
        if (sesion.verificarSesion(usuario) == Valores.USUARIO_ADMIN) {
            panelBottom.add(botonReporte);
        }

        setUpBusqueda(botonRegresar, panelBottom);
    }

    private void setUpGestionar() {
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(0, 1));

        JButton botonMod = new JButton("Modificar stock");
        botonMod.addActionListener(e ->{
            panelBotones.setVisible(false);
            setUpMod();
        });
        JButton botonAdd = new JButton("Añadir artículo al inventario");
        botonAdd.addActionListener(e ->{
            panelBotones.setVisible(false);
            setUpAdd();
        });
        JButton botonModInv = new JButton("Modificar un artículo del inventario");
        botonModInv.addActionListener(e ->{
            panelBotones.setVisible(false);
            setUpModInv();
        });
        JButton botonRegresar = new JButton("Regresar");
        botonRegresar.addActionListener(e ->{
            panelBotones.setVisible(false);
            setUpInventario();
        });

        panelBotones.add(botonMod);
        panelBotones.add(botonAdd);
        panelBotones.add(botonModInv);
        panelBotones.add(botonRegresar);
        add(panelBotones);
        panelBotones.setVisible(true);

    }

    private void setUpMod(){
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(0, 1));

        JTextField textoStock = new JTextField(25);

        JButton botonAdd = new JButton("Añadir stock");
        botonAdd.addActionListener(e ->{
            if(!(item == null)){
                int cantidad = item.getCantidad();
                if(atraparErrMod(inventario.addInventario(verificarNum(textoStock.getText()), item.getNombre(), 1)) == Valores.CONTINUAR){
                    String razon = JOptionPane.showInputDialog("Indique información sobre la entrada (proveedor, razon)");
                    atraparErrMod(ajustes.addAjuste(item.getNombre(), razon, verificarNum(textoStock.getText()), cantidad, Valores.AJUSTE, usuario.getNombre()));
                }
            }else{
                textInfo.setText("Busque un objeto para añadir");
            }
        });
        JButton botonQuitar = new JButton("Quitar stock");
        botonQuitar.addActionListener(e ->{
            if(!(item == null)){
                int cantidad = item.getCantidad();
                if(atraparErrMod(inventario.addInventario(verificarNum(textoStock.getText()), item.getNombre(), -1)) == Valores.CONTINUAR){
                    String razon = JOptionPane.showInputDialog("¿Cual es la razón de la merma?");
                    atraparErrMod(ajustes.addAjuste(item.getNombre(), razon, verificarNum(textoStock.getText()), cantidad, Valores.AJUSTE_MERMA, usuario.getNombre()));
                }
            }else{
                textInfo.setText("Busque un objeto para añadir");
            }
        });
        JButton botonRegresar = new JButton();
        botonRegresar.addActionListener(e ->{
            setUpGestionar();
        });

        panelBotones.add(textoStock);
        panelBotones.add(botonAdd);
        panelBotones.add(botonQuitar);

        setUpBusqueda(botonRegresar, panelBotones);
    }

    private int verificarNum(String texto){
        try{
            return Integer.parseInt(texto);
        }catch(NumberFormatException e){
            textInfo.setText("Ingrese una cantidad valida");
            return -1;
        }
    }

    private Valores atraparErrMod(Valores dato){
        switch(dato){
            case Valores.INSUFICIENTE_STOCK -> {
                textInfo.setText("La cantidad es mayor a la existencia");
                return Valores.INSUFICIENTE_STOCK;
            }
            case Valores.NO_NUMERO -> {
                textInfo.setText("El campo de escritura no tiene un número");
                return Valores.NO_NUMERO;
            }
            case Valores.CONTINUAR -> {
                textInfo.setText("Modificación realizada con éxito");
                return Valores.CONTINUAR;
            }
        }
        return Valores.CONTINUAR;
    }

    private void setUpAdd(){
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
            setUpGestionar();
        });

        panelBotones.add(botonCrear);
        panelBotones.add(botonModRegresar);
        add(panelBotones, BorderLayout.SOUTH);
        panelBotones.setVisible(true);
    }

    private void verificarNewItem(String nombre, String precio, String presentacion, String minimo){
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
            textInfo.setText(error);
            return;
        }

        if(inventario.crearArticulo(nombre, itemPrecio, presentacion, itemMinimo) == Valores.ITEM_YA_EXISTE){
            textInfo.setText("El artículo ya existe");
        }else {
            textInfo.setText("Artículo creado con éxito");
        }
    }

    private void setUpModInv(){
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(0, 1));

        JButton botonRegresar = new JButton("Regresar");
        botonRegresar.addActionListener(e ->{
            item = null;
            panelBotones.setVisible(false);
            botonRegresar.setVisible(false);
            setUpGestionar();
        });
        JButton botonModMinimo = new JButton("Modificar cantidad minima");
        botonModMinimo.addActionListener(e ->{
            String cantidad = JOptionPane.showInputDialog("Ingrese la nueva cantidad minima: ");
            double newMinimo = this.checkString(cantidad);
            if(newMinimo == -1){
                textInfo.setText("Ingrese un numero");
            }else{
                inventario.cambiarMinimo(item.getNombre(), ((int) newMinimo));
            }
        });
        JButton botonModPrecio = new JButton("Modificar precio");
        botonModPrecio.addActionListener(e ->{
            String precio = JOptionPane.showInputDialog("Ingrese el nuevo precio: ");
            double newPrecio = this.checkString(precio);
            if(newPrecio == -1){
                textInfo.setText("Ingrese un numero");
            }else{
                inventario.cambiarPrecio(item.getNombre(), newPrecio);
            }
        });

        panelBotones.add(botonModMinimo);
        panelBotones.add(botonModPrecio);
        panelBotones.setVisible(false);

        setUpBusqueda(botonRegresar, panelBotones);
    }

    private double checkString(String texto){
        try{
            return Double.parseDouble(texto);
        }catch(NumberFormatException e){
            System.out.println("Error");
        }
        return -1;
    }
}