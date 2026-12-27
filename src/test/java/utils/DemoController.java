
package utils;

public class DemoController {

    // Central control
    public static final boolean DEMO_MODE = true;

    // Browser interaction delay
    private static final int DELAY = 2000;

    public static void pause() {

        if (DEMO_MODE) {
            try {
                Thread.sleep(DELAY);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
