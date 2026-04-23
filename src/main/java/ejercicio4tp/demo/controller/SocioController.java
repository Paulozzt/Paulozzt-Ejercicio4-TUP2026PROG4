package ejercicio4tp.demo.controller;
import ejercicio4tp.demo.dto.*;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/socios")
public class SocioController {

    @PostMapping
    public ResponseEntity<String> crearSocio(@Validated @RequestBody SocioRequestDTO socio) {
        return ResponseEntity.ok("Socio válido");
    }


}
