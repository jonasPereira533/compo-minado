import campoMinado.modelo.Campo;
import org.junit.Test;
import static org.junit.Assert.*;

public class CampoTest {

    private final Campo campo = new Campo(3,3);

    @Test
    public void testVizinhoDireira(){
        Campo vizinho = new Campo(3,4);
        boolean resultado;
        if (campo.adicionarVizinhos(vizinho)) resultado = true;
        else resultado = false;
        assertTrue(resultado);

    }
    @Test
    public void testValorPadraoAtritutoMarcado(){
        assertFalse(campo.isMarcado());
    }

    @Test
    public void testeAlterarMarcacao(){
        campo.alterarMarcacao();
        assertTrue(campo.isMarcado());
    }

    @Test
    public void testteAlterarMarcacaoDuasChamadas(){
        campo.alterarMarcacao();
        campo.alterarMarcacao();
        assertFalse(campo.isMarcado());
    }

}
