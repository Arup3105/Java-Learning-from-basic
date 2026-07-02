package LLD.Singleton;

public class ConfigManager {
    private String appName;
    private String version;
    private static ConfigManager instance;

    private ConfigManager(){
        this.appName = "MyApp";
        this.version = "1.0.0";
        System.out.println("ConfigManager Initialized");
    }

    public static ConfigManager getInstance(){
        if(instance == null){
            instance =  new ConfigManager();
        }
        return instance;
    }

    public void displayConfig(){
        System.out.println("App name "+ appName+" version "+ version);
    }
}

class Main{
    public static void main(String[] args){
        ConfigManager c1= ConfigManager.getInstance();
        ConfigManager c2= ConfigManager.getInstance();
        c1.displayConfig();
        c2.displayConfig();
    }
}
