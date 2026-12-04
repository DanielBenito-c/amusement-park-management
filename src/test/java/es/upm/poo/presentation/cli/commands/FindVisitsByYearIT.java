package es.upm.poo.presentation.cli.commands;

import es.upm.poo.data.model.Park;
import es.upm.poo.data.model.Ticket;
import es.upm.poo.data.model.User;
import es.upm.poo.data.repositories.map.ParkRepositoryMap;
import es.upm.poo.data.repositories.map.TicketRepositoryMap;
import es.upm.poo.data.repositories.map.UserRepositoryMap;
import es.upm.poo.presentation.cli.CommandLineInterface;
import es.upm.poo.presentation.view.View;
import es.upm.poo.services.TicketService;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FindVisitsByYearIT {

    private static final LocalDate PURCHASE_DATE = LocalDate.of(2026, 1, 1);
    private static final LocalDate VALID_DATE = LocalDate.of(2026, 1, 2);

    private TestContext createContext() {
        View view = new View();
        UserRepositoryMap userRepository = new UserRepositoryMap();
        ParkRepositoryMap parkRepository = new ParkRepositoryMap();
        TicketService ticketService = new TicketService(new TicketRepositoryMap(),
                userRepository, parkRepository);
        CommandLineInterface commandLineInterface = new CommandLineInterface(view);
        commandLineInterface.add(new FindVisitsByYear(view, ticketService));
        return new TestContext(commandLineInterface, userRepository, parkRepository, ticketService);
    }

    private String runCommandAndCapture(CommandLineInterface commandLineInterface, String input) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOutput = System.out;

        try (PrintStream capturedOutput = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(capturedOutput);
            commandLineInterface.runCommand(new Scanner(input).useDelimiter("[#\\r\\n]"));
        } finally {
            System.setOut(originalOutput);
        }
        return output.toString(StandardCharsets.UTF_8);
    }

    private User createUser(TestContext context, String name, String email) {
        return context.userRepository().create(new User(name, email, LocalDate.of(1996, 1, 1),
                User.Gender.FEMALE, true));
    }

    private Park createPark(TestContext context) {
        return context.parkRepository().create(new Park("Park", "Address", LocalTime.of(9, 0),
                LocalTime.of(20, 0), "Zone", "Theme"));
    }

    private Ticket createTicket(TestContext context, User user, Park park) {
        Ticket ticket = new Ticket(Ticket.TicketType.STANDARD, new BigDecimal("50.00"),
                PURCHASE_DATE, VALID_DATE);
        ticket.setUser(user);
        ticket.setPark(park);
        return context.ticketService().create(ticket);
    }

    @Test
    void testCommandDisplaysVisitsPerUserForRequestedYear() {
        TestContext context = this.createContext();
        User alice = this.createUser(context, "Alice Johnson", "alice@upm.es");
        User marco = this.createUser(context, "Marco Rossi", "marco@upm.es");
        Park park = this.createPark(context);
        this.createTicket(context, alice, park);
        this.createTicket(context, alice, park);
        this.createTicket(context, marco, park);

        String output = this.runCommandAndCapture(context.commandLineInterface(),
                "find-visits-by-year#" + VALID_DATE.getYear());

        assertTrue(output.contains("Visitas por año"));
        assertTrue(output.contains("[alice@upm.es, " + VALID_DATE.getYear() + ", 2]"));
        assertTrue(output.contains("[marco@upm.es, " + VALID_DATE.getYear() + ", 1]"));
    }

    @Test
    void testCommandDisplaysNoItemsWhenThereAreNoVisitsForYear() {
        TestContext context = this.createContext();

        String output = this.runCommandAndCapture(context.commandLineInterface(),
                "find-visits-by-year#" + VALID_DATE.getYear());

        assertTrue(output.contains("No items available"));
    }

    @Test
    void testCommandRejectsNegativeYear() {
        TestContext context = this.createContext();

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> this.runCommandAndCapture(context.commandLineInterface(),
                        "find-visits-by-year#-1"));

        assertTrue(exception.getMessage().contains("-1"));
    }

    private record TestContext(CommandLineInterface commandLineInterface,
                               UserRepositoryMap userRepository,
                               ParkRepositoryMap parkRepository,
                               TicketService ticketService) {
    }
}
