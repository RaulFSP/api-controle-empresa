package app.config;

import app.mapper.PessoaMapper;
import app.repository.PessoaRepository;
import app.service.PessoaFinder;
import app.service.PessoaService;
import app.service.PessoaServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ServiceConfig {

  @Bean
  PessoaService pessoaService(
    PessoaRepository pessoaRepository,
    PessoaFinder pessoaFinder,
    PessoaMapper pessoaMapper
  ) {
    return new PessoaServiceImpl(pessoaRepository, pessoaFinder, pessoaMapper);
  }

  @Bean
  PessoaFinder pessoaFinder(PessoaRepository pessoaRepository) {
    return new PessoaFinder(pessoaRepository);
  }
}
