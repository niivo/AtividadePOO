/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class Main {
    public static void main(String[] args) {
        Venda sistema = new Venda();

        Pessoas.Vendedor func1 = new Pessoas.Vendedor("Paulo Alves", "V0001");
        Pessoas.Cliente cli1 = new Pessoas.Cliente("Matheus Pereira", "C0001");
        
        // Carro: Modelo, Placa, Cor, QtdPortas
        Veiculos.Carro carro1 = new Veiculos.Carro("Honda City 2024", "ABC-1D23", "preto", 4);
        
        // Moto: Modelo, Placa, Cor (Portas é 0 por padrão)
        Veiculos.Moto moto1 = new Veiculos.Moto("HD Sportglide 2020", "XYZ-9A87", "Preto");

        sistema.cadastrarCliente(cli1);
        sistema.cadastrarVeiculo(carro1);
        sistema.cadastrarVeiculo(moto1);

        sistema.mostrarClientes();
        System.out.println();
        
        sistema.mostrarVeiculos();
        System.out.println();
        
        sistema.realizarVenda(func1, cli1, carro1);
    }
}

