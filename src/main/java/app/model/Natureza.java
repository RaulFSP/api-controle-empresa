package app.model;

public enum Natureza {
  JURIDICA("jurídica"),
  FISICA("física");

  private String natureza;

  private Natureza(String natureza) {
    this.natureza = natureza;
  }
}
