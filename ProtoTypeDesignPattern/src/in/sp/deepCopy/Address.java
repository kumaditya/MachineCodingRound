package in.sp.deepCopy;

public class Address implements ProtoType<Address> {
    private String houseNo;
    private String street;
    private String city;
    private String district;
    private int pincode;

    public Address(String houseNo, String street, String city, String district, int pincode) {
        this.houseNo = houseNo;
        this.street = street;
        this.city = city;
        this.district = district;
        this.pincode = pincode;
    }

    public String getHouseNo() {
        return houseNo;
    }

    public void setHouseNo(String houseNo) {
        this.houseNo = houseNo;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public int getPincode() {
        return pincode;
    }

    public void setPincode(int pincode) {
        this.pincode = pincode;
    }

    private Address(Address original) {
        this.houseNo = original.houseNo;
        this.street = original.street;
        this.city = original.city;
        this.district = original.district;
        this.pincode = original.pincode;
    }

    @Override
    public Address copy() {
        return new Address(this);
    }

    @Override
    public String toString() {
        return "Address{" +
                "houseNo='" + houseNo + '\'' +
                ", street='" + street + '\'' +
                ", city='" + city + '\'' +
                ", district='" + district + '\'' +
                ", pincode=" + pincode +
                '}';
    }
}
