package app.controller;

import app.dto.request.PessoaCreateRequest;
import app.dto.request.PessoaUpdateRequest;
import app.dto.response.PessoaResponse;
import app.dto.response.PessoaSummaryResponse;
import app.service.PessoaService;
import jakarta.validation.Valid;
import java.net.URI;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping(value = "/pessoas")
public class PessoaController {
  private final PessoaService pessoaService;

  public PessoaController(PessoaService pessoaService) {
    this.pessoaService = pessoaService;
  }

  @GetMapping(value = "/{id}")
  public ResponseEntity<PessoaResponse> findById(@PathVariable("id") Long id) {
    PessoaResponse resp = pessoaService.findPessoaResponseById(id);
    return ResponseEntity.ok(resp);
  }

  @PostMapping
  public ResponseEntity<PessoaSummaryResponse> createPessoa(
    @Valid @RequestBody PessoaCreateRequest request
  ) {
    PessoaSummaryResponse resp = pessoaService.createPessoa(request);
    URI location = ServletUriComponentsBuilder
      .fromCurrentRequest()
      .path("/{id}")
      .buildAndExpand(resp.id())
      .toUri();
    return ResponseEntity.created(location).body(resp);
  }

  @PutMapping(value = "/{id}")
  public ResponseEntity<Void> updatePessoa(
    @PathVariable("id") Long id,
    @Valid @RequestBody PessoaUpdateRequest request
  ) {
    pessoaService.updatePessoaById(id, request);
    return ResponseEntity.noContent().build();
  }

  @DeleteMapping(value = "/{id}")
  public ResponseEntity<Void> deletePessoa(@PathVariable("id") Long id) {
    pessoaService.deletePessoaById(id);
    return ResponseEntity.noContent().build();
  }
}
