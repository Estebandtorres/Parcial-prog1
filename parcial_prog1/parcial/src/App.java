public class App {
    public static void main(String[] args) throws Exception {
        Productos p1 = new Productos("H12J", "Nose", 10.0);

        p1.mostrarDatos();

        ProductoTecnologico t1 = new ProductoTecnologico("JFE31", "Esta bueno", 10000, 5);

        t1.mostrarDatos();

        ProductoOficina o1 = new ProductoOficina("HC302", "Pa el laburo", 800000, "Perez");
        o1.mostrarDatos();

        System.out.println("-------------------------------------------------------");

        Tienda ti1 = new Tienda("Tienda Esteban");

        ti1.agregarInventario(t1);
        ti1.agregarInventario(o1);
        ti1.agregarInventario(p1);

        ti1.mostrarInventario();

        System.out.println("---------------------------------------------------");
        
        System.out.println("El valor total es de: " + ti1.calcularValorTotal());

        System.out.println("-----------------------------------------------------");

        ti1.ordenarPrecio();

        ti1.mostrarInventario();


    }
}
