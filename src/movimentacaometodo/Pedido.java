package movimentacaometodo;

public class Pedido {
    private double valorTotal;
    
    public Pedido(double valorTotal) {
        this.valorTotal = valorTotal;
    }
    
    public double getValorTotal() {
        return valorTotal;
    }

    public double calcularDesconto() {
        if (valorTotal > 1000) {
            return valorTotal * 0.10;
        } else if (valorTotal > 500) {
            return valorTotal * 0.05;
        }
        return 0;
    }
}

