package thiago.usuarioapi.application.mapper;


import org.mapstruct.*;
import thiago.usuarioapi.application.dto.UsuarioRequest;
import thiago.usuarioapi.application.dto.UsuarioResponse;
import thiago.usuarioapi.application.dto.UsuarioUpdateRequest;
import thiago.usuarioapi.domain.entity.Usuario;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "senhaHash", ignore = true) // será setado no Service
    @Mapping(target = "criadoEm", ignore = true)
    @Mapping(target = "atualizadoEm", ignore = true)
    Usuario toEntity(UsuarioRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "senhaHash", ignore = true)
    @Mapping(target = "email", ignore = true) // não permitimos alterar email neste exemplo
    Usuario update(@MappingTarget Usuario entity, UsuarioUpdateRequest request);


    UsuarioResponse toResponse(Usuario entity);
}

