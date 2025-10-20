package com.javaluis.cadastro_usuario.controller;

import com.javaluis.cadastro_usuario.business.usuarioService;
import com.javaluis.cadastro_usuario.infrastructure.entity.usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
public class usuarioController {
    private  final usuarioService service;

    // usar anotacao requeiredallargscontrution ou usar codigo abaixo
    //public usuarioController(usuarioService service) {
      //  this.service = service;
    //}

    @PostMapping()
    public ResponseEntity<Void> salvarUsuario(@RequestBody usuario user)
    {
          service.salvarUsuario(user);

          return  ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<usuario> buscaUsuarioPorEmail(@RequestParam String email)
    {
       return ResponseEntity.ok(service.buscaUsuarioPorEmail(email));
    }

    @DeleteMapping
    public  ResponseEntity<Void> deletarUsuarioPorEmail(@RequestParam String email)
    {
        service.deletarUsuarioPorEmail(email);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public  ResponseEntity<Void> atualizaUsuarioPorId(@RequestParam Integer Id, @RequestBody usuario user)
    {
        service.atualizarUsuarioPorId(Id,user);
        return  ResponseEntity.ok().build();
    }
}
