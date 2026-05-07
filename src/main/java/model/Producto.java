package model;


public class Producto {
    private long id;
    private  int cantidad;
    private double precio;
    private  int stock;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public Producto(long id, int cantidad, double precio, int stock) {
        this.id = id;
        this.cantidad = cantidad;
        this.precio = precio;
        this.stock = stock;
    }

    
}
