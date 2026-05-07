package controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dto.CarritoDTO;
import model.carrito;
import service.CarritoService;

@RestController
@RequestMapping("/carrito")
public class CarritoController {

    @Autowired
    CarritoService service;

    @PostMapping()
    public CarritoDTO creCarrito(@RequestBody CarritoDTO dto){
        return this.service.crearCarrito(dto);
    }
}
