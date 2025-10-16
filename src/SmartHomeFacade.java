// Facade Class: SmartHomeFacade
// Provides a unified interface to control
// multiple subsystems (Lights, AirConditioner, MusicSystem).
public class SmartHomeFacade {

    // References to the subsystem objects
    private Lights lights;
    private AirConditioner ac;
    private MusicSystem music;

    // Constructor initializes all subsystem components
    public SmartHomeFacade(Lights lights, AirConditioner ac, MusicSystem music) {
        this.lights = lights;
        this.ac = ac;
        this.music = music;
    }

    // Simplified operation for the user - "Evening Mode"
    // The facade coordinates all subsystems automatically
    public void startEveningMode() {
        System.out.println("Starting Evening Mode...");
        lights.on();     // Turn lights ON
        ac.on();         // Turn AC ON
        music.play();    // Start playing music
    }

    // Simplified operation to stop all systems
    public void stopEveningMode() {
        System.out.println("Stopping Evening Mode...");
        music.stop();    // Stop music
        ac.off();        // Turn AC OFF
        lights.off();    // Turn lights OFF
    }
}
