/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pagos;

public class PagoConTarjeta implements MetodoPago {
    private final String numeroTarjeta;

    public PagoConTarjeta(String numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }

    @Override
    public boolean autorizar(double monto) {
        System.out.println("Autorizando tarjeta " + numeroTarjeta + " por $" + monto);
        return monto < 1000; // Simulación: autorizamos solo si es < 1000
    }

    @Override
    public void capturar(double monto) {
        System.out.println("Pago con tarjeta capturado por $" + monto);
    }
}
