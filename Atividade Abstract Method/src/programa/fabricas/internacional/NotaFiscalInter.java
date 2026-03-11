package programa.fabricas.internacional;

import programa.interfaces.NotaFiscal;

public class NotaFiscalInter implements NotaFiscal {
    @Override
    public String emitir(String pedidoId, double valor) {
        return "NF-INT-" + pedidoId;
    }
}