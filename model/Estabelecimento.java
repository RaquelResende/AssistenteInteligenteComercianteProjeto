package model;

public class Estabelecimento {
  private String nome;
  private String segmento;
  private int tempoFuncionamento;

  public Estabelecimento(String nome, String segmento, int tempoFuncionamento) {
    this.nome = nome;
    this.segmento = segmento;
    this.tempoFuncionamento = tempoFuncionamento;

  }

  public void setSegmento(String segmento) {

    if (segmento == null || segmento.isBlank()) {

      throw new IllegalArgumentException("O segmento não pode ficar vazio.");
    }

    this.segmento = segmento;
  }

  public String getNome() {
    return nome;
  }

  public String getSegmento() {
    return segmento;
  }

  public int getTempoFuncionamento() {
    return tempoFuncionamento;
  }

  public void exibirInformacoes() {
    System.out.println("Estabelecimento: " + nome);
    System.out.println("Segmento: " + segmento);
    System.out.println("Tempo de funcionamento: " + tempoFuncionamento + "anos");
  }

}
