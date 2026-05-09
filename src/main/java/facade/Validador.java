package facade;

import java.util.ArrayList;
import java.util.List;

public abstract class Validador {

    private List<LoteDados> lotesComPendencia = new ArrayList<LoteDados>();

    public void addLotePendente(LoteDados lote) {
        this.lotesComPendencia.add(lote);
    }

    public boolean verificarLoteComPendencia(LoteDados lote) {
        return this.lotesComPendencia.contains(lote);
    }
}