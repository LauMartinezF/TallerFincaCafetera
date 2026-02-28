package co.uniquindio.edu.service;

import co.uniquindio.edu.models.VariedadCafe;
import java.util.List;


public interface VariedadCafeService {
    void registrarCafe(VariedadCafe cafe);
    VariedadCafe buscarCafe(Long id);
    List<VariedadCafe> obtenerCafes();
}