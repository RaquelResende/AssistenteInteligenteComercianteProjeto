package service;

import model.Admin;

public class AutenticacaoService{

    private Admin admin;
    private boolean sessaoAtiva = false;

    public AutenticacaoService(Admin admin) {

        this.admin = admin;
    }

    public boolean login(String email, String senha) {

        if (admin.autenticar(email, senha)) {

            sessaoAtiva = true;

            return true;
        }

        return false;
    }

    public boolean isAdminLogado() {

        return sessaoAtiva;
    }

    public void logout() {

        sessaoAtiva = false;
    }
}