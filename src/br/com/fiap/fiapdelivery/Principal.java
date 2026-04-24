package br.com.fiap.fiapdelivery;

public class Principal {

    public static void main(String[] args) {

        Veiculo caminhao = new Caminhao("ABC1234", 5000, 6);
        // Veiculo moto = new Moto("XYZ9999", 30, true);

        Pacote pacote = new Pacote("BR999", 10.5);

        Rota rota = new Rota(pacote, caminhao);
        rota.iniciarEntrega();
    }
}