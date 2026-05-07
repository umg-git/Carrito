package model;

import java.time.LocalDateTime;
import java.util.List;

public class carrito {
    private long id;
    private  LocalDateTime fechaCreacion;
    private List<ItemCarrito> items;

    public carrito(long id, LocalDateTime fechaCreacion, List<ItemCarrito> items) {
        this.id = id;
        this.fechaCreacion = fechaCreacion;
        this.items = items;
    }
    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }
    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }
    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
    public List<ItemCarrito> getItems() {
        return items;
    }
    public void setItems(List<ItemCarrito> items) {
        this.items = items;
    }
}
