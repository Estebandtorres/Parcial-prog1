public class ProductoTecnologico extends Productos {
    private int garantiaMeses;

    public ProductoTecnologico(String codigo, String descripcion, double precio, int garantiaMeses){
        super(codigo, descripcion, precio);
        this.garantiaMeses = garantiaMeses;

    }

    public int getGarantiaMeses(){
        return this.garantiaMeses;
    }

    public void setGarantiaMeses(int garantiaMeses){
        this.garantiaMeses = garantiaMeses;
    }

    public void mostrarDatos(){
        System.out.println("Tecnologia: " + this.getDescripcion() + " - Garantia: " + this.getGarantiaMeses() + " Meses -" + " Precio: " + "$ " + this.getPrecio());  
    }

    @Override
    public String getTipo(){
        return "Producto tecnologico";
    }

}
