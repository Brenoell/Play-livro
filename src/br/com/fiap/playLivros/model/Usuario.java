package br.com.fiap.playLivros.model;

public class Usuario {
    //- private => menor nível de acesso
    private String nome;
    private String foto;

    public String exibirDadosUsuario(){
        return foto + "Usuário: " + nome;
    }
    //metodo getter => devolve o cnteudo do atributo
    public String getNome(){
        return nome;
    }
    //Método Setter => Recebe um valor e guarda no atributo.
    public void setNome(String nome){
        this.nome = nome;
    }

}
