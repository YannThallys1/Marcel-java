/**
 * Representa uma bicicleta disponível para aluguel no sistema.
 */
public class Bicicleta {
    private String id;              // Identificador único da bicicleta
    private String modelo;          // Nome do modelo (ex: Mountain King)
    private String tipo;            // urbana, mountain bike ou elétrica
    private double valorAluguelPorHora;
    private boolean disponivel;     // Indica se a bicicleta pode ser alugada no momento

    /**
     * Construtor para criar uma nova bicicleta.
     * Por padrão, toda nova bicicleta é cadastrada como disponível.
     */
    public Bicicleta(String id, String modelo, String tipo, double valorAluguelPorHora) {
        this.id = id;
        this.modelo = modelo;
        this.tipo = tipo;
        this.valorAluguelPorHora = valorAluguelPorHora;
        this.disponivel = true; 
    }

    // Getters e Setters para acesso aos atributos privados
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public double getValorAluguelPorHora() { return valorAluguelPorHora; }
    public void setValorAluguelPorHora(double valorAluguelPorHora) { this.valorAluguelPorHora = valorAluguelPorHora; }

    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }

    @Override
    public String toString() {
        return "Bicicleta{" +
                "id='" + id + '\'' +
                ", modelo='" + modelo + '\'' +
                ", tipo='" + tipo + '\'' +
                ", valor/h=" + valorAluguelPorHora +
                ", disponivel=" + disponivel +
                '}';
    }
}

