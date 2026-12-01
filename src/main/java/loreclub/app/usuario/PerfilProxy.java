package loreclub.app.usuario;

import loreclub.app.clube.Clube;

import java.util.ArrayList;
import java.util.List;

// Proxy: carrega o perfil só quando alguém abre (virtual)
// e esconde clubes privados de quem não é o dono do perfil (proteção)
public class PerfilProxy implements IPerfil {
    private Perfil perfil;
    private Integer id;

    public PerfilProxy(Integer id) {
        this.id = id;
    }

    public boolean isCarregado() {
        return this.perfil != null;
    }

    private void carregar() {
        if (this.perfil == null) {
            this.perfil = new Perfil(this.id);
        }
    }

    @Override
    public List<String> obterPerfilPublico() {
        carregar();
        return this.perfil.obterPerfilPublico();
    }

    @Override
    public List<Clube> obterClubes(Usuario visitante) {
        carregar();
        List<Clube> clubes = this.perfil.obterClubes(visitante);
        if (visitante == this.perfil.getUsuario()) {
            return clubes;
        }
        List<Clube> publicos = new ArrayList<>();
        for (Clube clube : clubes) {
            if (clube.isPublico()) {
                publicos.add(clube);
            }
        }
        return publicos;
    }
}
