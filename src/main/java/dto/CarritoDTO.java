package dto;

import java.util.List;

import model.ItemCarrito;

public class CarritoDTO {
    private long id;
    private  double total;
    private List<ItemCarrito> items;

    public CarritoDTO(long id, double total, List<ItemCarrito> items) {
        this.id = id;
        this.total = total;
        this.items = items;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public List<ItemCarrito> getItems() {
        return items;
    }

    public void setItems(List<ItemCarrito> items) {
        this.items = items;
    }


    
}