package programa.fabricas.internacional;

import programa.fabricas.Fabrica;
import programa.interfaces.Pagamento;
import programa.interfaces.Frete;
import programa.interfaces.NotaFiscal;

public class FabricaInter implements Fabrica {
    @Override
    public Pagamento criarPagamento() {
        return new PagamentoInter();
    }

    @Override
    public Frete criarFrete() {
        return new FreteInter();
    }

    @Override
    public NotaFiscal criarNotaFiscal() {
        return new NotaFiscalInter();
    }
}