package simulator;
import java.util.logging.*;

public class MissionControl {
    private static final Logger LOG = Logger.getLogger(MissionControl.class.getName());
    private static volatile MissionControl instance;
    private Rocket rocket;
    private boolean checks;

    private MissionControl() {}
    public static MissionControl getInstance() {
        if (instance == null) {
            synchronized (MissionControl.class) {
                if (instance == null) instance = new MissionControl();
            }
        }
        return instance;
    }

    public void initRocket() {
        Stage s1 = new Stage(1, 60, 10, 100);
        Stage s2 = new Stage(2, 40, 5, 50);
        rocket = new Rocket("Explorer-1", s1, s2);
    }

    public void runChecks() {
        System.out.println("All systems are 'Go' for launch.");
        checks = true;
    }

    public void launch() {
        if (!checks) { System.out.println("Run start_checks first."); return; }
        rocket.launch();
    }

    public void fastForward(int s) { rocket.advance(s); }
    public void status() { System.out.println(rocket.status()); }
}
