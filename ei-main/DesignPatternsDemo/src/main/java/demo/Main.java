package demo;

import demo.behavioural.observer.ObserverDemo;
import demo.behavioural.strategy.StrategyDemo;
import demo.creational.factory.FactoryDemo;
import demo.creational.singleton.SingletonDemo;
import demo.structural.adapter.AdapterDemo;
import demo.structural.decorator.DecoratorDemo;

import java.util.Scanner;
import java.util.logging.Logger;

public class Main {
    private static final Logger LOG = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        LOG.info("=== Design Patterns Console Demo ===");
        try (Scanner sc = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                System.out.println("\nChoose a demo:\n" +
                        "1. Observer Pattern\n" +
                        "2. Strategy Pattern\n" +
                        "3. Singleton Pattern\n" +
                        "4. Factory Pattern\n" +
                        "5. Adapter Pattern\n" +
                        "6. Decorator Pattern\n" +
                        "0. Exit");
                System.out.print("Enter option: ");
                String choice = sc.nextLine().trim();
                switch (choice) {
    case "1":
        ObserverDemo.run();
        break;
    case "2":
        StrategyDemo.run(sc);
        break;
    case "3":
        SingletonDemo.run();
        break;
    case "4":
        FactoryDemo.run(sc);
        break;
    case "5":
        AdapterDemo.run();
        break;
    case "6":
        DecoratorDemo.run();
        break;
    case "0":
        running = false;
        break;
    default:
        System.out.println("Invalid option");
}

            }
        }
        LOG.info("Application terminated.");
    }
}
