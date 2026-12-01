package loreclub.app.clube;

import loreclub.app.comentario.Comentario;
import loreclub.app.comentario.ExibicaoVisitor;
import loreclub.app.leitura.Contexto;
import loreclub.app.leitura.InterpretadorExpressao;
import loreclub.app.leitura.InterpretadorExpressoesAritmeticas;
import loreclub.app.leitura.ProgressoLeitura;
import loreclub.app.moderacao.Denuncia;
import loreclub.app.moderacao.PainelAdmin;
import loreclub.app.moderacao.Responsavel;
import loreclub.app.moderacao.ResponsavelAdminClube;
import loreclub.app.moderacao.ResponsavelDonoClube;
import loreclub.app.moderacao.ResponsavelModeracao;
import loreclub.app.moderacao.Tarefa;
import loreclub.app.obra.BuscaObra;
import loreclub.app.obra.Buscador;
import loreclub.app.obra.Edicao;
import loreclub.app.obra.IFabricaAbstrata;
import loreclub.app.obra.ITipoObra;
import loreclub.app.usuario.Usuario;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

// Bridge (abstração): público/privado de um lado, livro/série/filme do outro
public abstract class Clube {
    protected String nome;
    protected ITipoObra tipoObra;
    protected BuscaObra busca;
    protected Usuario dono;
    protected List<Usuario> membros = new ArrayList<>();
    protected List<Usuario> admins = new ArrayList<>();

    private Edicao edicaoAtual;
    private Map<Integer, Discussao> discussoes = new HashMap<>();
    private Map<Usuario, ProgressoLeitura> progressos = new HashMap<>();
    private String formulaRanking = "capitulosLidos * 2 + comentarios";
    // árvore da fórmula, montada uma vez e reavaliada para cada membro
    private InterpretadorExpressao arvoreRanking = new InterpretadorExpressoesAritmeticas(formulaRanking);
    private List<Encontro> encontros = new ArrayList<>();
    private PainelAdmin painelAdmin = new PainelAdmin();
    private Responsavel cadeiaDenuncia;

    public Clube(String nome, IFabricaAbstrata fabrica, Usuario dono) {
        Objects.requireNonNull(fabrica, "O clube precisa de uma fábrica.");
        this.nome = nome;
        this.tipoObra = fabrica.criarTipoObra();
        this.busca = fabrica.criarBusca();
        this.dono = dono;
        this.adicionarMembro(dono);
        this.admins.add(dono);
        this.cadeiaDenuncia = new ResponsavelAdminClube(
                new ResponsavelDonoClube(
                        new ResponsavelModeracao(null)));
    }

    public abstract String entrar(Usuario usuario);

    public abstract boolean isPublico();

    public String getNome() {
        return nome;
    }

    public ITipoObra getTipoObra() {
        return tipoObra;
    }

    public Usuario getDono() {
        return dono;
    }

    public List<Usuario> getMembros() {
        return membros;
    }

    public boolean isMembro(Usuario usuario) {
        return membros.contains(usuario);
    }

    public boolean isAdmin(Usuario usuario) {
        return admins.contains(usuario);
    }

    public void promoverAdmin(Usuario quemPromove, Usuario membro) {
        if (quemPromove != dono) {
            throw new IllegalStateException("Só o dono do clube pode promover admins");
        }
        verificarMembro(membro);
        if (!admins.contains(membro)) {
            admins.add(membro);
        }
    }

    protected void adicionarMembro(Usuario usuario) {
        membros.add(usuario);
        usuario.adicionarClube(this);
    }

    protected void verificarSeNaoEMembro(Usuario usuario) {
        if (isMembro(usuario)) {
            throw new IllegalArgumentException("Usuário " + usuario.getNome() + " já é membro do clube.");
        }
    }

    protected void verificarMembro(Usuario usuario) {
        if (!isMembro(usuario)) {
            throw new IllegalStateException("Usuário " + usuario.getNome() + " não é membro do clube.");
        }
    }

    protected void verificarAdmin(Usuario usuario) {
        if (!isAdmin(usuario)) {
            throw new IllegalStateException("Só admins do clube podem fazer isso");
        }
    }

    // ---------- obra atual (Strategy + Abstract Factory) ----------

    public Edicao escolherObra(Usuario admin, String termo) {
        verificarAdmin(admin);
        Edicao edicao = new Buscador(termo).buscar(this.busca);
        definirEdicao(edicao);
        return edicao;
    }

    public void trocarEdicao(Usuario admin, Edicao edicao) {
        verificarAdmin(admin);
        definirEdicao(edicao);
    }

