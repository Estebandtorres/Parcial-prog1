public class Tienda {
    private String nombre;
    private Productos[] inventario;
    private int contadorProductos;

    public Tienda(String nombre){
        this.nombre = nombre;
        this.inventario = new Productos[10];
        this.contadorProductos = 0;

    }

    public String getNombre(){
        return this.nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }  

    public void agregarInventario(Productos p){
        inventario[contadorProductos] = p;
        contadorProductos++;
        
    }

    public void mostrarInventario(){
        for(int i = 0; i < contadorProductos; i++){
            System.out.println("Producto: " + this.inventario[i].getCodigo() + " - Descripcion: " + this.inventario[i].getDescripcion() + " - Precio: $" + this.inventario[i].getPrecio());
        }

    }

    public double calcularValorTotal(){
        double Valor = 0;
        for(int i = 0; i < contadorProductos ; i++){
            Valor = Valor + inventario[i].getPrecio();
        }

            return Valor;
    }

    public void ordenarPrecio(){
        for(int i = 0; i < contadorProductos - 1; i++){
            
            for(int j = 0; j < contadorProductos - i - 1; j++){

                if(inventario[j].getPrecio() > inventario[j + 1].getPrecio()){
                    Productos temp = inventario[j];
                    inventario[j] = inventario[j + 1];
                    inventario[j + 1] = temp;
                }
            }
        }
    }


    public void buscarProduc(String tipo){
        for(int i = 0; i < contadorProductos; i++){
            if (this.inventario[i].getTipo().equalsIgnoreCase(tipo)) {
                System.out.println("Se encontro la cantidad de productos" + this.contadorProductos);
                inventario[i].getDescripcion();
            }

        }
       
    }
}
