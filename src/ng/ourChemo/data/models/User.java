package ng.ourChemo.data.models;

public class User {

    private String password;
    private String username;
    private String fullName;
    private int id;
    private boolean isLoggedOn;

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public boolean getIsLoggedOn() {
        return isLoggedOn;
    }

    public void setLoggedOn(boolean loggedOn) {
        isLoggedOn = loggedOn;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
