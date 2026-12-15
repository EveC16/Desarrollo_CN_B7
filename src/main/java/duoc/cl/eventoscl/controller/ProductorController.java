package duoc.cl.eventoscl.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import duoc.cl.eventoscl.dto.UsuarioDTO;
import duoc.cl.eventoscl.service.ProducirMensajeService;

@RestController 
@RequestMapping("/api")
public class ProductorController {

    private final ProducirMensajeService producirMensajeService;

    public ProductorController(ProducirMensajeService producirMensajeService) {
        this.producirMensajeService = producirMensajeService;
    }

    @PostMapping("/mensajes")
    public ResponseEntity<String> enviar(@RequestBody String mensaje){
        producirMensajeService.enviarMensaje(mensaje);
        return ResponseEntity.ok("Mensaje enviado: " + mensaje);
    }

    @PostMapping("/usuarios")
      public ResponseEntity<String> enviarObjetoUsuario(@RequestBody UsuarioDTO usuario){
        producirMensajeService.enviarObjeto(usuario);
        return ResponseEntity.ok("Mensaje enviado: " + usuario.toString());
    }

    @PostMapping("/productos")
      public ResponseEntity<String> enviarObjetopProductos(@RequestBody ProductoDTO producto){
        producirMensajeService.enviarObjeto(producto);
        return ResponseEntity.ok("Mensaje enviado: " + producto.toString());
    }

   

}
