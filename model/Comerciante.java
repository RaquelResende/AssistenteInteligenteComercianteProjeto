package model;

public class Comerciante extends Pessoa{

 private int id;
 private Estabelecimento estabelecimento;

 public Comerciante(int id, String nome, String email, Estabelecimento estabelecimento){
  
  super(nome,email);
  this.id = id;
  this.estabelecimento = estabelecimento;
 }

 public int getId(){
  return id;
 }
 public Estabelecimento getEstabelecimento(){
  return estabelecimento;
 }

 public void exibirCadastro(){
  System.out.println("\nDADOS DO COMERCIANTE");
  System.out.print("ID: "+id);

 exibirDados();
 System.out.println("\n ===DADOS DO NEGÓCIO===");
estabelecimento.exibirInformacoes();

 }

 @Override
 public String toString(){
  return "ID: %d | Nome: %s | Email: %s | Estabelecimento: %s" .formatted(id,getNome(),getEmail(),estabelecimento.getNome());
 }
}
