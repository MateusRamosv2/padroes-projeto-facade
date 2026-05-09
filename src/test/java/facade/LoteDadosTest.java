package facade;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LoteDadosTest {

    @Test
    void deveRetornarPendenciaQualidadeIngestao() {
        LoteDados lote = new LoteDados();
        QualidadeDados.getInstancia().addLotePendente(lote);

        assertEquals(false, lote.autorizarIngestao());
    }

    @Test
    void deveRetornarPendenciaSegurancaIngestao() {
        LoteDados lote = new LoteDados();
        SegurancaDados.getInstancia().addLotePendente(lote);

        assertEquals(false, lote.autorizarIngestao());
    }

    @Test
    void deveRetornarPendenciaGovernancaIngestao() {
        LoteDados lote = new LoteDados();
        GovernancaDados.getInstancia().addLotePendente(lote);

        assertEquals(false, lote.autorizarIngestao());
    }

    @Test
    void deveRetornarLoteSemPendenciaIngestao() {
        LoteDados lote = new LoteDados();


        assertEquals(true, lote.autorizarIngestao());
    }
}