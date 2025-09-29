package demo.behavioural.observer;

import java.util.ArrayList;
import java.util.List;

public class ObserverDemo {
    public static void run() {
        Stock stock = new Stock("ABC Corp", 100);
        stock.attach(new Investor("Alice"));
        stock.attach(new Investor("Bob"));

        stock.setPrice(105);
        stock.setPrice(98);
    }
}

interface Observer { void update(String symbol, double price); }

class Investor implements Observer {
    private final String name;
    Investor(String n) { name = n; }
    public void update(String symbol, double price) {
        System.out.println(name + " notified: " + symbol + " price = " + price);
    }
}

class Stock {
    private final String symbol;
    private double price;
    private final List<Observer> observers = new ArrayList<>();
    Stock(String s, double p) { symbol = s; price = p; }
    void attach(Observer o) { observers.add(o); }
    void setPrice(double p) {
        if (p <= 0) throw new IllegalArgumentException("Price must be positive");
        price = p;
        observers.forEach(o -> o.update(symbol, price));
    }
}
