package app.exception;

public class PessoaNaoEncontradaException extends RuntimeException {
  private static final long serialVersionUID = 1L;

  public PessoaNaoEncontradaException(Long id) {
    super(String.format("Pessoa de ID %d não encontrada", id));
  }
}
