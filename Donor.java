public class Donor extends User {
    private String donorType;

    public Donor(String id, String name, String phone, String donorType) {
        super(id, name, phone);
        this.donorType = donorType;
    }

    public String getDonorType() {
        return donorType;
    }

    @Override
    public String getRole() {
        return "DONOR";
    }

    @Override
    public String toFileLine() {
        return "DONOR," + getId() + "," + getName() + "," + getPhone() + "," + donorType;
    }
}