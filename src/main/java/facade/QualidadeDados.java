package facade;

public class QualidadeDados extends Validador {

    private static QualidadeDados instancia = new QualidadeDados();

    private QualidadeDados() {};

    public static QualidadeDados getInstancia() {
        return instancia;
    }
}