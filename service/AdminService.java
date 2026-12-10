package service;

import model.Comerciante;
import repository.ComercianteRepository;

public class AdminService {

    private AutenticacaoService autenticacao;
    private ComercianteRepository repository;

    public AdminService(
            AutenticacaoService autenticacao,
            ComercianteRepository repository) {

        this.autenticacao = autenticacao;
        this.repository = repository;
    }

    public void alterarSegmento(int id, String novoSegmento) {

        if (!autenticacao.isAdminLogado()) {

            throw new SecurityException(
                "Acesso negado! Somente o administrador pode alterar."
            );
        }

        // Busca o comerciante pelo ID
        Comerciante comerciante = repository.buscarPorId(id);

        if (comerciante == null) {

            System.out.println("Comerciante não encontrado!");
            return;
        }

        comerciante.getEstabelecimento().setSegmento(novoSegmento);

        System.out.println("Segmento atualizado com sucesso!");
    }
}