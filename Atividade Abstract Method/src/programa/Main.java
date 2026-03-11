package programa;

import programa.fabricas.Fabrica;
import programa.fabricas.nacional.FabricaNac;
import programa.fabricas.internacional.FabricaInter;
import programa.servico.Checkout;

public class Main {
    public static void main(String[] args) {
        String pedidoId = "PED-10";

        System.out.println("=== TESTE COM FabricaNacional ===");
        Fabrica fabricaNacional = new FabricaNac();
        Checkout checkoutNacional = new Checkout(fabricaNacional);
        checkoutNacional.finalizar(pedidoId, 99.0, 2.0, "12345-678");  // ← 99.0


        System.out.println("=== TESTE COM FabricaInternacional ===");
        Fabrica fabricaInternacional = new FabricaInter();
        Checkout checkoutInternacional = new Checkout(fabricaInternacional);
        checkoutInternacional.finalizar(pedidoId, 99.0, 3.0, "12345-678");  // ← 99.0
    }
}