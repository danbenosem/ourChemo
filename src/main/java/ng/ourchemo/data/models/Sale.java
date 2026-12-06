package ng.ourchemo.data.models;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.ArrayList;

@Document(collection = "sales")
public class Sale {

    @Id
    private String id;
    private String processedByUserId;
    private String processedByUsername;
    private LocalDateTime dateTime;
    private ArrayList<SaleItem> items = new ArrayList<SaleItem>();
    private int totalPrice;

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getProcessedByUserId() {
        return processedByUserId;
    }
    public void setProcessedByUserId(String processedByUserId) {
        this.processedByUserId = processedByUserId;
    }
    public String getProcessedByUsername() {
        return processedByUsername;
    }
    public void setProcessedByUsername(String processedByUsername) {
        this.processedByUsername = processedByUsername;
    }
    public LocalDateTime getDateTime() {
        return dateTime;
    }
    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }
    public ArrayList<SaleItem> getItems() {
        return items;
    }
    public void setItems(ArrayList<SaleItem> items) {
        this.items = items;
    }
    public int getTotalPrice() {
        return totalPrice;
    }
    public void setTotalPrice(int totalPrice) {
        this.totalPrice = totalPrice;
    }
}
