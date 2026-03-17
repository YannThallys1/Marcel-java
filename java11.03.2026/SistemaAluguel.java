import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.time.LocalDateTime;

/**
 * Classe principal de gerenciamento do sistema de aluguel.
 * Centraliza as listas de entidades e as operações de negócio.
 */
public class SistemaAluguel {
    private List<Bicicleta> bicicletas;
    private List<Cliente> clientes;
    private List<Locacao> locacoes;

    public SistemaAluguel() {
        this.bicicletas = new ArrayList<>();
        this.clientes = new ArrayList<>();
        this.locacoes = new ArrayList<>();
    }

    // --- Métodos de Cadastro ---
    
    public void cadastrarBicicleta(Bicicleta b) {
        bicicletas.add(b);
    }

    public void cadastrarCliente(Cliente c) {
        clientes.add(c);
    }

    // --- Gerenciamento de Locações ---

    /**
     * Realiza o aluguel de uma bicicleta para um cliente, se disponível.
     */
    public Locacao alugarBicicleta(Cliente cliente, Bicicleta bicicleta) {
        if (!bicicleta.isDisponivel()) {
            System.out.println("Erro: Bicicleta não está disponível.");
            return null;
        }
        Locacao novaLocacao = new Locacao(cliente, bicicleta);
        locacoes.add(novaLocacao);
        return novaLocacao;
    }

    /**
     * Finaliza o processo de aluguel e libera a bicicleta.
     */
    public void devolverBicicleta(Locacao locacao) {
        locacao.finalizarLocacao();
    }

    // --- Métodos de Consulta e Relatórios ---

    /**
     * Retorna todas as bicicletas que podem ser alugadas agora.
     */
    public List<Bicicleta> listarDisponiveis() {
        return bicicletas.stream()
                .filter(Bicicleta::isDisponivel)
                .collect(Collectors.toList());
    }

    /**
     * Retorna as bicicletas que estão atualmente com clientes.
     */
    public List<Bicicleta> listarAlugadas() {
        return bicicletas.stream()
                .filter(b -> !b.isDisponivel())
                .collect(Collectors.toList());
    }

    /**
     * Busca todas as locações já realizadas por um cliente via CPF.
     */
    public List<Locacao> historicoCliente(String cpf) {
        return locacoes.stream()
                .filter(l -> l.getCliente().getCpf().equals(cpf))
                .collect(Collectors.toList());
    }

    /**
     * Calcula o total recebido em um período específico.
     */
    public double acompanharFaturamento(LocalDateTime inicio, LocalDateTime fim) {
        return locacoes.stream()
                .filter(l -> l.isPago() &&
                        l.getDataHoraDevolucao().isAfter(inicio) &&
                        l.getDataHoraDevolucao().isBefore(fim))
                .mapToDouble(Locacao::getValorTotal)
                .sum();
    }

    /**
     * Método principal para demonstração do sistema.
     */
    public static void main(String[] args) {
        SistemaAluguel sistema = new SistemaAluguel();

        // Inicialização de dados para teste
        Bicicleta b1 = new Bicicleta("001", "Mountain King", "Mountain Bike", 15.0);
        Bicicleta b2 = new Bicicleta("002", "Urbana Eco", "Urbana", 10.0);
        sistema.cadastrarBicicleta(b1);
        sistema.cadastrarBicicleta(b2);

        Cliente c1 = new Cliente("João Silva", "123.456.789-00", "(11) 99999-9999", "joao@email.com");
        sistema.cadastrarCliente(c1);

        System.out.println("Bicicletas disponíveis inicialmente: " + sistema.listarDisponiveis().size());

        // Teste de Aluguel
        Locacao l1 = sistema.alugarBicicleta(c1, b1);
        System.out.println("Após aluguel - Disponíveis: " + sistema.listarDisponiveis().size());
        System.out.println("Valor parcial estimado: " + l1.calcularValorParcial());

        // Teste de Devolução
        sistema.devolverBicicleta(l1);
        System.out.println("Após devolução - Disponíveis: " + sistema.listarDisponiveis().size());
        System.out.println("Valor total pago: " + l1.getValorTotal());
    }
}

