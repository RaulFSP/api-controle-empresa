package app.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import app.Dados;
import app.dto.request.PessoaCreateRequest;
import app.dto.request.PessoaUpdateRequest;
import app.model.Natureza;
import com.jayway.jsonpath.DocumentContext;
import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.annotation.DirtiesContext.ClassMode;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@DirtiesContext(classMode = ClassMode.AFTER_EACH_TEST_METHOD)
class PessoaControllerTest {
  @Autowired
  TestRestTemplate restTemplate;

  @Test
  void deveCriarUmaPessoa() {
    PessoaCreateRequest request = Dados.createPessoaFisicaRequest();
    ResponseEntity<String> response = restTemplate.postForEntity(
      "/pessoas",
      request,
      String.class
    );
    assertEquals(HttpStatus.CREATED, response.getStatusCode());
    DocumentContext doc = JsonPath.parse(response.getBody());
    assertNotNull(doc.read("$.id"));
    assertEquals(request.nome(), doc.read("$.nome"));
    assertEquals(request.natureza().name(), doc.read("$.natureza"));
    assertEquals(request.documento(), doc.read("$.documento"));
  }

  @Test
  void deveRetornarPessoa() {
    PessoaCreateRequest request = Dados.createPessoaFisicaRequest();
    ResponseEntity<String> response = restTemplate.postForEntity(
      "/pessoas",
      request,
      String.class
    );
    assertEquals(HttpStatus.CREATED, response.getStatusCode());

    ResponseEntity<String> getResponse = restTemplate.getForEntity(
      response.getHeaders().getLocation(),
      String.class
    );
    assertEquals(HttpStatus.OK, getResponse.getStatusCode());
  }

  @Test
  void deveLancarExcecaoFindById() {
    ResponseEntity<String> response = restTemplate.getForEntity(
      "/pessoas/99999",
      String.class
    );
    assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
  }

  @Test
  void deveUpdatePessoa() {
    PessoaCreateRequest request = Dados.createPessoaFisicaRequest();
    ResponseEntity<String> response = restTemplate.postForEntity(
      "/pessoas",
      request,
      String.class
    );
    assertEquals(HttpStatus.CREATED, response.getStatusCode());

    PessoaUpdateRequest pessoaUpdate = new PessoaUpdateRequest(
      "Novo nome",
      Natureza.JURIDICA,
      "987643",
      true,
      true
    );
    HttpEntity<PessoaUpdateRequest> updateRequest = new HttpEntity<PessoaUpdateRequest>(
      pessoaUpdate
    );
    ResponseEntity<Void> putResponse = restTemplate.exchange(
      response.getHeaders().getLocation(),
      HttpMethod.PUT,
      updateRequest,
      Void.class
    );
    assertEquals(HttpStatus.NO_CONTENT, putResponse.getStatusCode());
  }

  @Test
  void deveDeletePessoa() {
    PessoaCreateRequest request = Dados.createPessoaFisicaRequest();
    ResponseEntity<String> response = restTemplate.postForEntity(
      "/pessoas",
      request,
      String.class
    );
    assertEquals(HttpStatus.CREATED, response.getStatusCode());
    ResponseEntity<Void> deleteResponse = restTemplate.exchange(
      response.getHeaders().getLocation(),
      HttpMethod.DELETE,
      null,
      Void.class
    );
    assertEquals(HttpStatus.NO_CONTENT, deleteResponse.getStatusCode());
  }
}
