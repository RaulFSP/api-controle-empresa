package app.mapper;

import app.dto.request.PessoaCreateRequest;
import app.dto.request.PessoaUpdateRequest;
import app.dto.response.PessoaResponse;
import app.dto.response.PessoaSummaryResponse;
import app.model.Pessoa;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface PessoaMapper {
  @Mapping(target = "id", ignore = true)
  @Mapping(target = "ativo", ignore = true)
  @Mapping(target = "efetivo", ignore = true)
  Pessoa toModel(PessoaCreateRequest request);

  PessoaSummaryResponse toSummaryResponse(Pessoa pessoa);
  PessoaResponse toPessoaResponse(Pessoa pessoa);

  @Mapping(target = "id", ignore = true)
  void update(PessoaUpdateRequest request, @MappingTarget Pessoa pessoa);
}
