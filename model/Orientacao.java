package model;

public class Orientacao {
  private String titulo;
  private String descricao;

  public Orientacao(String titulo, String descricao){
    this.titulo = titulo;
    this.descricao = descricao;
  }

  public String getTitulo(){
    return titulo;
  }
  public String getDescricao(){
    return descricao;
  }

  public void exibirOrientacao(){
    System.out.println("\nSugestão: " + titulo);
    System.out.println(descricao);
  }
  
}
