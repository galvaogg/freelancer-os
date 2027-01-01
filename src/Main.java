public class Main {
    public static void main(String[] args) {
        var name = IO.readln("Digite seu nome: ");

        System.out.println("""
                ====================================
                          FREELANCER OS
                             v0.1.0
                ====================================
                """);

        System.out.println("Bem-vindo, " + name + "!\n");

        System.out.println("""
                [1] Registrar receita
                [2] Registrar despesa
                [3] Consultar saldo
                [4] Consultar extrato
                [0] Encerrar

                ====================================
                """);

        var option = IO.readln("Escolha uma opção: ");
    }
}