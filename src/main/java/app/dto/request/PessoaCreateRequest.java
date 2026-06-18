package app.dto.request;

import app.model.Natureza;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PessoaCreateRequest(
		@NotBlank(message = "{pessoa.exception.nome}")
		String nome,
		@NotNull(message="{pessoa.exception.natureza}")
		Natureza natureza, 
		@NotBlank(message = "{pessoa.exception.documento}")
		String documento) {

}
 