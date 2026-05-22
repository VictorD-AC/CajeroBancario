import javax.swing.*;

public class CajeroGUI {

    static CuentaBancaria cuenta = new CuentaBancaria("Victor AC", 1000);

    public static void main(String[] args) {

        JFrame ventana = new JFrame("Cajero Bancario");

        ventana.setSize(400, 300);

        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ventana.setLayout(null);



        JButton consultar = new JButton("Consultar saldo");
        consultar.setBounds(100, 30, 180, 40);



        JButton depositar = new JButton("Depositar");
        depositar.setBounds(100, 90, 180, 40);



        JButton retirar = new JButton("Retirar");
        retirar.setBounds(100, 150, 180, 40);

        JButton movimientos = new JButton("Estado de cuenta");
        movimientos.setBounds(100, 210, 180, 40);



        JButton salir = new JButton("Salir");
        salir.setBounds(100, 260, 180, 40);


        consultar.addActionListener(e -> {

            JOptionPane.showMessageDialog(null,
                    "Saldo actual: $" + cuenta.getSaldo());

        });



        depositar.addActionListener(e -> {

            String input = JOptionPane.showInputDialog(
                    "Ingrese monto a depositar");

            double monto = Double.parseDouble(input);

            cuenta.depositar(monto);

            JOptionPane.showMessageDialog(null,
                    "Depósito realizado");

        });


        movimientos.addActionListener(e -> {

            JOptionPane.showMessageDialog(null,
                    cuenta.verMovimientos());

        });



        retirar.addActionListener(e -> {

            String input = JOptionPane.showInputDialog(
                    "Ingrese monto a retirar");

            double monto = Double.parseDouble(input);

            cuenta.retirar(monto);

        });



        salir.addActionListener(e -> {

            System.exit(0);

        });



        ventana.add(consultar);
        ventana.add(depositar);
        ventana.add(retirar);
        ventana.add(movimientos);
        ventana.add(salir);



        ventana.setVisible(true);
    }
}