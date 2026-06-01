import java.util.ArrayList;
import java.util.List;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class Venda {
    private Pessoas.Vendedor Vendedor;
    private Pessoas.Cliente Cliente;
    private Veiculos.Veiculo Veiculo;

    private List<Pessoas.Cliente> ListaClientes = new ArrayList<>();
    private List<Veiculos.Veiculo> ListaVeiculos = new ArrayList<>();

    public void cadastrarCliente(Pessoas.Cliente C) { 
        ListaClientes.add(C); 
    }
    
    public void cadastrarVeiculo(Veiculos.Veiculo V) { 
        ListaVeiculos.add(V); 
    }

    public void realizarVenda(Pessoas.Vendedor V, Pessoas.Cliente C, Veiculos.Veiculo Veic) {
        this.Vendedor = V;
        this.Cliente = C;
        this.Veiculo = Veic;
        
        System.out.println("=== COMPROVANTE DE VENDA ===");
        System.out.println("Vendedor: " + Vendedor.getNome() + " (Cod: " + Vendedor.getCodigoFuncionario() + ")");
        System.out.println("Cliente: " + Cliente.getNome() + " (Cod: " + Cliente.getCodigoCliente() + ")");
        System.out.println("Veículo: " + Veiculo.getModelo() + " | Cor: " + Veiculo.getCor() + " | Placa: " + Veiculo.getPlaca());
        System.out.println("Especificações: " + Veiculo.getQtdPortas() + " portas.");
        System.out.println("----------------------------\n");
    }

    public void mostrarClientes() {
        System.out.println("=== CLIENTES CADASTRADOS ===");
        for (Pessoas.Cliente C : ListaClientes) {
            System.out.println("ID: " + C.getCodigoCliente() + " | Nome: " + C.getNome());
        }
    }

    public void mostrarVeiculos() {
        System.out.println("=== VEICULOS DISPONIVEIS ===");
        for (Veiculos.Veiculo V : ListaVeiculos) {
            System.out.println("Modelo: " + V.getModelo() + " | Cor: " + V.getCor() + " | Placa: " + V.getPlaca() + 
                               " | Portas: " + V.getQtdPortas());
        }
    }
}
