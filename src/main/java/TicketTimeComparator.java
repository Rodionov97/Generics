import java.util.Comparator;

public class TicketTimeComparator implements Comparator<Ticket> {

    /**
     * Сравнивает билеты по длительности перелёта:
     * чем меньше лететь, тем "меньше" билет.
     */
    @Override
    public int compare(Ticket t1, Ticket t2) {
        return t1.getFlightTime() - t2.getFlightTime();
    }
}