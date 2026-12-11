package repository;
import java.util.ArrayList;
import model.Comerciante;

public class ComercianteRepository {

// criando uma lista para armazenar os comerciantes cadastrados(ela começa vazia)
  private ArrayList<Comerciante> comerciantes;
  public ComercianteRepository(){
   comerciantes = new ArrayList<>();
}
//adiciona um comerciante na lista
public void adicionar(Comerciante comerciante){
  comerciantes.add(comerciante);
  System.out.println("\nCadastro realizado com sucesso!"); 
}
// procuara um comerciante pelo identificador
public Comerciante buscarPorId(int id){
  for(Comerciante comerciante : comerciantes){
    if(comerciante.getId() == id){
      return comerciante;
    }
  }
  return null;
}
//retorna os comerciantes cadastrados
public ArrayList<Comerciante> listarTodos(){

 new ArrayList<>(comerciantes); // dessa forma, evitamos que a lista original seja modificada fora do repositório
  return comerciantes;

}

}
