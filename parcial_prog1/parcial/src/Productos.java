public class Productos{
    private String codigo;
    private String descricpcion;
    private double precio;

    public Productos (String codigo, String descripcion, double precio){
        this.codigo = codigo;
        this.descricpcion = descripcion;
        this.precio = precio;
    }
    public String getCodigo(){
        return this.codigo;
    }

    public void setCodigo(String codigo){
        this.codigo = codigo;
    }
    
    
    public String getDescripcion(){
        return this.descricpcion;
    }

    public void setDescripcion(String descripcion){
        this.descricpcion = descripcion;
    }

    
    public double getPrecio(){
        return this.precio;
    }

    public void setPrecio(double precio){
        this.precio = precio;
    }

    public void mostrarDatos(){
        System.out.println("Codigo: " + this.getCodigo() + " - " + this.descricpcion + " - " + "$ " + this.getPrecio());

    }

    public String getTipo(){
        return "Producto";
    }

}