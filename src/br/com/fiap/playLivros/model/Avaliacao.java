package br.com.fiap.playLivros.model;

import java.time.LocalDateTime;

public class Avaliacao {
    public String comentario;
    public String titulo;
    public int estrelas;
    public Usuario usuario;
    public LocalDateTime dataComentario;
    public boolean aprovado;

}
