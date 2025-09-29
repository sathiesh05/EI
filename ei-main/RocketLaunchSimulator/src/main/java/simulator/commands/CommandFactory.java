package simulator.commands;
import simulator.MissionControl;

public class CommandFactory {
    public Command parse(String line) {
        line = line.trim().toLowerCase();
        if (line.equals("start_checks")) return c -> c.runChecks();
        if (line.equals("launch"))       return c -> c.launch();
        if (line.equals("status"))       return c -> c.status();
        if (line.startsWith("fast_forward")) {
            String[] p = line.split("\\s+");
            if (p.length==2) {
                int s = Integer.parseInt(p[1]);
                return c -> c.fastForward(s);
            }
        }
        return null;
    }
}
