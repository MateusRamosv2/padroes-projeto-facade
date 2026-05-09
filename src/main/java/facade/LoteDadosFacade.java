package facade;

public class LoteDadosFacade {

    public static boolean verificarPendenciasIngestao(LoteDados lote) {
        if (QualidadeDados.getInstancia().verificarLoteComPendencia(lote)) {
            return false;
        }
        if (SegurancaDados.getInstancia().verificarLoteComPendencia(lote)) {
            return false;
        }
        if (GovernancaDados.getInstancia().verificarLoteComPendencia(lote)) {
            return false;
        }
        return true;
    }
}