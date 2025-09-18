package Entities;

import java.time.LocalDate;
import java.util.List;

public class Order {
    private final long id;
    private String status;
    private final LocalDate orderDate;
    private LocalDate deliveryDate;
    private List<Entities.Product> products;
    private final Entities.Customer customer;

    public Order (long id, String status, LocalDate orderDate, LocalDate deliveryDate,
                  List<Entities.Product> products, Entities.Customer customer){
        this.id = id;
        this.status = status;
        this.orderDate = orderDate;
        this.deliveryDate = deliveryDate;
        this.products = products;
        this.customer = customer;
    }

    public long getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public LocalDate getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(LocalDate deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public List<Entities.Product> getProducts() {
        return products;
    }

    public void setProducts(List<Entities.Product> products) {
        this.products = products;
    }

    public Entities.Customer getCustomer() {
        return customer;
    }

    @Override
    public String toString() {
        return
                "id=" + id +
                        ", status='" + status + '\'' +
                        ", orderDate=" + orderDate +
                        ", deliveryDate=" + deliveryDate +
                        ", products=" + products +
                        ", customer=" + customer +
                        '}';
    }
}
