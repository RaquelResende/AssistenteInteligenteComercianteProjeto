
package service;

import java.security.SecureRandom;
import java.util.HashMap;

import model.Admin;

public class AutenticacaoService {

    // Mantém a referência ao objeto administrador.
    private Admin admin;

    // HashMap externo:
    // ID do administrador -> HashMap interno.
    //
    // HashMap interno:
    // email -> email cadastrado
    // codigo -> código de verificação
    private HashMap<Integer, HashMap<String, String>> usuarios
            = new HashMap<>();

    // Gerador de números aleatórios.
    private SecureRandom random = new SecureRandom();

    // Controla se o administrador está autenticado.
    private boolean sessaoAtiva = false;

    // Guarda o ID que está aguardando a segunda verificação.
    private Integer idAguardandoCodigo = null;


    // CONSTRUTOR
    public AutenticacaoService(Admin admin) {

        this.admin = admin;

        // Cria o HashMap interno.
        HashMap<String, String> dadosAdmin = new HashMap<>();

        // Guarda o email do administrador.
        dadosAdmin.put("email", admin.getEmail());

        // Inicialmente, não existe código gerado.
        dadosAdmin.put("codigo", "");

        // Insere o HashMap interno no HashMap externo.
        // O ID será a chave de identificação.
        usuarios.put(admin.getId(), dadosAdmin);
    }


    // PRIMEIRA ETAPA: ID, EMAIL E SENHA
    public boolean login(int id, String email, String senha) {

        // Busca os dados do administrador pelo ID.
        HashMap<String, String> dados = usuarios.get(id);

        // Verifica se o ID existe.
        if (dados == null) {
            return false;
        }

        // Verifica se o email informado corresponde ao cadastrado.
        if (!dados.get("email").equals(email)) {
            return false;
        }

        // Utiliza o método autenticar() da classe Admin.
        // A senha não precisa sair da classe Admin.
        if (!admin.autenticar(email, senha)) {
            return false;
        }

        // Primeira etapa aprovada.
        // Ainda não libera o acesso administrativo.
        sessaoAtiva = false;

        // Gera um código numérico de seis dígitos.
        String codigo = String.format(
                "%06d",
                random.nextInt(1_000_000)
        );

        // Guarda o código no HashMap interno.
        dados.put("codigo", codigo);

        // Registra qual administrador está aguardando o código.
        idAguardandoCodigo = id;

        // Simula o envio do código.
        System.out.println(
                "Código de verificação: " + codigo
        );

        return true;
    }


    // SEGUNDA ETAPA: VALIDAR CÓDIGO
    public boolean validarCodigo(String codigoInformado) {

        // Verifica se existe um login aguardando validação.
        if (idAguardandoCodigo == null) {
            return false;
        }

        // Recupera os dados do administrador.
        HashMap<String, String> dados =
                usuarios.get(idAguardandoCodigo);

        // Compara o código informado com o código armazenado.
        if (dados != null
                && dados.get("codigo").equals(codigoInformado)) {

            // Segunda etapa aprovada.
            sessaoAtiva = true;

            // Apaga o código para evitar reutilização.
            dados.put("codigo", "");

            // Limpa a identificação da autenticação pendente.
            idAguardandoCodigo = null;

            return true;
        }

        return false;
    }


    // Verifica se existe uma sessão ativa.
    public boolean isAdminLogado() {

        return sessaoAtiva;
    }


    // Encerra a sessão administrativa.
    public void logout() {

        sessaoAtiva = false;
        idAguardandoCodigo = null;
    }
}
