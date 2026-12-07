package service;

import model.Orientacao;
import model.TipoDeProblemas;
import model.Estabelecimento;

import java.util.ArrayList;

public class OrientacaoService {

  public ArrayList<Orientacao> buscarOrientacoes(
    TipoDeProblemas tipoDeProblemas,
    Estabelecimento estabelecimento
  ){
ArrayList<Orientacao> orientacoes = new ArrayList<>();

switch(tipoDeProblemas){
  case BAIXO_FATURAMENTO:   
  if(estabelecimento.getSegmento().equalsIgnoreCase("Varejo")){
    orientacoes.add(new Orientacao("Aumentar a presença online", "Invista em marketing digital e redes sociais para alcançar mais clientes."));
    orientacoes.add(new Orientacao("Oferecer promoções e descontos", "Crie promoções especiais para atrair novos clientes e fidelizar os existentes."));
  } else if(estabelecimento.getSegmento().equalsIgnoreCase("Servicos")){
    orientacoes.add(new Orientacao("Diversificar os serviços oferecidos", "Considere expandir sua gama de serviços para atender a diferentes necessidades dos clientes."));
    orientacoes.add(new Orientacao("Melhorar a experiência do cliente", "Invista em treinamento de equipe e atendimento ao cliente para aumentar a satisfação e fidelização."));
  }
   break;

  case CUSTOS_ELEVADOS:
  if(estabelecimento.getSegmento().equalsIgnoreCase("Varejo")){
    orientacoes.add(new Orientacao("Negociar com fornecedores", "Busque melhores condições de compra e descontos com seus fornecedores."));
    orientacoes.add(new Orientacao("Reduzir desperdícios", "Implemente práticas de gestão de estoque para minimizar perdas e desperdícios."));
  } else if(estabelecimento.getSegmento().equalsIgnoreCase("Servicos")){
    orientacoes.add(new Orientacao("Revisar contratos e despesas", "Analise seus contratos e despesas para identificar oportunidades de redução de custos."));
    orientacoes.add(new Orientacao("Automatizar processos", "Considere a implementação de ferramentas e softwares que possam automatizar tarefas e reduzir custos operacionais."));
  }
  break;
  case POUCOS_CLIENTES:
  if(estabelecimento.getSegmento().equalsIgnoreCase("Varejo")){
    orientacoes.add(new Orientacao("Investir em marketing local", "Utilize estratégias de marketing local para atrair clientes da região."));
    orientacoes.add(new Orientacao("Melhorar a experiência de compra", "Ofereça um atendimento personalizado e um ambiente agradável para fidelizar clientes."));
  } else if(estabelecimento.getSegmento().equalsIgnoreCase("Servicos")){
    orientacoes.add(new Orientacao("Parcerias estratégicas", "Estabeleça parcerias com outras empresas para ampliar sua base de clientes."));
    orientacoes.add(new Orientacao("Oferecer pacotes promocionais", "Crie pacotes de serviços atrativos para incentivar novos clientes a experimentar seus serviços."));
  }
  break;
  case CONTROLE_ESTOQUE:
  if(estabelecimento.getSegmento().equalsIgnoreCase("Varejo")){ 
    orientacoes.add(new Orientacao("Implementar um sistema de gestão de estoque", "Utilize softwares de gestão para monitorar e controlar o estoque de forma eficiente."));
    orientacoes.add(new Orientacao("Realizar inventários periódicos", "Faça contagens regulares do estoque para evitar perdas e identificar produtos com baixa rotatividade."));
  } else if(estabelecimento.getSegmento().equalsIgnoreCase("Servicos")){
    orientacoes.add(new Orientacao("Organizar materiais e suprimentos", "Mantenha um controle rigoroso dos materiais e suprimentos utilizados nos serviços."));
    orientacoes.add(new Orientacao("Estabelecer processos de reposição", "Crie processos claros para a reposição de materiais, evitando falta ou excesso de estoque."));
  }
  break;
  case ORGANIZACAO_FINANCEIRA:
  if(estabelecimento.getSegmento().equalsIgnoreCase("Varejo")){
    orientacoes.add(new Orientacao("Separar finanças pessoais e empresariais", "Mantenha contas bancárias separadas e registre todas as transações financeiras do negócio."));
    orientacoes.add(new Orientacao("Elaborar um orçamento mensal", "Planeje suas despesas e receitas para ter um melhor controle financeiro."));
  } else if(estabelecimento.getSegmento().equalsIgnoreCase("Servicos")){
    orientacoes.add(new Orientacao("Controlar fluxo de caixa", "Monitore entradas e saídas de dinheiro para evitar problemas financeiros."));
    orientacoes.add(new Orientacao("Buscar orientação contábil", "Considere contratar um contador ou consultor financeiro para auxiliar na gestão financeira do negócio."));
  
}
 break;
  default:
    System.out.println("Tipo de problema não reconhecido.");
    break;


  }
  return orientacoes;
}
}