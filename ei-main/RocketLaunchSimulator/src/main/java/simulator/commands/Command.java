package simulator.commands;
import simulator.MissionControl;
public interface Command { void execute(MissionControl c) throws Exception; }
