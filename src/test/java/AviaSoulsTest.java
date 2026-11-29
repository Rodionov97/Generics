import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AviaSoulsTest {

    @Test
    public void shouldCompareTicketsByPrice() {
        Ticket cheap = new Ticket("MSK", "SPB", 3_000, 10, 12);
        Ticket expensive = new Ticket("MSK", "SPB", 7_000, 10, 12);

        Assertions.assertTrue(cheap.compareTo(expensive) < 0);
        Assertions.assertTrue(expensive.compareTo(cheap) > 0);
        Assertions.assertEquals(0, cheap.compareTo(cheap));
    }

    @Test
    public void shouldSortFoundTicketsByPrice() {
        AviaSouls manager = new AviaSouls();

        manager.add(new Ticket("MSK", "SPB", 7_000, 10, 12));
        manager.add(new Ticket("MSK", "SPB", 3_000, 9, 11));
        manager.add(new Ticket("MSK", "SPB", 5_000, 11, 13));
        manager.add(new Ticket("MSK", "KZN", 1_000, 8, 10));

        Ticket[] expected = {
                new Ticket("MSK", "SPB", 3_000, 9, 11),
                new Ticket("MSK", "SPB", 5_000, 11, 13),
                new Ticket("MSK", "SPB", 7_000, 10, 12)
        };

        Ticket[] actual = manager.search("MSK", "SPB");

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldCompareTicketsByFlightTime() {
        Ticket fast = new Ticket("MSK", "SPB", 5_000, 10, 11);
        Ticket slow = new Ticket("MSK", "SPB", 3_000, 10, 15);

        TicketTimeComparator comparator = new TicketTimeComparator();

        Assertions.assertTrue(comparator.compare(fast, slow) < 0);
        Assertions.assertTrue(comparator.compare(slow, fast) > 0);
    }

    @Test
    public void shouldSortFoundTicketsByFlightTime() {
        AviaSouls manager = new AviaSouls();

        manager.add(new Ticket("MSK", "SPB", 7_000, 10, 15));
        manager.add(new Ticket("MSK", "SPB", 3_000, 10, 12));
        manager.add(new Ticket("MSK", "SPB", 5_000, 10, 11));
        manager.add(new Ticket("MSK", "KZN", 1_000, 10, 20));

        Ticket[] expected = {
                new Ticket("MSK", "SPB", 5_000, 10, 11),
                new Ticket("MSK", "SPB", 3_000, 10, 12),
                new Ticket("MSK", "SPB", 7_000, 10, 15)
        };

        Ticket[] actual = manager.searchAndSortBy(
                "MSK",
                "SPB",
                new TicketTimeComparator()
        );

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldSortFlightOverMidnightByFlightTime() {
        Ticket overnight = new Ticket("MSK", "SPB", 4_000, 23, 1);
        Ticket usual = new Ticket("MSK", "SPB", 4_000, 10, 12);

        TicketTimeComparator comparator = new TicketTimeComparator();

        Assertions.assertEquals(120, overnight.getFlightTime());
        Assertions.assertTrue(comparator.compare(overnight, usual) == 0);
    }
}