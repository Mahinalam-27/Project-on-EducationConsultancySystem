// ABSTRACTION: Abstract class that defines common properties for all persons
public abstract class Person {

    // ENCAPSULATION: private fields with getters/setters
    private int id;
    private String name;
    private String email;
    private String phone;

    // Constructor
    public Person(int id, String name, String email, String phone) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    // Getters
    public int getId()       { return id; }
    public String getName()  { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }

    // Setters
    public void setName(String name)   { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }

    // ABSTRACTION: abstract method - each subclass must implement its own display
    public abstract void displayInfo();

    // Common method available to all subclasses
    public String getBasicInfo() {
        return "ID: " + id + " | Name: " + name + " | Phone: " + phone;
    }
}
