package facade;

public class GovernancaDados extends Validador {

    private static GovernancaDados instancia = new GovernancaDados();

    private GovernancaDados() {};

    public static GovernancaDados getInstancia() {
        return instancia;
    }
}