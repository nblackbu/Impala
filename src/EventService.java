import java.util.List;

public class EventService {
    UserService userService = new UserService();

    public void process(List<Event> eventList) {
        for (int i = 0; i < eventList.size(); i++) {
            Event event = eventList.get(i);
            User user = userService.findUser(event.getFirstName(),
                    event.getLastName(), event.getMiddleName());

            if (user == null) {
                user = userService.createUser(event.getFirstName(),
                        event.getLastName(), event.getMiddleName());
            }
            if (event.getType().equalsIgnoreCase("login")) {
                user.setActive(true);
                user.setCountOfLogin(user.getCountOfLogin() + 1);
            }

            if (event.getType().equalsIgnoreCase("logout")) {
                user.setActive(false);
            }

        }
    }

    public void printUsers() {
        List<User> users = userService.getAllUsers();

        for (int i = 0; i < users.size(); i++) {
            System.out.println(users);
        }

        System.out.println("Всего активных пользователей в системе " + userService.getActiveUsers());
        System.out.println("Всего пользователей в системе " + User.getAllUsers());

    }
}
