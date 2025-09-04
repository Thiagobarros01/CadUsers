package thiago.usuarioapi.application.dto;

import java.time.LocalDateTime;

public record UsuarioResponse(
        Long id,
        String nome,
        String email,
        LocalDateTime criadoEm,
        LocalDateTime atualizadoEm
)
{}
