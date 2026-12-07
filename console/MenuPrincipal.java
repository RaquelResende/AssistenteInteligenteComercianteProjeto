
package console;

import java.util.ArrayList;
import model.Comerciante;
import model.Estabelecimento;
import model.Orientacao;
import model.TipoDeProblemas;
import repository.ComercianteRepository;
import service.OrientacaoService;
import util.EntradaDados;

public class MenuPrincipal {

    private ComercianteRepository repository;
    private OrientacaoService orientacaoService;

    private Comerciante comercianteAtual;

    public MenuPrincipal() {

        repository = new ComercianteRepository();

        orientacaoService = new OrientacaoService();
    }

    // MENU PRINCIPAL

    /**
     * 
     */
    public void executar() {

        int opcao;

        do {

            System.out.println("\n================================");
            System.out.println("   ASSISTENTE DO COMERCIANTE");
            System.out.println("================================");

            System.out.println("1 - Cadastrar comerciante");
            System.out.println("2 - Consultar cadastro");
            System.out.println("3 - Selecionar comerciante");
            System.out.println("4 - Buscar ajuda para meu negócio");
            System.out.println("0 - Sair");

            opcao = EntradaDados.lerInteiro("Escolha uma opção:");

            switch (opcao) {

                case 1:
                    cadastrarComerciante();
                    break;

                case 2:
                    consultarCadastro();
                   
                    break;
                case 3:
                    selecionarComerciante();
                    break;

                case 4:
                    buscarAjuda();
                    break;
                

                case 0:
                    System.out.println("Sistema encerrado!");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    // CADASTRO DO COMERCIANTE

    private void cadastrarComerciante() {

        System.out.println("\n===== CADASTRO =====");

   
        int id = repository.listarTodos().size() + 1;

        String nome = EntradaDados.lerTexto(
            "Nome do comerciante:"
        );

        String email = EntradaDados.lerTexto(
            "E-mail:"
        );

        String nomeEstabelecimento = EntradaDados.lerTexto(
            "Nome do estabelecimento:"
        );
        String segmento = EntradaDados.lerTexto(
            "Segmento do negócio (varejo ou servicos):"
            
        );

        int tempo = EntradaDados.lerInteiro(
            "Tempo de funcionamento em anos:"
        );

        Estabelecimento estabelecimento =
            new Estabelecimento(
                nomeEstabelecimento,
                segmento,
                tempo
            );

        Comerciante novoComerciante = new Comerciante(
            id,
            nome,
            email,
            estabelecimento
        );

        repository.adicionar(novoComerciante);
        comercianteAtual = novoComerciante;
    }

    // CONSULTAR CADASTRO

    private void consultarCadastro() {
         ArrayList<Comerciante> comerciantes =
        repository.listarTodos();

     if (comerciantes.isEmpty()) {

        System.out.println("Nenhum comerciante cadastrado!");

        return;
    }

    System.out.println("\n===== COMERCIANTES CADASTRADOS =====");

    for (Comerciante comerciante : comerciantes) {

        comerciante.exibirCadastro();

        System.out.println("-----------------------------");
    }
}
private Comerciante selecionarComerciante() {

    ArrayList<Comerciante> comerciantes =
        repository.listarTodos();

    if (comerciantes.isEmpty()) {
        System.out.println("Nenhum comerciante cadastrado!");
        return null;
    }

    System.out.println("\n===== SELECIONE O COMERCIANTE =====");

    for (Comerciante comerciante : comerciantes) {

        System.out.println(
            comerciante.getId() + " - " +
            comerciante.getNome()
        );
    }

    int id = EntradaDados.lerInteiro(
        "Digite o ID do comerciante:"
    );

    Comerciante selecionado = repository.buscarPorId(id);

    if (selecionado == null) {
        System.out.println("Comerciante não encontrado!");
        return null;
    }

    System.out.println("Comerciante selecionado: " + selecionado.getNome());
    selecionado.exibirCadastro();

    return selecionado;
}




    // BUSCAR ORIENTAÇÕES

    private void buscarAjuda() {

            comercianteAtual = selecionarComerciante();
        if (comercianteAtual == null) {

            return;
        }

        System.out.println("\n===== COMO PODEMOS AJUDAR? =====");

        System.out.println("1 - Baixo faturamento");
        System.out.println("2 - Custos elevados");
        System.out.println("3 - Poucos clientes");
        System.out.println("4 - Controle de estoque");
        System.out.println("5 - Organização financeira");

        int opcao = EntradaDados.lerInteiro(
            "Escolha seu problema:"
        );

        TipoDeProblemas problema;

        switch (opcao) {

            case 1:
                problema = TipoDeProblemas.BAIXO_FATURAMENTO;
                break;

            case 2:
                problema = TipoDeProblemas.CUSTOS_ELEVADOS;
                break;

            case 3:
                problema = TipoDeProblemas.POUCOS_CLIENTES;
                break;

            case 4:
                problema = TipoDeProblemas.CONTROLE_ESTOQUE;
                break;

            case 5:
                problema = TipoDeProblemas.ORGANIZACAO_FINANCEIRA;
                break;

            default:

                System.out.println("Opção inválida!");

                return;
        }

        // // Recupera o estabelecimento do comerciante

        // Estabelecimento estabelecimento =
        //     comercianteAtual.getEstabelecimento();

        // // Solicita as orientações ao serviço

        // ArrayList<Orientacao> orientacoes =
        //     orientacaoService.buscarOrientacoes(
        //         problema,
        //         estabelecimento
        //     );

        // // Exibe as orientações

// Recupera o estabelecimento do comerciante

Estabelecimento estabelecimento =
    comercianteAtual.getEstabelecimento();

// TESTE PARA IDENTIFICAR O PROBLEMA

System.out.println("Problema selecionado: " + problema);

System.out.println("Segmento selecionado: " +
    estabelecimento.getSegmento());

// Solicita as orientações ao serviço

ArrayList<Orientacao> orientacoes =
    orientacaoService.buscarOrientacoes(
        problema,
        estabelecimento
    );

// Verifica quantas orientações foram encontradas

System.out.println(
    "Total de orientações: " + orientacoes.size()
);

// Exibe as orientações

System.out.println("\n===== ORIENTAÇÕES PARA SEU NEGÓCIO =====");

for (Orientacao orientacao : orientacoes) {

    orientacao.exibirOrientacao();

    System.out.println("--------------------------------");
}


        System.out.println("\n===== ORIENTAÇÕES PARA SEU NEGÓCIO =====");

        for (Orientacao orientacao : orientacoes) {

            orientacao.exibirOrientacao();

            System.out.println("--------------------------------");
        }
    }
}
