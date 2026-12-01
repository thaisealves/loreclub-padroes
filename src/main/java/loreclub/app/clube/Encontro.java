package loreclub.app.clube;

import java.time.LocalDate;

// Encontro do clube (presencial ou online) até um capítulo-meta
public class Encontro {
    private Clube clube;
    private LocalDate data;
    private String horario;
    private String local;
    private String linkReuniao;
    private int capituloMeta;
    private String perguntasDiscussao;

    public Clube getClube() {
        return clube;
    }

    public void setClube(Clube clube) {
        this.clube = clube;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public String getLinkReuniao() {
        return linkReuniao;
    }

    public void setLinkReuniao(String linkReuniao) {
        this.linkReuniao = linkReuniao;
    }

    public int getCapituloMeta() {
        return capituloMeta;
    }

    public void setCapituloMeta(int capituloMeta) {
        this.capituloMeta = capituloMeta;
    }

    public String getPerguntasDiscussao() {
        return perguntasDiscussao;
    }

    public void setPerguntasDiscussao(String perguntasDiscussao) {
        this.perguntasDiscussao = perguntasDiscussao;
    }
}
