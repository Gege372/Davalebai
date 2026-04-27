package ge.ibsu.demo.dto;
 
public class ProductStats {
 
    private final String category;
    private final Double averagePrice;
 
    public ProductStats(String category, Double averagePrice) {
        this.category = category;
        this.averagePrice = averagePrice;
    }
 
    public Double getAveragePrice() {
        return averagePrice;
    }
 
    public String getCategory() {
        return category;
    }
 
    @Override
    public String toString() {
        return "ProductStats{category='" + category + "', averagePrice=" + averagePrice + "}";
    }
}