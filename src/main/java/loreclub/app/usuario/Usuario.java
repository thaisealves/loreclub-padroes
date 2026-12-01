package loreclub.app.usuario;

import loreclub.app.LoreClubFacade;
import loreclub.app.clube.Clube;
import loreclub.app.clube.PedidoEntrada;
import loreclub.app.comentario.Comentario;
import loreclub.app.moderacao.TipoDenuncia;

import java.util.ArrayList;
import java.util.List;
import java.util.Observable;
import java.util.Observer;

public class Usuario implements Observer {
    private String nome;
    private boolean banido;
    private List<Clube> clubes = new ArrayList<>();
    private List<String> notificacoes = new ArrayList<>();

    public Usuario(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public boolean isBanido() {
        return banido;
    }

    public void setBanido(boolean banido) {
        this.banido = banido;
    }

    public List<Clube> getClubes() {
        return clubes;
    }

    public void adicionarClube(Clube clube) {
        this.clubes.add(clube);
    }

    public List<String> getNotificacoes() {
        return notificacoes;
    }

    public String getUltimaNotificacao() {
        if (notificacoes.isEmpty()) {
            return null;
        }
        return notificacoes.get(notificacoes.size() - 1);
    }

    public void receberNotificacao(String notificacao) {
        this.notificacoes.add(notificacao);
    }

    // Observer: avisado quando o pedido de entrada muda de estado
    @Override
    public void update(Observable o, Object arg) {
        PedidoEntrada pedido = (PedidoEntrada) o;
        receberNotificacao("Seu pedido no clube " + pedido.getClube().getNome()
                + " está " + pedido.getEstado().getEstado() + ".");
    }

    // Ações do dia a dia passam pela fachada
    public Clube criarClube(String nome, String tipo, boolean publico) {
        return LoreClubFacade.criarClube(this, nome, tipo, publico);
    }

    public String entrar(Clube clube) {
        return LoreClubFacade.entrar(this, clube);
    }

    public void concluirCapitulo(Clube clube, int capitulo) {
        LoreClubFacade.concluirCapitulo(this, clube, capitulo);
    }

    public String comentar(Clube clube, int capitulo, String texto, boolean compartilharNoMundoAberto) {
        return LoreClubFacade.comentar(this, clube, capitulo, texto, compartilharNoMundoAberto);
    }

    public String comentarAudio(Clube clube, int capitulo, int duracaoSegundos) {
        return LoreClubFacade.comentarAudio(this, clube, capitulo, duracaoSegundos);
    }

    public String denunciar(Comentario comentario, TipoDenuncia tipo) {
        return LoreClubFacade.denunciar(this, comentario, tipo);
    }
}
