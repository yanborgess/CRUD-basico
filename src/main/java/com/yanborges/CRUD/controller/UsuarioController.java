package com.yanborges.CRUD.controller;

import com.yanborges.CRUD.business.UsuarioService;
import com.yanborges.CRUD.infrastruture.entitys.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<Void> salvarUsuario(@RequestBody Usuario usuario){
        usuarioService.salvarUsuario(usuario);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<Usuario> buscarUsuarioPorEmail(@RequestParam("email") String email){
        return ResponseEntity.ok(usuarioService.buscarUsuarioPorEmail(email));
    }

    @DeleteMapping
    public ResponseEntity<Void> deletarUsuarioPorEmail(@RequestParam("email") String email){
        usuarioService.deletarUsuarioPorEmail(email);
        return ResponseEntity.ok().build();
    }

    /*@PutMapping
    public ResponseEntity<Void> atualizarUsuarioPorID(@RequestBody Integer id,
                                                      @RequestBody Usuario usuario){
        usuarioService.atualizarUsuarioPorID(id, usuario);
        return ResponseEntity.ok().build();
    }*/

    @PutMapping("/{id}") // O ID agora faz parte do endereço (URL)
    public ResponseEntity<Void> atualizarUsuarioPorID(
            @PathVariable Integer id, // @PathVariable extrai o ID da URL
            @RequestBody Usuario usuario // @RequestBody extrai os dados do JSON
    ) {
        usuarioService.atualizarUsuarioPorID(id, usuario);
        return ResponseEntity.ok().build();
    }

}
