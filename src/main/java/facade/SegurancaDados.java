package facade;

public class SegurancaDados extends Validador {

    private static SegurancaDados instancia = new SegurancaDados();

    private SegurancaDados() {};

    public static SegurancaDados getInstancia() {
        return instancia;
    }
}