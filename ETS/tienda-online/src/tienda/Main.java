package tienda;

public class Main {

    public static void main(String[] args) {
        double[] precios = {12.50, 7.25, 10.50, 3.75, 4.00, 12.00};

        double total = Carrito.total(precios);

        System.out.println("=== Resumen del carrito ===");
        System.out.println("Productos en el carrito: " + precios.length);
        System.out.println("Total: " + total + " €");
        System.out.println("Producto más caro: " + Carrito.productoMasCaro(precios) + " €");
        System.out.println("Envío gratis: " + (Carrito.envioGratis(total) ? "sí" : "no"));
        System.out.println("Productos caros (10 € o más): " + Carrito.contarProductosCaros(precios));
        System.out.println("Porcentaje de productos caros: " + Carrito.porcentajeProductosCaros(precios) + " %");
    }
}
