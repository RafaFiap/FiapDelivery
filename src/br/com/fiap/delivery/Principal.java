package br.com.fiap.delivery;

public class Principal {
    public static void main(String[] args) {
        Veiculo v = new Caminhao("ABC1234", 500, 6);

        Pacote p = new Pacote("BR999", 10.5);

        Rota r = new Rota(p, v);
        r.iniciarEntrega();
    }
}