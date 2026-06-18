package app;

import app.dto.request.PessoaCreateRequest;
import app.model.Natureza;
import app.model.Pessoa;

public class Dados {

  public static Pessoa createPessoaFisica() {
    return new Pessoa("fulano", Natureza.FISICA, "123456");
  }

  public static PessoaCreateRequest createPessoaFisicaRequest() {
    return new PessoaCreateRequest("fulano", Natureza.FISICA, "123456");
  }
}
