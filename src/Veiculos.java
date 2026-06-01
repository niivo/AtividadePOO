/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class Veiculos {
    public static abstract class Veiculo {
        private String Modelo;
        private String Placa;
        private String Cor;
        private int QtdPortas;

        public Veiculo(String Modelo, String Placa, String Cor, int QtdPortas) {
            this.Modelo = Modelo;
            this.Placa = Placa;
            this.Cor = Cor;
            this.QtdPortas = QtdPortas;
        }

        public String getModelo() { return Modelo; }
        public String getPlaca() { return Placa; }
        public String getCor() { return Cor; }
        public int getQtdPortas() { return QtdPortas; }
    }

    public static class Carro extends Veiculo {
        public Carro(String Modelo, String Placa, String Cor, int QtdPortas) {
            super(Modelo, Placa, Cor, QtdPortas);
        }
    }

    public static class Moto extends Veiculo {
        public Moto(String Modelo, String Placa, String Cor) {
            super(Modelo, Placa, Cor, 0);
        }
    }
}

