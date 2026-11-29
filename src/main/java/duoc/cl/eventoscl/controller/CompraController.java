package duoc.cl.eventoscl.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import duoc.cl.eventoscl.entity.Compra;
import duoc.cl.eventoscl.service.CompraService;

@RestController
@RequestMapping("/api/compras")
public class CompraController {

    private final CompraService compraService;

    public CompraController(CompraService compraService) {
        this.compraService = compraService;
    }

    @GetMapping 
    public ResponseEntity<List<Compra>> listarCompras(){
        return ResponseEntity.ok(compraService.listarCompras());
    }

    // Genera tickets. (SEMANA VI)
    @PostMapping
    public ResponseEntity<Compra> crearCompra(@RequestBody Compra compra){
        Compra compraGuardada = compraService.guardar(compra);
        return ResponseEntity.status(HttpStatus.CREATED).body(compraGuardada);
    }

}
