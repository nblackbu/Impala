import java.util.List;

public class Main {
    public static void main(String[] args) {
        InputService inputService = new InputService();
        List<Event> events = inputService.readEvents();

        EventService eventService = new EventService();
        eventService.process(events);
        eventService.printUsers();
    }

}