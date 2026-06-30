package Solid;

interface PaymentService{
    void pay(double amount);
}


public class Order {
    private int orderId;
    private String product;
    private double amount;

    Order(int orderId, String product, double amount){
        this.orderId = orderId;
        this.product = product;
        this.amount = amount;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getProduct() {
        return product;
    }

    public double getAmount() {
        return amount;
    }
}

class CreditCardPayment implements PaymentService{

    public void pay(double amount){
        System.out.println("Amount "+amount +" is being paid via Credit card");
    }
}
class UPIPayment implements PaymentService{
    public void pay(double amount){
        System.out.println("Amount "+ amount+ " is being paid via UPI");
    }
}

class InvoiceGenerator{
    public void generateInvoice(int orderId, String product, double amount){
        System.out.println("Order ID "+orderId);
        System.out.println("Product "+product);
        System.out.println("Amount "+amount);
    };
}
class OrderRepository{
    public void saveOrder(){
        System.out.println("Order Saved");
    };
}

class OrderProcessor{

    public void orderCheckout(Order order, PaymentService paymentService) {

        if(order == null){
            System.out.println("no order Found");
            return;
        }
        if(paymentService == null){
            System.out.println("no payment method Found");
            return;
        }
        InvoiceGenerator invoice = new InvoiceGenerator();
        invoice.generateInvoice(order.getOrderId(), order.getProduct(), order.getAmount());
        OrderRepository orderRepository = new OrderRepository();
        orderRepository.saveOrder();
        paymentService.pay(order.getAmount());
        System.out.println("Order placed");
    }
}

class Main{
    public static void main(String[] args){
        Order order= new Order(1,"Phone",1000);
        PaymentService payment= new CreditCardPayment();
        OrderProcessor placeOrder = new OrderProcessor();
        placeOrder.orderCheckout(order,payment);

        System.out.println("==========================");

        Order order2 = new Order(2, "Laptop", 5000);
        PaymentService upi = new UPIPayment();
        placeOrder.orderCheckout(order2, upi);
    }
}