import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Representa o arquivo de configuração do jogo (config.ini).
 * Cada chave do arquivo vira um campo com o tipo adequado, para que outros
 * componentes possam acessar os campos individualmente pelos getters.
 * Não há setters: a configuração é somente leitura.
 */
public class GameConfig {

    private long appId;
    private String userName;
    private String language;
    private boolean offline;
    private boolean autoDlc;
    private long buildId;
    private String dlcName;
    private boolean updateDb;
    private String signature;
    private String windowInfo;
    private String lvWindowInfo;
    private String applicationPath;
    private String workingDirectory;
    private boolean waitForExit;
    private boolean noOperation;

    private static final Path ARQUIVO = Path.of("config.ini");

    /** Quantas vezes o arquivo foi lido do disco (deve ser sempre 1). */
    private static final AtomicInteger leituras = new AtomicInteger();

    public static int getLeituras() {
        return leituras.get();
    }

    /** Privado: ninguém fora da classe consegue fazer new GameConfig(). */
    private GameConfig(Path arquivo) throws IOException {
        carregar(arquivo);
    }

    /**
     * Holder idiom: a JVM só carrega a classe Holder na primeira chamada a
     * getInstance(), e a inicialização de classe é thread-safe por garantia
     * da própria JVM. Resultado: criação preguiçosa, uma única leitura do
     * arquivo e nenhum synchronized nas chamadas seguintes.
     */
    private static class Holder {
        private static final GameConfig INSTANCIA = criar();

        private static GameConfig criar() {
            try {
                return new GameConfig(ARQUIVO);
            } catch (IOException e) {
                // Falha cedo com mensagem clara, em vez de seguir com campos zerados.
                throw new UncheckedIOException(
                        "Nao foi possivel ler " + ARQUIVO.toAbsolutePath(), e);
            }
        }
    }

    /** Ponto de acesso global: lê o arquivo só na primeira vez. */
    public static GameConfig getInstance() {
        return Holder.INSTANCIA;
    }

    /** Lê o arquivo chave=valor e preenche os campos. */
    private void carregar(Path arquivo) throws IOException {
        leituras.incrementAndGet();
        System.out.println("[GameConfig] Lendo " + arquivo + " do disco...");
        List<String> linhas = Files.readAllLines(arquivo);
        for (int i = 0; i < linhas.size(); i++) {
            String linha = linhas.get(i);
            if (linha.isBlank()) {
                continue;
            }
            // Separa só no PRIMEIRO '=': WindowInfo e LVWindowInfo são Base64
            // e terminam em '=' / '==', que split("=") jogaria fora.
            String[] partes = linha.split("=", 2);
            if (partes.length < 2) {
                throw new IllegalStateException(
                        arquivo + ", linha " + (i + 1) + ": esperado chave=valor, veio '" + linha + "'");
            }
            atribuir(partes[0].trim(), partes[1].trim());
        }
    }

    private static long numero(String chave, String valor) {
        try {
            return Long.parseLong(valor);
        } catch (NumberFormatException e) {
            throw new IllegalStateException(chave + " deve ser numerico, veio '" + valor + "'", e);
        }
    }

    private void atribuir(String chave, String valor) {
        switch (chave) {
            case "AppId" -> appId = numero(chave, valor);
            case "UserName" -> userName = valor;
            case "Language" -> language = valor;
            case "Offline" -> offline = "1".equals(valor);
            case "AutoDLC" -> autoDlc = "1".equals(valor);
            case "BuildId" -> buildId = numero(chave, valor);
            case "DLCName" -> dlcName = valor;
            case "UpdateDB" -> updateDb = "1".equals(valor);
            case "Signature" -> signature = valor;
            case "WindowInfo" -> windowInfo = valor;
            case "LVWindowInfo" -> lvWindowInfo = valor;
            case "ApplicationPath" -> applicationPath = valor;
            case "WorkingDirectory" -> workingDirectory = valor; // pode ser vazio
            case "WaitForExit" -> waitForExit = "1".equals(valor);
            case "NoOperation" -> noOperation = "1".equals(valor);
            default -> System.err.println("[GameConfig] Aviso: chave desconhecida ignorada: " + chave);
        }
    }

    public long getAppId() { return appId; }
    public String getUserName() { return userName; }
    public String getLanguage() { return language; }
    public boolean isOffline() { return offline; }
    public boolean isAutoDlc() { return autoDlc; }
    public long getBuildId() { return buildId; }
    public String getDlcName() { return dlcName; }
    public boolean isUpdateDb() { return updateDb; }
    public String getSignature() { return signature; }
    public String getWindowInfo() { return windowInfo; }
    public String getLvWindowInfo() { return lvWindowInfo; }
    public String getApplicationPath() { return applicationPath; }
    public String getWorkingDirectory() { return workingDirectory; }
    public boolean isWaitForExit() { return waitForExit; }
    public boolean isNoOperation() { return noOperation; }

    /** Todos os dados do arquivo, no formato original chave=valor. */
    @Override
    public String toString() {
        return String.join(System.lineSeparator(),
                "AppId=" + appId,
                "UserName=" + userName,
                "Language=" + language,
                "Offline=" + bit(offline),
                "AutoDLC=" + bit(autoDlc),
                "BuildId=" + buildId,
                "DLCName=" + dlcName,
                "UpdateDB=" + bit(updateDb),
                "Signature=" + signature,
                "WindowInfo=" + windowInfo,
                "LVWindowInfo=" + lvWindowInfo,
                "ApplicationPath=" + applicationPath,
                "WorkingDirectory=" + workingDirectory,
                "WaitForExit=" + bit(waitForExit),
                "NoOperation=" + bit(noOperation));
    }

    private static String bit(boolean valor) {
        return valor ? "1" : "0";
    }
}
