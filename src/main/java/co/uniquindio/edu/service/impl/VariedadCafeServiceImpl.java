package co.uniquindio.edu.service.impl;

import co.uniquindio.edu.models.VariedadCafe;
import co.uniquindio.edu.repo.VariedadCafeRepo;
import co.uniquindio.edu.service.VariedadCafeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VariedadCafeServiceImpl implements VariedadCafeService {

    private final VariedadCafeRepo variedadCafeRepo;

    @Override
    public void registrarCafe(VariedadCafe cafe) {
        variedadCafeRepo.save(cafe);
    }

    @Override
    public VariedadCafe buscarCafe(Long id) {
        return variedadCafeRepo.findById(id).get();
    }

    @Override
    public List<VariedadCafe> obtenerCafes() {
        return variedadCafeRepo.findAll();
    }

}