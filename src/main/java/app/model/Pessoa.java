package app.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "pessoas")
public class Pessoa {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String nome;

  @Column(nullable = false)
  private Natureza natureza;

  @Column(unique = true)
  private String documento;

  @Column(nullable = false)
  private boolean ativo = true;

  @Column(nullable = false)
  private boolean efetivo = false;

  public Pessoa() {}

  public Pessoa(String nome, Natureza natureza, String documento) {
    this.nome = nome;
    this.natureza = natureza;
    this.documento = documento;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public Natureza getNatureza() {
    return natureza;
  }

  public void setNatureza(Natureza natureza) {
    this.natureza = natureza;
  }

  public String getDocumento() {
    return documento;
  }

  public void setDocumento(String documento) {
    this.documento = documento;
  }

  public boolean isAtivo() {
    return ativo;
  }

  public void setAtivo(boolean ativo) {
    this.ativo = ativo;
  }

  public boolean isEfetivo() {
    return efetivo;
  }

  public void setEfetivo(boolean efetivo) {
    this.efetivo = efetivo;
  }
}
