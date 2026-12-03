package ng.ourChemo.dto;

import java.util.ArrayList;

public class CreateSaleRequest {

    private String userId;
    private ArrayList<SaleItemRequest> items = new ArrayList<SaleItemRequest>();

    public String getUserId() {
        return userId;
    }
    public void setUserId(String userId) {
        this.userId = userId;
    }
    public ArrayList<SaleItemRequest> getItems() {
        return items;
    }
    public void setItems(ArrayList<SaleItemRequest> items) {
        this.items = items;
    }
}
