/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class Pessoas {
    public static abstract class Pessoa {
        private String Nome;
        public Pessoa(String Nome) { this.Nome = Nome; }
        public String getNome() { return Nome; }
    }

    public static class Vendedor extends Pessoa {
        private String CodigoFuncionario;
        public Vendedor(String Nome, String CodigoFuncionario) {
            super(Nome);
            this.CodigoFuncionario = CodigoFuncionario;
        }
        public String getCodigoFuncionario() { return CodigoFuncionario; }
    }

    public static class Cliente extends Pessoa {
        private String CodigoCliente;
        public Cliente(String Nome, String CodigoCliente) {
            super(Nome);
            this.CodigoCliente = CodigoCliente;
        }
        public String getCodigoCliente() { return CodigoCliente; }
    }
}

