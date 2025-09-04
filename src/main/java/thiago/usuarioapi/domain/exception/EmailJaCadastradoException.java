package thiago.usuarioapi.domain.exception;

public class EmailJaCadastradoException extends BusinessException {
    public EmailJaCadastradoException(String email) {super("E-mail já cadastrado! "+ email);}
}
