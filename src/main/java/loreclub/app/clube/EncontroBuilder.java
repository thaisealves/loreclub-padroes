package loreclub.app.clube;

import loreclub.app.obra.Edicao;

import java.time.LocalDate;

// Builder: monta o encontro passo a passo e só entrega se estiver consistente
public class EncontroBuilder {
    private Encontro encontro;

    public EncontroBuilder() {
        encontro = new Encontro();
    }

    public Encontro build() {
        if (encontro.getClube() == null) {
            throw new IllegalArgumentException("Clube inválido");
        }
        if (encontro.getData() == null) {
            throw new IllegalArgumentException("Data inválida");
        }
        Edicao edicao = encontro.getClube().getEdicaoAtual();
        if (edicao == null || encontro.getCapituloMeta() < 1
                || encontro.getCapituloMeta() > edicao.getTotalCapitulos()) {
            throw new IllegalArgumentException("Capítulo-meta inválido");
        }
        if (encontro.getLocal() == null && encontro.getLinkReuniao() == null) {
            throw new IllegalArgumentException("Informe o local ou o link da reunião");
        }
        return encontro;
    }

    public EncontroBuilder setClube(Clube clube) {
        encontro.setClube(clube);
        return this;
    }

    public EncontroBuilder setData(LocalDate data) {
        encontro.setData(data);
        return this;
    }

    public EncontroBuilder setHorario(String horario) {
        encontro.setHorario(horario);
        return this;
    }

    public EncontroBuilder setLocal(String local) {
        encontro.setLocal(local);
        return this;
    }

    public EncontroBuilder setLinkReuniao(String linkReuniao) {
        encontro.setLinkReuniao(linkReuniao);
        return this;
    }

    public EncontroBuilder setCapituloMeta(int capituloMeta) {
        encontro.setCapituloMeta(capituloMeta);
        return this;
    }

    public EncontroBuilder setPerguntasDiscussao(String perguntasDiscussao) {
        encontro.setPerguntasDiscussao(perguntasDiscussao);
        return this;
    }
}
