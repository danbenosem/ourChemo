package ng.ourChemo.data.models;

public class SaleItem {

    private String drugId;
    private String brand;
    private String genericName;
    private int quantity;
    private int sellingPrice;
    private int lineTotal;

    public String getDrugId() {
        return drugId;
    }
    public void setDrugId(String drugId) {
        this.drugId = drugId;
    }
    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public String getGenericName() {
        return genericName;
    }
    public void setGenericName(String genericName) {
        this.genericName = genericName;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public int getSellingPrice() {
        return sellingPrice;
    }
    public void setSellingPrice(int sellingPrice) {
        this.sellingPrice = sellingPrice;
    }
    public int getLineTotal() {
        return lineTotal;
    }
    public void setLineTotal(int lineTotal) {
        this.lineTotal = lineTotal;
    }
}
