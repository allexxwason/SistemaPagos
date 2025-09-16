/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pagos;

public class PagoConCrypto implements MetodoPago {
    private final String wallet;

    public PagoConCrypto(String wallet) {
        this.wallet = wallet;
    }

    @Override
    public boolean autorizar(double monto) {
        System.out.println("Verificando fondos en la wallet " + wallet + " por $" + monto);
        return true; // Simulación: siempre autoriza
    }

    @Override
    public void capturar(double monto) {
        System.out.println("Pago en crypto confirmado por $" + monto);
    }
}
