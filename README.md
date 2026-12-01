# LoreClub: projeto integrando os padrões de projeto

Clube de leitura com discussão por capítulo, sem spoiler. 
As APIs da Open Library e do TMDb são simuladas (`OpenLibraryAPI` tem Dom Casmurro, O Hobbit e Torto Arado).

## Resumo dos padrões

| Momento | Padrão | Onde | Por quê |
|---|---|---|---|
| Criar clube | Factory Method | `MetodoFabrica` | o tipo chega como texto ("Livro", "Serie", "Filme"); tipo novo = classe nova, sem `if` |
| | Singleton | `MetodoFabrica`, `MundoAberto`, estados, tipos de denúncia | uma instância só (mundo aberto único por obra; estados comparados com `==`) |
| | Abstract Factory | `IFabricaAbstrata`, `Fabrica*` | terminologia e fonte de busca precisam combinar com o tipo |
| | Bridge | `Clube` (público/privado) ↔ `ITipoObra` (livro/série/filme) | evita 6 subclasses de combinação |
| Escolher obra | Strategy | `BuscaObra`, `Busca*`, `Buscador` | cada tipo busca numa fonte (Open Library / TMDb) |
| | Adapter | `CapitulosAdapter` | Open Library dá páginas; o app usa capítulos (~25 pág./cap.) |
| | Flyweight | `ObraFactory`, `Obra` | mesma obra compartilhada por clubes e edições, sem duplicata |
| | Composite | `ItemObra`, `Capitulo`, `Agrupamento` | livro com partes, série com temporadas |
| | Prototype | `Edicao.clone()` | editar edição nunca sobrescreve a de outro clube |
| Entrar | State | `PedidoEntrada`, `PedidoEstado*` | ciclo do pedido em clube privado |
| | Observer | `PedidoEntrada` → `Usuario`, `ClubePrivado` | avisa quem pediu e inclui o membro se aprovado |
| Ler | Iterator | `Edicao` (`Iterable<Capitulo>`), `Leitura` | lista lido/atual/travado sem expor partes/temporadas |
| | Memento | `ProgressoLeitura`, `ProgressoMemento` | desfazer capítulo marcado por engano (trava os spoilers de novo) |
| Comentar | Template Method | `Comentario.publicar()` | regras anti-spoiler fixas; texto e áudio validam o próprio conteúdo |
| | Decorator | `Publicador`, `Notificacao*`, `CompartilhamentoMundoAberto` | extras combináveis ao publicar |
| | Visitor | `ExibicaoVisitor`, `NotificacaoVisitor` | exibir completo × notificar sem o corpo do comentário |
| Moderar | Chain of Responsibility | `Responsavel*`, `TipoDenuncia*` | spoiler → admin, fora do tema → dono, ofensa/spam → moderação |
| | Command | `Tarefa*`, `PainelAdmin` | ações do admin com desfazer |
| Extras | Interpreter | `InterpretadorExpressoesAritmeticas` | fórmula do ranking definida por clube, como texto |
| | Builder | `EncontroBuilder` | encontro com muitos opcionais e validação |
| | Proxy | `PerfilProxy` | carrega sob demanda e esconde clube privado de terceiros |
| | Facade | `LoreClubFacade` | ações do dia a dia num mesmo lugar |

**Mediator ficou de fora:** o único contato membro → responsável é a denúncia, que já é resolvida pela cadeia de responsabilidade. Um mediador na frente só repassaria a mensagem, sem decidir nada.

## Diagrama de estados (pedido de entrada)

![diagrama de estados](docs/diagrama-estados.png)

## Diagramas de classes

### 1. Criar o clube (Factory Method, Singleton, Abstract Factory, Bridge, Strategy)
![criação do clube](docs/1-criacao-clube.png)

### 2. Obra e edição (Strategy, Adapter, Flyweight, Composite, Prototype, Iterator)
![obra e edição](docs/2-obra-edicao.png)

### 3. Leitura, ranking e encontros (Memento, Interpreter, Builder)
![leitura e ranking](docs/3-leitura-ranking.png)

### 4. Entrada no clube (State, Observer)
![entrada no clube](docs/4-entrada-clube.png)

### 5. Comentários (Template Method, Decorator, Visitor)
![comentários](docs/5-comentarios.png)

### 6. Moderação (Chain of Responsibility, Command)
![moderação](docs/6-moderacao.png)

### 7. Perfil e fachada (Proxy, Facade)
![perfil e fachada](docs/7-perfil-fachada.png)


