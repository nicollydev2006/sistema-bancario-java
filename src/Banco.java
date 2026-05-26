import java.util.ArrayList;

public class Banco {

    private ArrayList<ContaBancaria> contas = new ArrayList<>();

    public void criarConta(ContaBancaria conta) {
        contas.add(conta);
        System.out.println("Conta criada com sucesso!");
    }

    public void listarContas() {

        if (contas.isEmpty()) {
            System.out.println("Nenhuma conta cadastrada.");
            return;
        }

        for (ContaBancaria conta : contas) {
            System.out.println(conta);
        }
    }

    public ContaBancaria buscarConta(String titular) {

        for (ContaBancaria conta : contas) {

            if (conta.getTitular().equalsIgnoreCase(titular)) {
                return conta;
            }
        }

        return null;
    }
}
