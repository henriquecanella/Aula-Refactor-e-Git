package renomeacao;

/**
 * EXERCÍCIO: Renomeação
 * 
 * PROBLEMA: Os nomes das variáveis e métodos não são claros e não expressam bem sua intenção.
 * 
 * TAREFA: Renomeie as variáveis e métodos para nomes mais descritivos e expressivos.
 * 
 * DICA: Nomes devem revelar a intenção do código. Evite abreviações e nomes genéricos.
 */
public class Processador {
    
    public void repetirTexto(String texto, int repeticoes) {
        String resultado = "";
        for (int i = 0; i < repeticoes; i++) {
            resultado = resultado + texto;
        }
        System.out.println(resultado);
    }
    
    public int calcularSomaEProduto(int a, int b) {
        return a * b + a + b;
    }
}

