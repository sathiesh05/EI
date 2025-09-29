package demo.behavioural.strategy;

import java.util.Scanner;

public class StrategyDemo {
    public static void run(Scanner sc) {
        System.out.print("Enter amount: ");
        double amt = Double.parseDouble(sc.nextLine());
        System.out.print("Choose method (card/upi/paypal): ");
        String method = sc.nextLine().toLowerCase();

        PaymentStrategy strategy;
switch (method) {
    case "card":
        strategy = new CreditCardPayment();
        break;
    case "upi":
        strategy = new UPIPayment();
        break;
    case "paypal":
        strategy = new PayPalPayment();
        break;
    default:
        throw new IllegalArgumentException("Unknown method");
}
new PaymentContext(strategy).pay(amt);

        new PaymentContext(strategy).pay(amt);
    }
}

interface PaymentStrategy {
    void pay(double amt);
}

class CreditCardPayment implements PaymentStrategy {
    public void pay(double amt) {
        System.out.println("Paid ₹" + amt + " by Credit Card");
    }
}

class UPIPayment implements PaymentStrategy {
    public void pay(double amt) {
        System.out.println("Paid ₹" + amt + " via UPI");
    }
}

class PayPalPayment implements PaymentStrategy {
    public void pay(double amt) {
        System.out.println("Paid ₹" + amt + " using PayPal");
    }
}

class PaymentContext {
    private final PaymentStrategy strategy;

    PaymentContext(PaymentStrategy s) {
        strategy = s;
    }

    void pay(double amt) {
        strategy.pay(amt);
    }
}
