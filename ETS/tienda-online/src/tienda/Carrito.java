package tienda;

/**
 * Cálculos sobre el carrito de una tienda online.
 * Cada posición del array es el precio en euros de un producto (una unidad).
 */
public class Carrito {

    public static final double ENVIO_GRATIS_DESDE = 50.0;
    public static final double PRECIO_CARO = 10.0;

    /**
     * Calcula el importe total del carrito, céntimos incluidos.
     *
     * @param precios precios de los productos
     * @return suma de todos los precios
     */
    public static double total(double[] precios) {
        double total = 0;
        for (int i = 0; i < precios.length; i++) {
            total += precios[i];
        }
        return total;
    }

    /**
     * Devuelve el precio del producto más caro del carrito.
     *
     * @param precios precios de los productos (al menos uno)
     * @return el precio más alto
     */
    public static double productoMasCaro(double[] precios) {
        double masCaro = precios[0];
        for (int i = 1; i < precios.length; i++) {
            if (precios[i] > masCaro) {
                masCaro = precios[i];
            }
        }
        return masCaro;
    }

    /**
     * Indica si el pedido tiene envío gratis: a partir de {@link #ENVIO_GRATIS_DESDE} euros,
     * es decir, con un importe mayor o igual que esa cantidad.
     *
     * @param importe importe total del pedido
     * @return true si el envío es gratis
     */
    public static boolean envioGratis(double importe) {
        return importe >= ENVIO_GRATIS_DESDE;
    }

    /**
     * Cuenta los productos caros: precio mayor o igual que {@link #PRECIO_CARO}.
     *
     * @param precios precios de los productos
     * @return número de productos caros
     */
    public static int contarProductosCaros(double[] precios) {
        int caros = 0;
        for (int i = 0; i < precios.length; i++) {
            if (precios[i] >= PRECIO_CARO) {
                caros++;
            }
        }
        return caros;
    }

    /**
     * Calcula el porcentaje de productos caros del carrito (de 0.0 a 100.0).
     *
     * @param precios precios de los productos (al menos uno)
     * @return porcentaje de productos caros
     */
    public static double porcentajeProductosCaros(double[] precios) {
        double caros = contarProductosCaros(precios);
        return caros / precios.length * 100;
    }
}
