// Client Class: FacadeDemo
// Demonstrates how the Facade simplifies the process
// of controlling multiple subsystems.
public class FacadeDemo {
    public static void main(String[] args) {

        // Step 1: Create subsystem objects
        Lights lights = new Lights();
        AirConditioner ac = new AirConditioner();
        MusicSystem music = new MusicSystem();

        // Step 2: Create the Facade and pass subsystem references
        SmartHomeFacade home = new SmartHomeFacade(lights, ac, music);

        // Step 3: Use the simple interface provided by the Facade
        home.startEveningMode();

        System.out.println("----------------------------");

        home.stopEveningMode();
    }
}
