
public abstract class User implements Storable {
    private String id;
    private String name;
    private String phone;

    public User(String id, String name, String phone) {
        this.id = id;
        this.name = name;
        setPhone(phone);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        if (phone == null || !phone.matches("01\\d{9}")) {
            throw new IllegalArgumentException("Phone must be 11 digits starting with 01");
        }
        this.phone = phone;
    }

    public abstract String getRole();

    @Override
    public String toString() {
        return "[" + getRole() + "] " + id + " " + name + " " + phone;
    }
}