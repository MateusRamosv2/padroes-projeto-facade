package facade;

public class LoteDados {

    public boolean autorizarIngestao() {
        return LoteDadosFacade.verificarPendenciasIngestao(this);
    }
}