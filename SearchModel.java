package Model;

import java.sql.Timestamp;

public class SearchModel {
    private int id;
    private String name;
    private String email;
    private String phone;
    private Timestamp registeredAt;

    public SearchModel() {} // default constructor

    public SearchModel(int id) {
        this.id = id;
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public Timestamp getRegisteredAt() { return registeredAt; }
    public void setRegisteredAt(Timestamp registeredAt) { this.registeredAt = registeredAt; }
}
