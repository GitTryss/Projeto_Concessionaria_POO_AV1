import java.util.ArrayList;

public class Concessionaria {

    public String nome;
    public ArrayList<Veiculo> veiculos;
    public ArrayList<Cliente> clientes;
    public ArrayList<Venda> vendas;
    public int totalVeiculos;
    public int totalClientes;
    public int totalVendas;


    public Concessionaria(String nome) {

        this.nome = nome;
        veiculos = new ArrayList<>();
        clientes = new ArrayList<>();
        vendas = new ArrayList<>();
        totalVeiculos = 0;
        totalClientes = 0;
        totalVendas = 0;

    }

    public boolean adicionarVeiculo(Veiculo v) {
        veiculos.add(v);
        totalVeiculos++;
        return true;
    }

    public boolean removerVeiculo(String placa) {
        for (int i = 0; i < veiculos.size(); i++) {
            if (veiculos.get(i).placa.equals(placa)) {
                veiculos.remove(i);
                totalVeiculos--;
                return true;
            }
        }
        return false;
    }

    public ArrayList<Veiculo> buscarVeiculoPorMarca(String marca) {
        ArrayList<Veiculo> encontrados = new ArrayList<>();
        for (Veiculo v : veiculos) {
            if (v.marca.equalsIgnoreCase(marca)) {
                encontrados.add(v);
            }
        }
        return encontrados;
    }

    public ArrayList<Veiculo> buscarVeiculoPorModelo(String modelo) {
        ArrayList<Veiculo> encontrados = new ArrayList<>();
        for (Veiculo v : veiculos) {
            if (v.modelo.equalsIgnoreCase(modelo)) {
                encontrados.add(v);
            }
        }
        return encontrados;
    }

    public boolean cadastrarCliente(Cliente c) {
        clientes.add(c);
        totalClientes++;
        return true;
    }

    public boolean removerCliente(int id) {
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).id == id) {
                clientes.remove(i);
                totalClientes--;
                return true;
            }
        }
        return false;
    }

    public boolean realizarVenda(String placa, int idCliente, String dataVenda, String formaPagamento, double valor) {
        Veiculo veiculo = null;
        Cliente cliente = null;
        for (Veiculo v : veiculos) {
            if (v.placa.equals(placa) && v.disponivel) {
                veiculo = v;
                break;
            }
        }
        for (Cliente c : clientes) {
            if (c.id == idCliente) {
                cliente = c;
                break;
            }
        }

        if (veiculo == null || cliente == null) {
            return false;
        }


        Venda venda = new Venda(veiculo, cliente, dataVenda, valor, formaPagamento);

        vendas.add(venda);
        totalVendas++;
        veiculo.mudarDisponibilidade(false);
        return true;
    }

    public ArrayList<Veiculo> listarVeiculosDisponiveis() {
        ArrayList<Veiculo> disponiveis = new ArrayList<>();
        for (Veiculo v : veiculos) {
            if (v.disponivel) {
                disponiveis.add(v);
            }
        }
        return disponiveis;
    }

    public ArrayList<Venda> listarVendasRealizadas() {
        return vendas;
    }

    public String toString() {
        return "Concessionária: " + nome + " | Veículos: " + totalVeiculos +
                " | Clientes: " + totalClientes + " | Vendas: " + totalVendas;
    }
}
