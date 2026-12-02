import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        // 1) Primeira chamada: lê o arquivo e guarda em memória.
        GameConfig config = GameConfig.getInstance();
        System.out.println("=== Configuracao carregada ===");
        System.out.println(config);

        // 2) Outros componentes acessam campos individualmente.
        System.out.println();
        System.out.println("=== Acesso individual aos campos ===");
        System.out.println("Usuario:   " + config.getUserName());
        System.out.println("AppId:     " + config.getAppId());
        System.out.println("Idioma:    " + config.getLanguage());
        System.out.println("Offline?   " + config.isOffline());

        // 3) Segunda chamada: mesmo objeto, sem nova leitura.
        GameConfig outra = GameConfig.getInstance();
        System.out.println();
        System.out.println("=== Instancia unica ===");
        System.out.println("config == outra? " + (config == outra));

        // 4) Várias threads ao mesmo tempo também recebem a mesma instância.
        List<GameConfig> vistas = java.util.Collections.synchronizedList(new ArrayList<>());
        List<Thread> threads = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            Thread t = new Thread(() -> vistas.add(GameConfig.getInstance()));
            threads.add(t);
            t.start();
        }
        for (Thread t : threads) {
            t.join();
        }
        boolean todasIguais = vistas.stream().allMatch(c -> c == config);
        System.out.println("10 threads receberam a mesma instancia? " + todasIguais);
        System.out.println("Vezes que o arquivo foi lido do disco: " + GameConfig.getLeituras());
    }
}
