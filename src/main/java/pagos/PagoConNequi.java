/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pagos;

public class PagoConNequi implements MetodoPago {
    private final String numeroCelular;

    public PagoConNequi(String numeroCelular) {
        this.numeroCelular = numeroCelular;
    }

    @Override
    public boolean autorizar(double monto) {
        System.out.println("Enviando notificación a Nequi del número " + numeroCelular + " por $" + monto);
        return monto <= 2000; // Simulación: Nequi permite hasta 2000
    }

    @Override
    public void capturar(double monto) {
        System.out.println("Pago con Nequi confirmado por $" + monto);
    }
}
