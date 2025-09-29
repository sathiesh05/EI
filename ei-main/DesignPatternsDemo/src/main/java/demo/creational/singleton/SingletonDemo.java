package demo.creational.singleton;

public class SingletonDemo {
    public static void run() {
        AppConfig c1 = AppConfig.getInstance();
        AppConfig c2 = AppConfig.getInstance();
        System.out.println("Same instance? " + (c1 == c2));
        System.out.println("Config DB URL: " + c1.getDbUrl());
    }
}

class AppConfig {
    private static volatile AppConfig instance;
    private final String dbUrl = "jdbc:mysql://localhost:3306/demo";

    private AppConfig() { }

    public static AppConfig getInstance() {
        if (instance == null) {
            synchronized (AppConfig.class) {
                if (instance == null) instance = new AppConfig();
            }
        }
        return instance;
    }
    public String getDbUrl() { return dbUrl; }
}
