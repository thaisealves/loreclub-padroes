package loreclub.app.usuario;

import loreclub.app.clube.Clube;

import java.util.List;

public interface IPerfil {
    List<String> obterPerfilPublico();
    List<Clube> obterClubes(Usuario visitante);
}
