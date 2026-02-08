public class прак3 {

    public static void main(String[] args) {

        Order order = new Order(2, 5000);

        Payment payment = new CardPayment();
        Delivery delivery = new CourierDelivery();
        Notification notification = new EmailNotification();

        double total = order.getTotal();
        payment.pay(total);
        delivery.deliver();
        notification.send("Order completed!");
    }
}

class Order {
    private int quantity;
    private double price;

    public Order(int quantity, double price) {
        this.quantity = quantity;
        this.price = price;
    }

    public double getTotal() {
        return quantity * price;
    }
}

interface Payment {
    void pay(double amount);
}

class CardPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid by card: " + amount);
    }
}

class CashPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid by cash: " + amount);
    }
}

interface Delivery {
    void deliver();
}

class CourierDelivery implements Delivery {
    public void deliver() {
        System.out.println("Delivered by courier");
    }
}

class PostDelivery implements Delivery {
    public void deliver() {
        System.out.println("Delivered by post");
    }
}

interface Notification {
    void send(String message);
}

class EmailNotification implements Notification {
    public void send(String message) {
        System.out.println("Email: " + message);
    }
}

class SmsNotification implements Notification {
    public void send(String message) {
        System.out.println("SMS: " + message);
    }
}