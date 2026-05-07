package dto;

import java.time.LocalDateTime;
import java.util.List;

import model.ItemCarrito;

public class AgregarProductoDTO {
    private long carritoId;
    private LocalDateTime fechaCreacion;
    private List<ItemCarrito> items;

    
    public AgregarProductoDTO(long carritoId, LocalDateTime fechaCreacion, List<ItemCarrito> items) {
        this.carritoId = carritoId;
        this.fechaCreacion = fechaCreacion;
        this.items = items;
    }
    public long getCarritoId() {
        return carritoId;
    }
    public void setCarritoId(long carritoId) {
        this.carritoId = carritoId;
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
