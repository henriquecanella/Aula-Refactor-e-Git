package extracaometodo;

/**
 * EXERCÍCIO: Extração de Método
 * 
 * PROBLEMA: O método calcularTotal() está fazendo muitas coisas e tem código duplicado.
 * 
 * TAREFA: Extraia os cálculos de desconto e imposto em métodos separados.
 * 
 * DICA: Identifique blocos de código que fazem uma coisa específica e extraia-os em métodos nomeados.
 */
public class Calculadora {
    
    public double calcularTotal(double preco, int quantidade, boolean temDesconto, boolean temImposto) {
        double subtotal = preco * quantidade;
        
        subtotal = CalcdDesconto(temDesconto, subtotal, quantidade);

        subtotal = CalcImp(temImposto, subtotal);
        
        return subtotal;
    }

    private double CalcdDesconto(boolean temDesconto, double subtotal, int quantidade) {
        double resp = 0;
        // Cálculo de desconto
        if (temDesconto) {
            if (quantidade > 10) {
                resp = subtotal - (subtotal * 0.15);
            } else if (quantidade > 5) {
                resp = subtotal - (subtotal * 0.10);
            } else {
                resp = subtotal - (subtotal * 0.05);
            }
        }

        return resp;
    }

    private double CalcImp(boolean temImposto, double subtotal) {
        double resp = 0;
        // Cálculo de imposto
        if (temImposto) {
            if (subtotal > 1000) {
                resp = subtotal + (subtotal * 0.20);
            } else if (subtotal > 500) {
                resp = subtotal + (subtotal * 0.15);
            } else {
                resp = subtotal + (subtotal * 0.10);
            }
        }

        return resp;
    }
}

