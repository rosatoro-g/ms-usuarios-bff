package com.duoc.ms_usuarios_bff.Controller;


import com.duoc.ms_usuarios_bff.Model.Dto.UsuarioDto;
import com.duoc.ms_usuarios_bff.Repository.UsuarioFeignClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bff/usuarios")

public class UsuarioController {
    @Autowired
    private UsuarioFeignClient usuarioBsFeignClient;

    @PostMapping("/registrar")
    public ResponseEntity<UsuarioDto> registrarUsuario(@RequestBody UsuarioDto usuarioDto) {
        // Delegamos la petición a la capa de negocio usando nuestro cliente Feign
        UsuarioDto usuarioCreado = usuarioBsFeignClient.registrar(usuarioDto);

        // Retornamos la respuesta final con un estado 200 OK
        return ResponseEntity.ok(usuarioCreado);
    }
}