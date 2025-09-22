// TODO: Verificar id duplo

public class Main {
    public static void main(String[] args) {
        Concessionaria cons = new Concessionaria("Gripacionária");

        Cliente c1 = new Cliente("Erlon", 1, "7151-8415", "erli007@gmail.com");
        Cliente c2 = new Cliente("Lorde Gwyn", 2, "6120-2115", "cinder_guy190@gmail.com");
        cons.cadastrarCliente(c1);
        cons.cadastrarCliente(c2);

        Veiculo v1 = new Veiculo("Carreta", "Furacão", "AVG1227", 2020, 300000);
        Veiculo v2 = new Veiculo("Fiat", "Uno", "UNO8043", 2019, 40000);
        cons.adicionarVeiculo(v1);
        cons.adicionarVeiculo(v2);

        System.out.println("\nAntes da venda:");
        for (Veiculo v : cons.listarVeiculosDisponiveis()) {
            System.out.println(v);
        }
        cons.realizarVenda("AVG1227", 2, "20/09/2025", "Cartão", 30000);

        System.out.println("\nDepois da venda:");
        for (Veiculo v : cons.listarVeiculosDisponiveis()) {
            System.out.println(v);
        }

        System.out.println("\nVendas realizadas:");
        for (Venda venda : cons.listarVendasRealizadas()) {
            System.out.println(venda);
        }

        System.out.println("\nResumo:");

        System.out.println(cons);
    }
}