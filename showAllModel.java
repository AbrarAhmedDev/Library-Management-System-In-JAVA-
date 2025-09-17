package Model;



import java.time.LocalDateTime;

public class showAllModel {
    private int studentId;
    private String name;
    private String email;
    private String phone;
    private LocalDateTime registeredAt;

    // Constructors
    public showAllModel() {}

    public showAllModel(int studentId, String name, String email, String phone, LocalDateTime registeredAt) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.registeredAt = registeredAt;
    }

    // Getters and Setters
    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public LocalDateTime getRegisteredAt() {
        return registeredAt;
    }

    public void setRegisteredAt(LocalDateTime registeredAt) {
        this.registeredAt = registeredAt;
    }
}
