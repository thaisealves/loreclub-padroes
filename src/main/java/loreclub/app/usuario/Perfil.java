package loreclub.app.usuario;

import loreclub.app.BD;
import loreclub.app.clube.Clube;

import java.util.Arrays;
import java.util.List;

// Objeto real: carrega tudo do banco e não filtra nada
public class Perfil implements IPerfil {
    private Integer id;
    private Usuario usuario;
    private String bio;

    public Perfil(int id) {
        this.id = id;
        Perfil objeto = BD.getPerfil(id);
        if (objeto == null) {
            throw new IllegalArgumentException("Perfil não encontrado");
        }
        this.usuario = objeto.usuario;
        this.bio = objeto.bio;
    }

    public Perfil(Integer id, Usuario usuario, String bio) {
        this.id = id;
        this.usuario = usuario;
        this.bio = bio;
    }

    public Integer getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    @Override
    public List<String> obterPerfilPublico() {
        return Arrays.asList(this.usuario.getNome(), this.bio);
    }

    @Override
    public List<Clube> obterClubes(Usuario visitante) {
        return this.usuario.getClubes();
    }
}
