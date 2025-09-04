package thiago.usuarioapi.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import thiago.usuarioapi.application.dto.UsuarioRequest;
import thiago.usuarioapi.application.dto.UsuarioResponse;
import thiago.usuarioapi.application.dto.UsuarioUpdateRequest;
import thiago.usuarioapi.application.mapper.UsuarioMapper;
import thiago.usuarioapi.domain.entity.Usuario;
import thiago.usuarioapi.domain.exception.EmailJaCadastradoException;
import thiago.usuarioapi.domain.exception.NotFoundException;
import thiago.usuarioapi.domain.repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final UsuarioMapper mapper;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository repository, UsuarioMapper mapper, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.mapper = mapper;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UsuarioResponse criar(UsuarioRequest request) {
        if (repository.existsByEmail(request.email())) {
            throw new EmailJaCadastradoException(request.email());
        }
        Usuario novo = mapper.toEntity(request);
        novo.setSenhaHash(passwordEncoder.encode(request.senha()));
        Usuario salvo = repository.save(novo);
        return mapper.toResponse(salvo);

    }

    @Transactional(readOnly = true)
    public Page<UsuarioResponse> listar(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::toResponse);
    }

    @Transactional(readOnly = true)
    public UsuarioResponse buscarPorId(Long id) {
        return repository.findById(id).map(mapper::toResponse)
                .orElseThrow(()-> new NotFoundException("Usuário não encontrado: id=" + id));

    }

    @Transactional
    public UsuarioResponse atualizar(Long id, UsuarioUpdateRequest request) {
        Usuario usuario = repository.findById(id)
                .orElseThrow(()-> new NotFoundException("Usuário não encontrado: id" + id));
          mapper.update(usuario, request);

          return mapper.toResponse(repository.save(usuario));
    }

    @Transactional
    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new NotFoundException("Usuário não encontrado: id=" + id);
        }
        repository.deleteById(id);
    }

}
