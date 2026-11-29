import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;

/** Consultas e exportação de relatórios com Streams, lambdas e coletores. */
public class RelatorioCatalogo {
    private final List<Livro> livros;

    public RelatorioCatalogo(List<Livro> livros) {
        this.livros = new ArrayList<>(livros);
    }

    public long totalLivros() {
        return livros.stream().count();
    }

    public BigDecimal somarPrecos() {
        return livros.stream()
                .map(Livro::getPreco)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Optional<BigDecimal> mediaPrecos() {
        long quantidade = totalLivros();
        if (quantidade == 0) return Optional.empty();
        return Optional.of(somarPrecos().divide(BigDecimal.valueOf(quantidade), 2, RoundingMode.HALF_UP));
    }

    public Optional<Livro> maisCaro() {
        return livros.stream().max(Comparator.comparing(Livro::getPreco));
    }

    public Optional<Livro> menosCaro() {
        return livros.stream().min(Comparator.comparing(Livro::getPreco));
    }

    public List<Livro> filtrarPorAutor(String autor) {
        String consulta = autor == null ? "" : autor.trim();
        return livros.stream()
                .filter(livro -> livro.getAutor().equalsIgnoreCase(consulta))
                .sorted(Comparator.comparing(Livro::getTitulo, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    public List<Livro> filtrarPorAno(int anoInicial, int anoFinal) {
        if (anoInicial > anoFinal) throw new IllegalArgumentException("Intervalo de anos invertido.");
        return livros.stream()
                .filter(livro -> livro.getAnoPublicacao() >= anoInicial
                        && livro.getAnoPublicacao() <= anoFinal)
                .sorted(Comparator.comparingInt(Livro::getAnoPublicacao))
                .collect(Collectors.toList());
    }

    public Map<String, Long> contarPorCategoria() {
        return livros.stream().collect(Collectors.groupingBy(
                Livro::getCategoria, TreeMap::new, Collectors.counting()));
    }

    public String gerarTexto() {
        String maisCaroTexto = maisCaro().map(Livro::toString).orElse("N/D");
        String menosCaroTexto = menosCaro().map(Livro::toString).orElse("N/D");
        String mediaTexto = mediaPrecos().map(BigDecimal::toPlainString).orElse("N/D");
        String categoriasTexto = contarPorCategoria().entrySet().stream()
                .map(item -> "  - " + item.getKey() + ": " + item.getValue())
                .collect(Collectors.joining(System.lineSeparator()));
        if (categoriasTexto.isEmpty()) categoriasTexto = "  (sem livros cadastrados)";
        String livrosTexto = livros.stream().sorted(Comparator.comparing(Livro::getTitulo))
                .map(livro -> "  - " + livro)
                .collect(Collectors.joining(System.lineSeparator()));
        if (livrosTexto.isEmpty()) livrosTexto = "  (sem livros cadastrados)";
        return "RELATÓRIO DO CATÁLOGO DE LIVROS" + System.lineSeparator()
                + "Total de livros: " + totalLivros() + System.lineSeparator()
                + "Soma dos preços: R$ " + somarPrecos().toPlainString() + System.lineSeparator()
                + "Preço médio: R$ " + mediaTexto + System.lineSeparator()
                + "Mais caro: " + maisCaroTexto + System.lineSeparator()
                + "Menos caro: " + menosCaroTexto + System.lineSeparator()
                + "Livros por categoria:" + System.lineSeparator() + categoriasTexto + System.lineSeparator()
                + "Itens do catálogo:" + System.lineSeparator() + livrosTexto + System.lineSeparator();
    }

    public void exportar(Path arquivo) throws IOException {
        Files.write(arquivo, gerarTexto().getBytes(StandardCharsets.UTF_8));
    }
}
