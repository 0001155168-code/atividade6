import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Funcionario> funcionarios = new ArrayList<>();

        funcionarios.add(new Desenvolvedor("Ana", 5000, 1));
        funcionarios.add(new Gerente("Carlos", 7000, 200));
        funcionarios.add(new Estagiario("João", 1500)); // opcional

        for (Funcionario f : funcionarios) {
            System.out.println(
                    "Nome: " + f.getNome() +
                            " - Cargo: " + f.getClass().getSimpleName() +
                            " - Salário: R$ " + String.format("%.2f", f.calcularSalario())
            );
        }
    }
}
