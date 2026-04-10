package com.auth.Controller;

import com.auth.Entity.Usuario;
import com.auth.Service.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UsuarioController {
    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @PostMapping("/usuarios")
    public Usuario crear(@RequestBody Usuario usuario) {
        return service.guardar(usuario);
    }

    @GetMapping("/usuarios")
    public List<Usuario> listar() {
        return service.listar();
    }

    @GetMapping("/usuarios/{id}")
    public Usuario obtener(@PathVariable Long id) {
        return service.buscarPorId(id).orElse(null);
    }

    @DeleteMapping("/usuarios/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }

    @PostMapping("/login")
    public String login(@RequestBody Usuario usuario) {
        boolean valido = service.login(usuario.getUsername(), usuario.getPassword());
        return valido ? "Login correcto" : "Credenciales inválidas";
    }
}