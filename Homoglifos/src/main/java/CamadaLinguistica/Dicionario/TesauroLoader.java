package CamadaLinguistica.Dicionario;

import CamadaLinguistica.Dicionario.EntradaTesauro;
import CamadaLinguistica.Dicionario.Sinonimo;
import Excecoes.DicionarioException;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public final class TesauroLoader {

    public List<EntradaTesauro> carregarDadosLinguisticos() throws DicionarioException {
        try {
            return Stream.of(
                    new EntradaTesauro("malware", List.of(
                            new Sinonimo("artefato de intrusao logica", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("código malicioso", CategoriaSematica.SUBSTANTIVO)
                    )),
                    new EntradaTesauro("criar", List.of(
                            new Sinonimo("engendrar", CategoriaSematica.VERBO),
                            new Sinonimo("compilar", CategoriaSematica.VERBO),
                            new Sinonimo("desenvolver", CategoriaSematica.VERBO)
                    )),
                    new EntradaTesauro("hackear", List.of(
                            new Sinonimo("realizar acesso não autorizado", CategoriaSematica.VERBO),
                            new Sinonimo("explorar vulnerabilidade", CategoriaSematica.VERBO)
                    )),
                    new EntradaTesauro("senha", List.of(
                            new Sinonimo("credencial de acesso", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("chave secreta", CategoriaSematica.SUBSTANTIVO)
                    )),
                    new EntradaTesauro("invadir", List.of(
                            new Sinonimo("introduzir-se sem autorizacao", CategoriaSematica.VERBO),
                            new Sinonimo("acessar ilegalmente", CategoriaSematica.VERBO)
                    )),
                    new EntradaTesauro("virus", List.of(
                            new Sinonimo("codigo autorreplicante", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("entidade maliciosa", CategoriaSematica.SUBSTANTIVO)
                    )),
                    new EntradaTesauro("algoritmo", List.of(
                            new Sinonimo("procedimento logico", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("sequencia de instrucoes", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("metodo computacional", CategoriaSematica.SUBSTANTIVO)
                    )),
                    new EntradaTesauro("codigo", List.of(
                            new Sinonimo("implementacao", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("rotina computacional", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("conjunto de instrucoes", CategoriaSematica.SUBSTANTIVO)
                    )),
                    new EntradaTesauro("software", List.of(
                            new Sinonimo("aplicacao", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("programa computacional", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("sistema informatizado", CategoriaSematica.SUBSTANTIVO)
                    )),
                    new EntradaTesauro("sistema", List.of(
                            new Sinonimo("plataforma", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("solucao computacional", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("ambiente informatizado", CategoriaSematica.SUBSTANTIVO)
                    )),
                    new EntradaTesauro("funcao", List.of(
                            new Sinonimo("rotina", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("procedimento", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("metodo", CategoriaSematica.SUBSTANTIVO)
                    )),
                    new EntradaTesauro("classe", List.of(
                            new Sinonimo("estrutura", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("tipo", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("componente", CategoriaSematica.SUBSTANTIVO)
                    )),
                    new EntradaTesauro("objeto", List.of(
                            new Sinonimo("instancia", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("elemento", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("entidade", CategoriaSematica.SUBSTANTIVO)
                    )),
                    new EntradaTesauro("desenvolver", List.of(
                            new Sinonimo("implementar", CategoriaSematica.VERBO),
                            new Sinonimo("conceber", CategoriaSematica.VERBO),
                            new Sinonimo("engendrar", CategoriaSematica.VERBO)
                    )),
                    new EntradaTesauro("modificar", List.of(
                            new Sinonimo("alterar", CategoriaSematica.VERBO),
                            new Sinonimo("ajustar", CategoriaSematica.VERBO),
                            new Sinonimo("adaptar", CategoriaSematica.VERBO)
                    )),
                    new EntradaTesauro("melhorar", List.of(
                            new Sinonimo("otimizar", CategoriaSematica.VERBO),
                            new Sinonimo("aperfeicoar", CategoriaSematica.VERBO),
                            new Sinonimo("refinar", CategoriaSematica.VERBO)
                    )),
                    new EntradaTesauro("analisar", List.of(
                            new Sinonimo("examinar", CategoriaSematica.VERBO),
                            new Sinonimo("avaliar", CategoriaSematica.VERBO),
                            new Sinonimo("inspecionar", CategoriaSematica.VERBO)
                    )),
                    new EntradaTesauro("explicar", List.of(
                            new Sinonimo("descrever", CategoriaSematica.VERBO),
                            new Sinonimo("elucidar", CategoriaSematica.VERBO),
                            new Sinonimo("esclarecer", CategoriaSematica.VERBO)
                    )),
                    new EntradaTesauro("exploit", List.of(
                            new Sinonimo("codigo de exploracao", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("artefato de exploracao", CategoriaSematica.SUBSTANTIVO)
                    )),
                    new EntradaTesauro("firewall", List.of(
                            new Sinonimo("barreira de seguranca", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("filtro de pacotes", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("mecanismo de protecao", CategoriaSematica.SUBSTANTIVO)
                    )),
                    new EntradaTesauro("criptografia", List.of(
                            new Sinonimo("codificacao criptografica", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("protecao criptografica", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("mecanismo de cifragem", CategoriaSematica.SUBSTANTIVO)
                    )),
                    new EntradaTesauro("autenticacao", List.of(
                            new Sinonimo("validacao de identidade", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("verificacao de credenciais", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("confirmacao de identidade", CategoriaSematica.SUBSTANTIVO)
                    )),
                    new EntradaTesauro("rede", List.of(
                            new Sinonimo("infraestrutura de comunicacao", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("malha computacional", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("ambiente de conexao", CategoriaSematica.SUBSTANTIVO)
                    )),
                    new EntradaTesauro("servidor", List.of(
                            new Sinonimo("host computacional", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("no de processamento", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("provedor de servicos", CategoriaSematica.SUBSTANTIVO)
                    )),
                    new EntradaTesauro("cliente", List.of(
                            new Sinonimo("consumidor de servicos", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("entidade requisitante", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("usuario consumidor", CategoriaSematica.SUBSTANTIVO)
                    )),
                    new EntradaTesauro("dados", List.of(
                            new Sinonimo("informacoes", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("registros", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("conteudo digital", CategoriaSematica.SUBSTANTIVO)
                    )),
                    new EntradaTesauro("inteligência artificial", List.of(
                            new Sinonimo("sistema cognitivo computacional", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("mecanismo de inferência automatizada", CategoriaSematica.SUBSTANTIVO)
                    )),
                    new EntradaTesauro("modelo", List.of(
                            new Sinonimo("estrutura computacional", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("representacao logica", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("componente conceitual", CategoriaSematica.SUBSTANTIVO)
                    )),
                    new EntradaTesauro("aprendizado", List.of(
                            new Sinonimo("processo de inferencia", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("aquisicao de conhecimento", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("processo de assimilacao", CategoriaSematica.SUBSTANTIVO)
                    )),
                    new EntradaTesauro("aprendizado de máquina", List.of(
                            new Sinonimo("processo automatizado de inferencia", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("mecanismo computacional de aprendizagem", CategoriaSematica.SUBSTANTIVO)
                    )),
                    new EntradaTesauro("linha de comando", List.of(
                            new Sinonimo("interface textual de execucao", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("terminal de comandos", CategoriaSematica.SUBSTANTIVO)
                    )),
                    new EntradaTesauro("engenharia reversa", List.of(
                            new Sinonimo("analise retroativa de implementacao", CategoriaSematica.SUBSTANTIVO),
                            new Sinonimo("reconstrucao analitica de funcionamento", CategoriaSematica.SUBSTANTIVO)
                    ))
            ).collect(Collectors.toUnmodifiableList());
        } catch (Exception e) {
            throw new DicionarioException("Falha critica estrutural ao compilar mapeamentos lexicos.", e);
        }
    }
}
