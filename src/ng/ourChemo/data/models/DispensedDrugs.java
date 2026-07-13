package ng.ourChemo.data.models;

import java.time.LocalDateTime;
import java.util.List;

public class DispensedDrugs {


    private User dispensedBy;
    private List<DispensedDrug> dispensedDrugs;
    private LocalDateTime dispensedDateTime;
    private int id;



    public int getId() {
    return id;
    }

    public void setId(int id) {
    this.id = id;
    }



    }
