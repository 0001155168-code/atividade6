 public class Desenvolvedor extends Funcionario {

        private int quantidadeProjetos;

        public Desenvolvedor(String nome, double salarioBase, int quantidadeProjetos) {
            super(nome, salarioBase);
            this.quantidadeProjetos = quantidadeProjetos;
        }

        @Override
        public double calcularSalario() {
            return getSalarioBase() + (quantidadeProjetos * 500);
        }
    }


