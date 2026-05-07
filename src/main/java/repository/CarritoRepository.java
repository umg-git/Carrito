package repository;

import java.util.ArrayList;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import dto.CarritoDTO;

@Repository
public interface CarritoRepository extends CrudRepository<CarritoDTO, Long> {
    public abstract ArrayList<CarritoDTO> finDtos(Integer id);
}
