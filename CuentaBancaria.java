import javax.swing.JOptionPane;
import java.util.ArrayList;
public class CuentaBancaria {

    private String titular;
    private double saldo;
    private ArrayList<String> movimientos = new ArrayList<>();

    // Constructor
    public CuentaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    // Consultar saldo
    public void consultarSaldo() {
        System.out.println("Saldo actual: $" + saldo);
    }

    // Depositar dinero
    public void depositar(double cantidad) {

        saldo += cantidad;
        movimientos.add("Depósito: $" + cantidad);

        JOptionPane.showMessageDialog(null,
                "Depósito exitoso.");
    }

    // Retirar dinero
    public void retirar(double cantidad) {

        if (cantidad <= 0) {

            JOptionPane.showMessageDialog(null,
                    "Monto inválido.");


        } else if (cantidad <= saldo) {

            saldo -= cantidad;
            movimientos.add("Retiro: $" + cantidad);

            JOptionPane.showMessageDialog(null,
                    "Retiro exitoso.");

        } else {

            JOptionPane.showMessageDialog(null,
                    "Fondos insuficientes.");

        }
    }
    public double getSaldo() {
        return saldo;
    }
    public String verMovimientos() {

        String historial = "=== ESTADO DE CUENTA ===\n\n";

        historial += "Titular: " + titular + "\n\n";

        for (String movimiento : movimientos) {

            historial += movimiento + "\n";
        }

        historial += "\nSaldo actual: $" + saldo;

        return historial;
    }
}