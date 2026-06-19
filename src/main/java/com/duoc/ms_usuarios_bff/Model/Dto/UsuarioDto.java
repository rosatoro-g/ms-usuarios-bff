package com.duoc.ms_usuarios_bff.Model.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioDto {
    private Long id;
    private String email;
    private String contrasena;
    private String nombreCompleto;
    private String telephone;
    private String rol;
    private String estado;
}