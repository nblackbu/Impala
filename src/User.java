public class User {
    private String firstName;
    private String lastName;
    private String middleName;
    private boolean active;
    private int countOfLogin;

    private static int allUsers = 0;

    public User(String firstName, String lastName, String middleName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.middleName = middleName;
        allUsers++;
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

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public int getCountOfLogin() {
        return countOfLogin;
    }

    public void setCountOfLogin(int countOfLogin) {
        this.countOfLogin = countOfLogin;
    }

    public static int getAllUsers() {
        return allUsers;
    }

    public static void setAllUsers(int allUsers) {
        User.allUsers = allUsers;
    }

    @Override
    public String toString() {
        return firstName + lastName + middleName + " | активность  пользователя " + active +
                ", количество логинов пользователя " + countOfLogin;
    }
}
