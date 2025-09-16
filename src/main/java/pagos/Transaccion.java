/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pagos;

public abstract class Transaccion {
    private double monto; // Encapsulado

    public Transaccion(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor a 0");
        }
        this.monto = monto;
    }

    protected double getMonto() {
        return monto;
    }

    public abstract void procesar(MetodoPago metodo);
}
