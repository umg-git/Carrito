package repository;

import java.util.ArrayList;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import model.Producto;

@Repository
public interface ProductoRepository extends CrudRepository<Producto, Long> {
    public abstract ArrayList<Producto> AgregarProducto(long carritoId, long productoId, int cantidad);
}
