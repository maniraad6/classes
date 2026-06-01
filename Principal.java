package controle;

import modelo.cliente;
import modelo.veiculo;

public class Principal {

    public static void main(String[] args) {

        cliente cliente1 = new cliente(
                "123.456.789-00",
                "João Silva",
                "Rua A, 100",
                "(48)99999-9999",
                "joao@email.com"
        );

        veiculo veiculo1 = new veiculo(
                "ABC-1234",
                "Corolla",
                2020,
                "Toyota",
                "Prata"
        );

        System.out.println("=== DADOS DO CLIENTE ===");
        System.out.println(cliente1.getNome());
        System.out.println(cliente1.getCpf());
        System.out.println(cliente1.getEndereco());
        System.out.println(cliente1.getTelefone());
        System.out.println(cliente1.getEmail());

        System.out.println("\n=== DADOS DO VEÍCULO ===");
        System.out.println(veiculo1.getModelo());
        System.out.println(veiculo1.getPlaca());
        System.out.println(veiculo1.getAno());
        System.out.println(veiculo1.getFabricante());
        System.out.println(veiculo1.getCor());
    }

}