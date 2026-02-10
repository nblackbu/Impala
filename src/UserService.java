import java.util.ArrayList;
import java.util.List;

public class UserService {
    List<User> userList = new ArrayList<>();

    public User findUser(String firstName,String lastName,String middleName) {
        for (int i = 0; i < userList.size(); i++) {
            User user = userList.get(i);
            if (user.getFirstName().equals(firstName) && user.getLastName().equals(lastName) && user.getMiddleName().equals(middleName)) {
                return user;
            }
        }
        return null;
    }

    public User createUser(String firstName,String lastName,String middleName) {
        User user = new User(firstName, lastName, middleName);
        userList.add(user);
        System.out.println("Вы создали нового пользователя " + user.getFirstName() + " " + user.getLastName());
        return user;
    }

    public List<User> getAllUsers() {
        return userList;
    }

    public int getActiveUsers () {
        int count = 0;

        for (int i = 0; i < userList.size(); i++) {
            if (userList.get(i).isActive()) {
                count++;
            }
        }
        return count;
    }
}
