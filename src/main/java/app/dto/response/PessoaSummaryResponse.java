package app.dto.response;

import app.model.Natureza;

public record PessoaSummaryResponse (Long id, String nome, Natureza natureza, String documento, boolean ativo, boolean efetivo){}

