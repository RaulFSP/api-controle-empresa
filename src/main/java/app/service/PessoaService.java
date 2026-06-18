package app.service;

import app.dto.request.PessoaCreateRequest;
import app.dto.request.PessoaUpdateRequest;
import app.dto.response.PessoaResponse;
import app.dto.response.PessoaSummaryResponse;

public interface PessoaService {
  PessoaSummaryResponse createPessoa(PessoaCreateRequest request);
  PessoaResponse findPessoaResponseById(Long id);
  void updatePessoaById(Long id, PessoaUpdateRequest request);
  void deletePessoaById(Long id);
}
