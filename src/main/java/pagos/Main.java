/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pagos;

public class Main {
    public static void main(String[] args) {
        // Crear una transacción de compra
        Compra compra1 = new Compra(500);
        Compra compra2 = new Compra(1500);
        Compra compra3 = new Compra(2500);

        // Métodos de pago
        MetodoPago tarjeta = new PagoConTarjeta("1234-5678-9012-3456");
        MetodoPago crypto = new PagoConCrypto("miWalletCrypto123");
        MetodoPago nequi = new PagoConNequi("3001234567");
      

        // Procesar con tarjeta
        compra1.procesar(tarjeta); 
        compra2.procesar(tarjeta); 
        compra3.procesar(tarjeta);

        // Procesar con crypto
        compra1.procesar(crypto);
        compra3.procesar(crypto);
        
        //procesar con nequi
        compra2.procesar(nequi);
        compra3.procesar(nequi);
        
    }
}
