package br.com.fatec.apiaula.controller;

import br.com.fatec.apiaula.model.Usuario;
import br.com.fatec.apiaula.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public ResponseEntity<List<Usuario>> listar() {
        return ResponseEntity.ok(usuarioService.listar());
    }

    @GetMapping("/{indice}")
    public ResponseEntity<Usuario> buscarPorIndice(@PathVariable int indice) {
        Usuario usuario = usuarioService.buscarPorIndice(indice);
        if (usuario == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(usuario);
    }

    @PostMapping
    public ResponseEntity<Usuario> adicionar(@RequestBody Usuario usuario) {
        Usuario novoUsuario = usuarioService.adicionar(usuario);
        return ResponseEntity.status(201).body(novoUsuario);
    }

    @PutMapping("/{indice}")
    public ResponseEntity<Usuario> atualizar(
            @PathVariable int indice,
            @RequestBody Usuario usuario) {
        Usuario usuarioAtualizado = usuarioService.atualizar(indice, usuario);
        if (usuarioAtualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(usuarioAtualizado);
    }

    @DeleteMapping("/{indice}")
    public ResponseEntity<Void> deletar(@PathVariable int indice) {
        boolean removido = usuarioService.deletar(indice);
        if (!removido) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}