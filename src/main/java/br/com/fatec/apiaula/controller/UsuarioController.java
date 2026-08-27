package br.com.fatec.apiaula.controller;

import br.com.fatec.apiaula.model.Usuario;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    @GetMapping
    public Usuario buscarUsuario() {
        return new Usuario("Diana Brian", 19);
    }
}
