package com.duoc.ms_usuarios_bff.Repository;

import com.duoc.ms_usuarios_bff.Model.Dto.UsuarioDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "ms-usuarios-bs", url = "http://localhost:8181")
public interface UsuarioFeignClient {
    @PostMapping("/api/bs/usuarios")
    UsuarioDto registrar(@RequestBody UsuarioDto usuarioDto);

}
