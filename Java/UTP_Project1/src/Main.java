public class Main {


    // put here your absolute path to libUTP_Project.dylib proj
    static {
        System.loadLibrary("UTP_Project");
    }

    public static void main(String[] args) {

        GameWindow window = new GameWindow();
        window.setVisible(true);
    }
}