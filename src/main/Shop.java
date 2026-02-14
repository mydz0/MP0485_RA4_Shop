package main;

import java.util.ArrayList;
import model.Product;
import model.Sale;
import java.util.Scanner;
import model.Cliente;
import model.Employee;

public class Shop {

    private Amount cash = new Amount(100.00);
    private final ArrayList<Product> inventory = new ArrayList<>();
    private final ArrayList<Sale> sales = new ArrayList<>();
    private Amount totalSales = new Amount(0.0);
    private boolean isInitializing = false;

    final static double TAX_RATE = 1.04;

    public static void main(String[] args) {
        Shop shop = new Shop();

        shop.loadInventory();
        while (!shop.initSession()) {
            System.err.println("Usuario o password incorrectos");
            // entra en bucle hasta que se inserte usuario o contraseña correctos
        }

        Scanner scanner = new Scanner(System.in);
        int opcion = 0;
        boolean exit = false;

        do {
            System.out.println("\n");
            System.out.println("===========================");
            System.out.println("Menu principal miTienda.com");
            System.out.println("===========================");
            System.out.println("1) Contar caja");
            System.out.println("2) A\u00f1adir producto");
            System.out.println("3) A\u00f1adir stock");
            System.out.println("4) Marcar producto proxima caducidad");
            System.out.println("5) Ver inventario");
            System.out.println("6) Venta");
            System.out.println("7) Ver ventas");
            System.out.println("8) Mostrar importe total de todas las ventas");
            System.out.println("9) Eliminar producto");
            System.out.println("10) Salir programa"); //changed the 10 to 9
            System.out.print("Seleccione una opcion: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    shop.showCash();
                    break;

                case 2:
                    shop.addProduct();
                    break;

                case 3:
                    shop.addStock();
                    break;

                case 4:
                    shop.setExpired();
                    break;

                case 5:
                    shop.showInventory();
                    break;

                case 6:
                    shop.sale();
                    break;

                case 7:
                    shop.showSales();
                    break;

                case 8:
                    shop.totalSales();
                    break;

                case 9:
                    shop.removeProduct();
                    break;

                case 10:
                    exit = true;
                    break;
            }
        } while (!exit);
        scanner.close();
    }

    public boolean initSession() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduzca numero de empleado:");
        int user = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Introduzca password");
        String password = scanner.nextLine();

