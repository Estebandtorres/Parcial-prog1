public class ProductoOficina extends Productos {
    private String proveedor;

    public ProductoOficina(String codigo, String descripcion, double precio, String proveedor){
        super(codigo, descripcion, precio);
        this.proveedor = proveedor;
    }
    public String getProveedor(){
        return this.proveedor;
    }
    public void setProveedor(String proveedor){
        this.proveedor = proveedor;
    }

    public void mostrarDatos(){
        System.out.println("Tecnologia: " + this.getDescripcion() + " - Proveedor: " + this.getProveedor() + " Meses -" + " Precio: " + "$ " + this.getPrecio());  
    }

    @Override
    public String getTipo(){
        return "Producto De oficina";
    }
}
