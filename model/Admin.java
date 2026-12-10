package model;

public class Admin extends Pessoa implements Autenticavel {

    private int id;
    private String senha;

    public Admin(int id, String nome, String email, String senha) {

        super(nome, email);

        this.id = id;
        this.senha = senha;
    }

    public int getId() {
        return id;
    }

    @Override
    public boolean autenticar(String email, String senha) {

        return getEmail().equals(email)
                && this.senha.equals(senha);
    }

    @Override
    public String toString() {

        return "ID: " + id
                + " | Nome: " + getNome()
                + " | Email: " + getEmail();
    }
}