package programa.fabricas.nacional;

import programa.interfaces.Pagamento;

public class PagamentoNacional implements Pagamento {
    @Override
    public boolean pagar(double valor) {
        System.out.println("[NACIONAL] Pagamento aprovado");
        return true;
    }
}