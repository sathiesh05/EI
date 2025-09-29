package simulator;

import simulator.commands.*;
import java.util.*;
import java.util.logging.*;

public class Main {
    private static final Logger LOG = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        Logger root = Logger.getLogger("");
        root.setLevel(Level.INFO);
        root.addHandler(new ConsoleHandler());

        MissionControl control = MissionControl.getInstance();
        control.initRocket();

        Scanner sc = new Scanner(System.in);
        CommandFactory factory = new CommandFactory();

        System.out.println("Commands: start_checks | launch | fast_forward X | status | exit");
        while (true) {
            System.out.print("> ");
            String line = sc.nextLine().trim();
            if (line.equalsIgnoreCase("exit")) break;
            if (line.isEmpty()) continue;
            try {
                Command cmd = factory.parse(line);
                if (cmd == null) { System.out.println("Unknown command"); continue; }
                cmd.execute(control);
            } catch (Exception e) {
                LOG.log(Level.SEVERE, "Error", e);
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Goodbye.");
    }
}
