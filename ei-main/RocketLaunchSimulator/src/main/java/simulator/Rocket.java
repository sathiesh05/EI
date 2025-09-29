package simulator;

public class Rocket {
    private final String name;
    private Stage current, next;
    private boolean launched=false, orbit=false, fail=false;
    private double fuel=100, alt=0, speed=0;

    public Rocket(String n, Stage s1, Stage s2) {
        name=n; current=s1; next=s2;
    }

    public void launch() {
        if (launched) { System.out.println("Already launched."); return; }
        launched=true;
        System.out.println("Launch initiated.");
    }

    public void advance(int sec) {
        if (!launched) { System.out.println("Not launched."); return; }
        for (int i=0;i<sec && !orbit && !fail;i++) {
            fuel -= current.burn;
            alt  += current.altGain/1000.0;
            speed+= current.spdGain;
            if (alt>=160 && speed>=28000) { orbit=true; break; }
            if (fuel<=0) {
                if (next!=null) {
                    System.out.println("Stage "+current.num+" complete -> Stage "+next.num);
                    current=next; next=null; fuel=100;
                } else fail=true;
            }
            System.out.println(status());
        }
        if (orbit) System.out.println("Orbit achieved! Mission Successful.");
        if (fail)  System.out.println("Mission Failed due to insufficient fuel.");
    }

    public String status() {
        return String.format("Stage:%d Fuel:%.1f%% Alt:%.1f km Speed:%.1f km/h",
                current.num,fuel,alt,speed);
    }
}
