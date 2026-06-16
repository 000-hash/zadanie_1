package zad3;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private final String orderNumber;
    private final String customerName;
    private final List<OrderItem> items;
    public Order(String orderNumber, String customerName) {
        this.orderNumber = orderNumber;
        this.customerName = customerName;
        this.items = new ArrayList<>();
    }

    public String getOrderNumber() {
        return orderNumber;
    }
    public String getCustomerName() {
        return customerName;
    }

    public void addItem(OrderItem item){
        items.add(item);
     }
     public double total() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.total();
        }
        return total;
     }

    public static class OrderItem{
        private String productName;
        private double unitPrice;
        private int quantity;
        public OrderItem(String productName, double unitPrice, int quantity) {
            this.productName = productName;
            this.unitPrice = unitPrice;
            this.quantity = quantity;
        }
        public double total(){
            return unitPrice * quantity;

        }

    }
}