        Employee employee = new Employee("Empleado");
        return employee.login("Empleado", user, password);

    }

    /**
     * load initial inventory to shop
     */
    public void loadInventory() {
        isInitializing = true;
        //add initial publicPrice
        addProduct(new Product("Manzana", new Amount(5.00), new Amount(10.00), true, 10));
        addProduct(new Product("Pera", new Amount(5.00), new Amount(20.00), true, 20));
        addProduct(new Product("Hamburguesa", new Amount(5.00), new Amount(30.00), true, 30));
        addProduct(new Product("Fresa", new Amount(5.00), new Amount(5.00), true, 20));
        isInitializing = false;

    }

    /**
     * show current total cash
     */
    //added the cash 
    private void showCash() {
        System.out.println("Dinero actual: " + (cash).toString());
    }

    /**
     * add a new product to inventory getting data from console
     */
    /**
     * add a product to inventory
     *
     */
    public void addProduct() {
        /* if (isInventoryFull()) {
            System.out.println("No se pueden añadir más productos");
            return;
        }*/

        Scanner scanner = new Scanner(System.in);
        System.out.print("Nombre: ");
        String name = scanner.nextLine();

        if (findProduct(name) != null) {
            System.out.println("El producto ya existe");
            return;
        }

        System.out.print("Precio publico: ");
        double publicPrice = scanner.nextDouble();
        System.out.print("Precio mayorista: ");
        double wholesalerPrice = scanner.nextDouble();
        System.out.print("Stock: ");
        int stock = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        addProduct(new Product(name, new Amount(publicPrice), new Amount(wholesalerPrice), true, stock));
    }

    public void addProduct(Product product) {
        inventory.add(product); // Siempre añade, sin condiciones
        if (!isInitializing) {
            System.out.println("Producto añadido: " + product.getName());
        }
    }

    /**
     * add stock for a specific product
     */
    public void addStock() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Seleccione un nombre de producto: ");
        String name = scanner.next();
        Product product = findProduct(name);

        if (product != null) {
            // ask for stock
            System.out.print("Seleccione la cantidad a a\u00f1adir: ");
            int stock = scanner.nextInt();
            // update stock product
            product.setStock(product.getStock() + stock); //sums the recent stock w/ the stock inserted. It updates the stock w/ set.
            System.out.println("Stock actualizado: " + product.getStock());

        } else {
            System.out.println("No se ha encontrado el producto con nombre " + name);
        }
    }

    /**
     * set a product as expired
     */
    private void setExpired() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Seleccione un nombre de producto: ");
        String name = scanner.next();

        Product product = findProduct(name);

        if (product != null) {
            product.expire();
            System.out.println("Producto marcado como próxima caducidad: " + name);
        } else {
            System.out.println("Producto no encontrado: " + name);
        }
    }

    /**
     * show all inventory
     */
    //product.getName() - shows the content of the inventory
    public void showInventory() {
        if (inventory.isEmpty()) {
            System.out.println("Inventario vacío");
            return;
        }

        System.out.println("Contenido actual de la tienda:");
        for (Product product : inventory) {
            if (product != null) {
                System.out.println(product.toString());

            }
        }

    }

    /**
     * make a sale of products to a client
     */
    public void sale() {
        // ask for client name
        Scanner sc = new Scanner(System.in);
        System.out.println("Realizar venta, escribir nombre cliente");
        String client = sc.nextLine();
        Cliente cliente = new Cliente(client);
        

        // sale product until input name is not 
        ArrayList<Product> productSale = new ArrayList<>();
        double totalAmount = 0.0;

        //int productCount = 0;// counter for the products
        //Product[] productSale = new Product[10];//array for the sales
        while (true) {
            System.out.println("Introduce el nombre del producto, escribir 0 para terminar:");
            String name = sc.nextLine();

            if (name.equals("0")) {
                break;
            }
            Product product = findProduct(name);
            if (product != null && product.isAvailable() && product.getStock() > 0) {
                productSale.add(product);
                totalAmount += product.getPublicPrice().getValue();
                product.setStock(product.getStock() - 1);
                if (product.getStock() == 0) {
                    product.setAvailable(false);
                }
                System.out.println("Producto añadido: " + name);
            } else {
                System.out.println("Producto no disponible o sin stock: " + name);
            }
        }

        if (productSale.isEmpty()) {
            System.out.println("Venta cancelada: no se añadieron productos");
            System.out.println("Saldo actual: " + cliente.getBALANCE());
            return;
        }

        totalAmount *= TAX_RATE;
        Amount totalAmountP = new Amount(totalAmount);

        //reducir stock
        for (Product product : productSale) {
            product.setStock(product.getStock() - 1);
            if (product.getStock() == 0) {
                product.setAvailable(false);
            }
        }

        //actualizar caja 
        cash = new Amount(cash.getValue() + totalAmount);
        totalSales = new Amount(totalSales.getValue() + totalAmount);
        sales.add(new Sale(cliente, productSale, totalAmountP));

        boolean pago = cliente.pay(totalAmountP);
        if (pago) {
            System.out.println("Venta realizada con éxito. Total: " + totalAmountP.toString());
            System.out.println("Saldo restante: " + cliente.getBALANCE() + " euros");
        } else {
            System.out.println("Venta realizada con éxito. Total: " + totalAmountP.toString());
            System.out.println("Cliente debe: " + cliente.getBALANCE() + " euros");
        }

    }

    /**
     * show all sales
     */
    private void showSales() {
        boolean vacio = false;
        System.out.println("Lista de ventas:");
        for (Sale sale : sales) {
            if (sale != null) {
                System.out.println(sale.toString());
                vacio = true;
            }
        }

        if (!vacio) {
            System.out.println("No se han realizado ventas");
        }
    }

    /**
     * check if inventory is full or not
     *
     * @param name
     * @return true if inventory is full
     */
    /*public boolean isInventoryFull() {
        return inventory.size() > 10;
    }

    /**
     * find product by name
     *
     * @param name
     * @return product found by name
     */
    public Product findProduct(String name) {
        for (Product product : inventory) {
            if (product.getName().equalsIgnoreCase(name)) {
                return product;
            }
        }
        return null;
    }

    private void totalSales() {
        if (totalSales.getValue() < 1) {
            System.out.println("No se ha realizado ninguna venta");
        } else {
            System.out.println("Importe total de todas las ventas: " + new Amount(totalSales.getValue()).toString());
        }

    }

    public void removeProduct() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nombre del producto a eliminar:");
        String name = scanner.nextLine();
        Product product = findProduct(name);

        if (product != null) {
            inventory.remove(product);
            System.out.println(name + " eliminado");
        } else {
            System.out.println(name + " no encontrado");
        }
    }
}
