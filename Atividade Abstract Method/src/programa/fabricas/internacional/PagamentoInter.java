package programa.fabricas.internacional;

import programa.interfaces.Pagamento;

public class PagamentoInter implements Pagamento {
    @Override
    public boolean pagar(double valor) {
        System.out.println("[INTERNACIONAL] Pagamento aprovado com taxa");
        return true;
    }
}