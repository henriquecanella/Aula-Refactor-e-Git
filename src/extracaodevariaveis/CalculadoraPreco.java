package extracaodevariaveis;

/**
 * EXERCÍCIO: Extração de Variáveis
 * 
 * PROBLEMA: A expressão no return é complexa e difícil de entender.
 * 
 * TAREFA: Extraia partes da expressão em variáveis com nomes descritivos.
 * 
 * DICA: Variáveis extraídas tornam o código mais legível e facilitam a depuração.
 */
public class CalculadoraPreco {
    
    public double calcularPrecoFinal(double precoBase, int quantidade, double taxaImposto) {
        double preco = precoBase * quantidade * 0.1;
        double imposto = (1 + taxaImposto)
        return precoBase * quantidade * imposto - preco + 5.0;
    }
    
    public boolean podeAplicarDesconto(double preco, int quantidade, boolean clienteVIP) {
        boolean cond1 = (preco > 100 && quantidade > 5);
        boolean cond2 = (clienteVIP && preco > 50);
        return cond1 || cond2 ;
    }
}

