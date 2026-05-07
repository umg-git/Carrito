package service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import dto.CarritoDTO;
import repository.CarritoRepository;
import repository.ProductoRepository;

@Service
public class CarritoService{

    @Autowired
    CarritoRepository carritoRepository;
    ProductoRepository productoRepository;

    public CarritoDTO crearCarrito(CarritoDTO dto){
        return carritoRepository.save(dto);
    }

    public void agregarProducto(long carritoId, long productoId, int cantidad ) {
        productoRepository.AgregarProducto(carritoId,productoId,cantidad);
    }
}