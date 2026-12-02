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
}
