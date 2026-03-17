import java.time.LocalDateTime;
import java.time.Duration;

/**
 * Gerencia o contrato de aluguel entre um cliente e uma bicicleta.
 * Controla os tempos de início/fim e o cálculo do valor.
 */
public class Locacao {
    private Cliente cliente;
    private Bicicleta bicicleta;
    private LocalDateTime dataHoraInicio;
    private LocalDateTime dataHoraDevolucao;
    private double valorTotal;
    private boolean pago;           // Status do pagamento

    /**
     * Inicia uma locação, registrando o horário atual e bloqueando a bicicleta.
     */
    public Locacao(Cliente cliente, Bicicleta bicicleta) {
        this.cliente = cliente;
        this.bicicleta = bicicleta;
        this.dataHoraInicio = LocalDateTime.now();
        this.pago = false;
        // Marca a bicicleta como indisponível no momento que o aluguel é criado
        this.bicicleta.setDisponivel(false);
    }

    /**
     * Calcula o valor do aluguel baseado no tempo decorrido.
     * Regra: Se o uso for menor que 1 hora, cobra-se o valor integral de 1 hora.
     */
    public double calcularValorParcial() {
        if (dataHoraInicio == null)
            return 0.0;

        Duration duracao = Duration.between(dataHoraInicio, LocalDateTime.now());
        long horas = duracao.toHours();
        
        // Regra do arredondamento para cima caso tenha passado alguns minutos desde a última hora cheia
        if (duracao.toMinutes() % 60 > 0)
            horas++;

        // Garantia de cobrança mínima de 1 hora
        if (horas == 0 && duracao.toMinutes() > 0)
            horas = 1;

        return horas * bicicleta.getValorAluguelPorHora();
    }

    /**
     * Finaliza a locação, registra a devolução e libera a bicicleta para novo uso.
     */
    public void finalizarLocacao() {
        this.dataHoraDevolucao = LocalDateTime.now();
        this.valorTotal = calcularValorParcial();
        this.bicicleta.setDisponivel(true); // Libera a bike
        this.pago = true;
    }

    // Getters e Setters
    public Cliente getCliente() {
        return cliente;
    }

    public Bicicleta getBicicleta() {
        return bicicleta;
    }

    public LocalDateTime getDataHoraInicio() {
        return dataHoraInicio;
    }

    public LocalDateTime getDataHoraDevolucao() {
        return dataHoraDevolucao;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public boolean isPago() {
        return pago;
    }

    @Override
    public String toString() {
        return "Locacao{" +
                "cliente=" + cliente.getNomeCompleto() +
                ", bicicleta=" + bicicleta.getModelo() +
                ", inicio=" + dataHoraInicio +
                ", valorTotal=" + valorTotal +
                ", pago=" + pago +
                '}';
    }
}

