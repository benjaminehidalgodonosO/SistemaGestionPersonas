package cl.tienda.magica.Model;

public abstract class ItemMagico {
    private String codigo;
    private String nombre;
    private String rareza;
    private int stock;
    private String estado;
    private String tipo;

    protected ItemMagico(){
    }

    public ItemMagico(String codigo, String nombre, String rareza, int stock, String estado, String tipo) {
        setCodigo(codigo);
        setNombre(nombre);
        setRareza(rareza);
        setStock(stock);
        setEstado(estado);
        setTipo(tipo);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRareza() {
        return rareza;
    }

    public void setRareza(String rareza) {
        this.rareza = rareza;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}