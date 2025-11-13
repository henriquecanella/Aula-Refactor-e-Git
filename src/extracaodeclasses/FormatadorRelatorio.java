package extracaodeclasses;

/**
 * SOLUÇÃO: Extração de Classes
 * 
 * Classe extraída para encapsular toda a lógica de formatação do relatório.
 */
public class FormatadorRelatorio {
    
    public String formatarTitulo(String titulo) {
        String tituloFormatado = "=== " + titulo.toUpperCase() + " ===";
        return tituloFormatado;
    }
    
    public String formatarConteudo(String conteudo) {
        String conteudoFormatado = "  " + conteudo.replace("\n", "\n  ");
        return conteudoFormatado;
    }
    
    public String formatarRodape(String rodape) {
        String rodapeFormatado = "--- " + rodape + " ---";
        return rodapeFormatado;
    }
}

