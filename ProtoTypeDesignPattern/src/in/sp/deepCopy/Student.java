package in.sp.deepCopy;

public class Student implements ProtoType<Student> {
    private int id;
    private String name;
    private String email;
    private Long phone;

    private Address address;


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public Student(int id, String name, String email, Long phone , Address address) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address=address;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getPhone() {
        return phone;
    }

    public void setPhone(Long phone) {
        this.phone = phone;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    private Student(Student original) {
        this.id = original.id;
        this.name = original.name;
        this.email = original.email;
        this.phone = original.phone;

        // this is eused for deep copy of an object
        this.address=original.address.copy();

    }

    @Override
    public Student copy() {
        return new Student(this);
    }

    public Student shallowCopy()
    {
        return new Student(id,  name,  email,  phone , address);
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phone=" + phone +
                ", address=" + address +
                '}';
    }
}
