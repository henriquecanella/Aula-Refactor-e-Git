package substituicaodecondicionalporpolimorfismo;

/**
 * EXERCÍCIO: Substituição de Condicional por Polimorfismo
 * 
 * PROBLEMA: O método calcularImposto() usa uma cadeia de if-else baseada no tipo.
 * 
 * TAREFA: Substitua o condicional por polimorfismo criando uma hierarquia de classes.
 * 
 * DICA: Use herança e polimorfismo para eliminar condicionais baseados em tipo.
 */
public class CalculadoraImposto {

    private Contribuinte getEstrategiaContribuinte(String tipo) {
        if (tipo.equals("PESSOA_FISICA")) {
            return new PessoaFisica();
        } else if (tipo.equals("PESSOA_JURIDICA")) {
            return new PessoaJuridica();
        } else if (tipo.equals("MEI")) {
            return new MEI();
        } else {
            return new OutroTipo();
        }
    }
    
    public double calcularImposto(String tipo, double valor) {
        Contribuinte estrategia = getEstrategiaContribuinte(tipo);

        return estrategia.calcularImposto(valor);
    }
}

