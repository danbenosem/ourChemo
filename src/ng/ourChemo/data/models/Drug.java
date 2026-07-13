package ng.ourChemo.data.models;

import java.time.LocalDate;

public class Drug {

    private int id;
    private String name;
    private String brand;
    private LocalDate expiryDate;
    private int price;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}


