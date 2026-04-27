package ort.edu.pnt.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ort.edu.pnt.body.UsuarioBody;
import ort.edu.pnt.model.Usuario;
import ort.edu.pnt.service.UsuarioService;

import java.util.List;

@Controller
@RequestMapping("/usuario")
public class UsuarioController {
    private UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/bienvenida")
    public String displayMessage(Model model) {

        model.addAttribute("message", "Hello, World!");
        return "messageView";
    }

    @GetMapping("/listar")
    public List dameUsuarios() {
        return usuarioService.getAllUsuarios();
    }

    @PostMapping("/crear")
    public ResponseEntity<Usuario> crearUsuario(@RequestBody UsuarioBody body) {
        Usuario usuario = usuarioService.crearUsuario(body);
        return ResponseEntity.status(HttpStatus.CREATED).body(usuario);
    }

    @PutMapping("/modificar")
    public ResponseEntity<Usuario> modificarUsuario(@RequestBody UsuarioBody body) {
        Usuario usuario = usuarioService.modificarUsuario(body);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(usuario);
    }

    /**
     * Modificacion parcial
     * @return
     */
    @PatchMapping("/modificarParte")
    public ResponseEntity<Usuario>  modificarUsuarioParcial(@RequestParam String nombre,
                                                            @RequestParam String email) {
        Usuario usuario = usuarioService.modificarParteUsuario(nombre, email);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(usuario);
    }

    @DeleteMapping("/borrar")
    public ResponseEntity<Object>  borrarUsuario(@RequestParam String email) {
        boolean eliminado = usuarioService.borrarUsuario(email);
        if (eliminado) {
            return ResponseEntity.accepted().build();
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Usuario no encontrado");
        }
    }
}
