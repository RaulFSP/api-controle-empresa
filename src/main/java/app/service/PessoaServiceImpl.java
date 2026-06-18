package app.service;

import app.dto.request.PessoaCreateRequest;
import app.dto.request.PessoaUpdateRequest;
import app.dto.response.PessoaResponse;
import app.dto.response.PessoaSummaryResponse;
import app.mapper.PessoaMapper;
import app.model.Pessoa;
import app.repository.PessoaRepository;
import jakarta.transaction.Transactional;

public class PessoaServiceImpl implements PessoaService {
  private final PessoaRepository pessoaRepository;
  private final PessoaFinder pessoaFinder;
  private final PessoaMapper pessoaMapper;

  public PessoaServiceImpl(
    PessoaRepository pessoaRepository,
    PessoaFinder pessoaFinder,
    PessoaMapper pessoaMapper
  ) {
    super();
    this.pessoaRepository = pessoaRepository;
    this.pessoaFinder = pessoaFinder;
    this.pessoaMapper = pessoaMapper;
  }

  @Override
  public PessoaResponse findPessoaResponseById(Long id) {
    Pessoa pessoa = pessoaFinder.findById(id);
    return pessoaMapper.toPessoaResponse(pessoa);
  }

  @Transactional
  @Override
  public PessoaSummaryResponse createPessoa(PessoaCreateRequest request) {
    Pessoa pessoa = pessoaMapper.toModel(request);
    pessoaRepository.save(pessoa);
    return pessoaMapper.toSummaryResponse(pessoa);
  }

  @Transactional
  @Override
  public void updatePessoaById(Long id, PessoaUpdateRequest request) {
    Pessoa pessoa = pessoaFinder.findById(id);
    pessoaMapper.update(request, pessoa);
    pessoaRepository.save(pessoa);
  }

  @Transactional
  @Override
  public void deletePessoaById(Long id) {
    Pessoa pessoa = pessoaFinder.findById(id);
    pessoaRepository.delete(pessoa);
  }
}
