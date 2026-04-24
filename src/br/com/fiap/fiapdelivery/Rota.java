package br.com.fiap.fiapdelivery;

public class Rota {

    private Pacote pacote;
    private Veiculo veiculo;

    public Rota(Pacote pacote, Veiculo veiculo) {
        this.pacote = pacote;
        this.veiculo = veiculo;
    }

    public void iniciarEntrega() {
        System.out.println("Iniciando entrega...");
        System.out.println("Pacote: " + pacote.getCodigo());
        System.out.println("Veículo: " + veiculo.getPlaca());
        System.out.println("Status anterior: " + pacote.getStatus());

        pacote.atualizarStatus("Em transporte");

        System.out.println("Status atual: " + pacote.getStatus());
    }
}