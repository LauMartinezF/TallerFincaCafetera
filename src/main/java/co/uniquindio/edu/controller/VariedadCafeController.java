package co.uniquindio.edu.controller;

import co.uniquindio.edu.models.VariedadCafe;
import co.uniquindio.edu.service.VariedadCafeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cafes")
@RequiredArgsConstructor
public class VariedadCafeController {

    private final VariedadCafeService variedadCafeService;

    @PostMapping("/registrar")
    public ResponseEntity<String> registrar(@RequestBody VariedadCafe variedadCafe) {
        variedadCafeService.registrarCafe(variedadCafe);
        return ResponseEntity.ok().body("Don Uribe ha registrado otro café");
    }

    @GetMapping("/listar")
    public ResponseEntity<List<VariedadCafe>> listar(){
        return ResponseEntity.ok().body(variedadCafeService.obtenerCafes());
    }

    @GetMapping("/{idCafe}")
    public ResponseEntity<VariedadCafe> obtenerCafeId(@PathVariable Long idCafe){
        return ResponseEntity.ok().body(variedadCafeService.buscarCafe(idCafe));
    }

}