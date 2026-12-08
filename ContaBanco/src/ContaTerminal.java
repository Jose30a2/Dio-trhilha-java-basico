import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) throws Exception {

        int numero; // Numero de cuenta
        String agencia; // Numero agencia
        String nomeCliente; // Nombre del cliente
        Double saldo; // saldo de la cuenta
        String mensaje;

        // Clase Scanner
        Scanner scan = new Scanner(System.in);

        System.out.println("Por favor, digite o numero de agencia: ");
        agencia = scan.nextLine();

        System.out.println("Por favor, digite o numero de conta : ");
        numero = Integer.parseInt(scan.nextLine());

        System.out.println("Por favor, digite o nome do titular :");
        nomeCliente = scan.nextLine();

        System.out.println("Por favor, digite o saldo: ");
        saldo = Double.parseDouble(scan.nextLine());

        mensaje = "Olá " + nomeCliente + " , obrigado por criar uma conta em nosso banco, " +
                "sua agência é " + agencia + " , conta " + numero + " e seu saldo " + saldo +
                " já está disponível para saque.";

        System.out.println("******* MENSAJE DEL SISTEMA ************");
        System.out.println(mensaje);

    }
}
