package vic.dominio;

public class Medicina {

    // Atributos
    private String codigo;
    private String nombre;
    private String laboratorio;
    private String precio;
    private String stock;
    private String fechaVencimiento;

    // Constructor vacío
    public Medicina() {
    }

    // Constructor anterior
    public Medicina(String codigo, String nombre, String laboratorio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.laboratorio = laboratorio;
    }

    // Constructor con seis parámetros
    public Medicina(String codigo, String nombre, String laboratorio,
                    String precio, String stock, String fechaVencimiento) {

        this.codigo = codigo;
        this.nombre = nombre;
        this.laboratorio = laboratorio;
        this.precio = precio;
        this.stock = stock;
        this.fechaVencimiento = fechaVencimiento;
    }

    // Métodos get
    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getLaboratorio() {
        return laboratorio;
    }

    public String getPrecio() {
        return precio;
    }

    public String getStock() {
        return stock;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    // Métodos set
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setLaboratorio(String laboratorio) {
        this.laboratorio = laboratorio;
    }

    public void setPrecio(String precio) {
        this.precio = precio;
    }

    public void setStock(String stock) {
        this.stock = stock;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }
}