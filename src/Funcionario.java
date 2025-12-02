 public abstract class Funcionario {

        private String nome;
        private double salarioBase;

        public Funcionario(String nome, double salarioBase) {
            this.nome = nome;
            this.salarioBase = salarioBase;
        }

        public String getNome() {
            return nome;
        }

        public double getSalarioBase() {
            return salarioBase;
        }

        public void setNome(String nome) {
            this.nome = nome;
        }

        public void setSalarioBase(double salarioBase) {
            this.salarioBase = salarioBase;
        }

        // Método que obrigatoriamente será implementado nas subclasses
        public abstract double calcularSalario();
    }


