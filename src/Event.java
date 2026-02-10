public class Event {
    private String firstName;
    private String lastName;
    private String middleName;
    private String type;

    public Event(String lastName, String firstName,  String middleName, String type) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.middleName = middleName;
        this.type = type;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
