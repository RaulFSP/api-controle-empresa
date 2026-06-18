package app.service;

import app.exception.PessoaNaoEncontradaException;
import app.model.Pessoa;
import app.repository.PessoaRepository;

public class PessoaFinder {
  private final PessoaRepository pessoaRepository;

  public PessoaFinder(PessoaRepository pessoaRepository) {
    super();
    this.pessoaRepository = pessoaRepository;
  }

  public Pessoa findById(Long id) {
    return pessoaRepository
      .findById(id)
      .orElseThrow(() -> new PessoaNaoEncontradaException(id));
  }
}
