package repository;
import java.util.ArrayList;
import model.Comerciante;

public class ComercianteRepository {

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

  return comerciantes;  

}

}
