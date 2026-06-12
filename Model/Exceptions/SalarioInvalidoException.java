package ProjetoFixo.Model.Exceptions;

// Exceção UNCHECKED
public class SalarioInvalidoException extends RuntimeException {
        public SalarioInvalidoException(String mensagem){
            super(mensagem);
        }
}