    private void definirEdicao(Edicao edicao) {
        this.edicaoAtual = edicao;
        this.discussoes.clear();
        this.progressos.clear();
        for (int i = 1; i <= edicao.getTotalCapitulos(); i++) {
            this.discussoes.put(i, new Discussao(i));
        }
    }

    public Edicao getEdicaoAtual() {
        return edicaoAtual;
    }

    private void verificarEdicao() {
        if (edicaoAtual == null) {
            throw new IllegalStateException("O clube ainda não escolheu uma obra");
        }
    }

    public Discussao getDiscussao(int capitulo) {
        verificarEdicao();
        Discussao discussao = discussoes.get(capitulo);
        if (discussao == null) {
            throw new IllegalArgumentException("Capítulo inexistente");
        }
        return discussao;
    }

    public ProgressoLeitura progressoDe(Usuario usuario) {
        verificarMembro(usuario);
        verificarEdicao();
        return progressos.computeIfAbsent(usuario, u -> new ProgressoLeitura(edicaoAtual));
    }

    // ---------- comentários spoiler-safe (Visitor) ----------

    public List<String> verComentarios(Usuario leitor, int capitulo) {
        Discussao discussao = getDiscussao(capitulo);
        if (!progressoDe(leitor).capituloDestravado(capitulo)) {
            return List.of(discussao.getComentarios().size() + " comentário(s) oculto(s). Conclua o "
                    + tipoObra.nomeDaUnidade() + " " + capitulo + " para ver.");
        }
        ExibicaoVisitor visitor = new ExibicaoVisitor();
        List<String> saida = new ArrayList<>();
        for (Comentario comentario : discussao.getComentarios()) {
            saida.add(visitor.exibir(comentario));
        }
        return saida;
    }

    public int contarComentarios(Usuario autor) {
        int total = 0;
        for (Discussao discussao : discussoes.values()) {
            for (Comentario comentario : discussao.getComentarios()) {
                if (comentario.getAutor() == autor) {
                    total++;
                }
            }
        }
        return total;
    }

    // ---------- ranking (Interpreter) ----------

    public String getFormulaRanking() {
        return formulaRanking;
    }

    public void setFormulaRanking(Usuario admin, String formula) {
        verificarAdmin(admin);
        // monta a árvore (erro de sintaxe falha aqui) e testa com valores zerados
        // (variável desconhecida, como "curtidas", falha aqui), antes de aceitar
        InterpretadorExpressao arvore = new InterpretadorExpressoesAritmeticas(formula);
        arvore.interpretar(contextoDe(0, 0));
        this.formulaRanking = formula;
        this.arvoreRanking = arvore;
    }

    // as variáveis que a fórmula do ranking pode usar
    private Contexto contextoDe(int capitulosLidos, int comentarios) {
        return new Contexto()
                .definir("capitulosLidos", capitulosLidos)
                .definir("comentarios", comentarios);
    }

    public double calcularPontuacao(Usuario membro) {
        int capitulosLidos = progressoDe(membro).getMaxCapituloConcluido();
        int comentarios = contarComentarios(membro);
        // mesma árvore, contexto diferente por membro: nada de reler a fórmula
        return arvoreRanking.interpretar(contextoDe(capitulosLidos, comentarios));
    }

    public List<String> getRanking() {
        List<Usuario> ordenados = new ArrayList<>(membros);
        ordenados.sort(Comparator.comparingDouble(this::calcularPontuacao).reversed()
                .thenComparing(Usuario::getNome));
        List<String> ranking = new ArrayList<>();
        for (int i = 0; i < ordenados.size(); i++) {
            Usuario membro = ordenados.get(i);
            ranking.add((i + 1) + "º " + membro.getNome() + " - " + calcularPontuacao(membro) + " pts");
        }
        return ranking;
    }

    // ---------- encontros (Builder) ----------

    public void agendarEncontro(Usuario admin, Encontro encontro) {
        verificarAdmin(admin);
        if (encontro.getClube() != this) {
            throw new IllegalArgumentException("Encontro de outro clube");
        }
        this.encontros.add(encontro);
    }

    public List<Encontro> getEncontros() {
        return encontros;
    }

    // ---------- ações de admin com desfazer (Command) ----------

    public void executarTarefa(Usuario admin, Tarefa tarefa) {
        verificarAdmin(admin);
        painelAdmin.executarTarefa(tarefa);
    }

    public void desfazerUltimaTarefa(Usuario admin) {
        verificarAdmin(admin);
        painelAdmin.cancelarUltimaTarefa();
    }

    // ---------- denúncias (Chain of Responsibility) ----------

    public String receberDenuncia(Denuncia denuncia) {
        verificarMembro(denuncia.getDenunciante());
        return cadeiaDenuncia.tratarDenuncia(denuncia);
    }
}
