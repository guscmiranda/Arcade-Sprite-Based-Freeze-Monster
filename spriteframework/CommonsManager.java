package spriteframework;

public class CommonsManager {

    private static Commons instance;

    public static Commons getInstance() {
        if (instance == null) {
            throw new IllegalStateException("Commons instance not set. Call setInstance first.");
        }
        return instance;
    }

    public static void setInstance(Commons commons) {
        instance = commons;
    }
}