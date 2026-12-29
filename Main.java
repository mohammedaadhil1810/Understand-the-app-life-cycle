import java.util.List;

public class Main {

    enum State { CREATED, STARTED, RESUMED, PAUSED, STOPPED, DESTROYED }

    static String explain(State s) {
        switch (s) {
            case CREATED:   return "Activity created; setup runs once.";
            case STARTED:   return "Screen is becoming visible.";
            case RESUMED:   return "In the foreground and the user can interact with it.";
            case PAUSED:    return "Partly visible or losing focus (e.g. a dialog or the user switching apps).";
            case STOPPED:   return "Not visible anymore (e.g. user went to the home screen).";
            case DESTROYED: return "Removed from memory (e.g. app closed).";
            default:        return "Unknown state.";
        }
    }

    static void log(State s) {
        System.out.printf("%-10s -> %s%n", s, explain(s));
    }

    public static void main(String[] args) {
        // Simulated sequence: open app, switch away, come back, close app
        List<State> events = List.of(
            State.CREATED, State.STARTED, State.RESUMED,
            State.PAUSED,  State.STOPPED,
            State.STARTED, State.RESUMED,
            State.PAUSED,  State.STOPPED, State.DESTROYED
        );
        System.out.println("== App lifecycle log (simulated) ==");
        for (State s : events) {
            log(s);
        }
    }
}
