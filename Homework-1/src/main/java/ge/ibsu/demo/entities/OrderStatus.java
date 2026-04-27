package ge.ibsu.demo.entities;
 
public enum OrderStatus {
    PENDING("Awaiting processing"),
    PROCESSING("Currently being processed"),
    SHIPPED("Dispatched to carrier"),
    DELIVERED("Received by customer"),
    CANCELLED("Order was cancelled");
 
    private final String description;
 
    OrderStatus(String description) {
        this.description = description;
    }
 
    public String getDescription() {
        return description;
    }
}
 