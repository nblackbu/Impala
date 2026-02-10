import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InputService {
    public List<Event> readEvents () {

        List<Event> events = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            String str = scanner.nextLine();
            if (str.equalsIgnoreCase("end")) {
                break;
            }

            String[] arrStr = str.split(" ");
            if (arrStr.length != 4) {
                continue;
            }

            String type = arrStr[0];
            String firstName = arrStr[1];
            String lastName = arrStr[2];
            String middleName = arrStr[3];

            Event event = new Event(firstName, lastName, middleName, type);
            events.add(event);
        }
        return events;
    }
}
