import java.util.Arrays;
import java.util.Comparator;

public class AviaSouls {
    private Ticket[] tickets = new Ticket[0];

    /**
     * Добавляет элемент в конец массива.
     */
    private Ticket[] addToArray(Ticket[] current, Ticket ticket) {
        Ticket[] tmp = new Ticket[current.length + 1];

        for (int i = 0; i < current.length; i++) {
            tmp[i] = current[i];
        }

        tmp[tmp.length - 1] = ticket;

        return tmp;
    }

    /**
     * Добавляет билет в менеджер.
     */
    public void add(Ticket ticket) {
        tickets = addToArray(tickets, ticket);
    }

    public Ticket[] findAll() {
        return tickets;
    }

    /**
     * Ищет билеты по маршруту и сортирует их по возрастанию цены.
     */
    public Ticket[] search(String from, String to) {
        Ticket[] result = new Ticket[0];

        for (Ticket ticket : tickets) {
            if (ticket.getFrom().equals(from) && ticket.getTo().equals(to)) {
                result = addToArray(result, ticket);
            }
        }

        Arrays.sort(result);

        return result;
    }

    /**
     * Ищет билеты по маршруту и сортирует их с помощью переданного компаратора.
     */
    public Ticket[] searchAndSortBy(String from, String to, Comparator<Ticket> comparator) {
        Ticket[] result = new Ticket[0];

        for (Ticket ticket : tickets) {
            if (ticket.getFrom().equals(from) && ticket.getTo().equals(to)) {
                result = addToArray(result, ticket);
            }
        }

        Arrays.sort(result, comparator);

        return result;
    }
}