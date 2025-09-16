/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pagos;

public class Compra extends Transaccion {

    public Compra(double monto) {
        super(monto);
    }

    @Override
    public void procesar(MetodoPago metodo) {
        System.out.println("\nProcesando compra por $" + getMonto());

        if (metodo.autorizar(getMonto())) {
            metodo.capturar(getMonto());
            System.out.println("Compra completada ✅");
        } else {
            System.out.println("Compra rechazada ❌");
        }
    }
}
