package org.oyster.card.app;

import org.oyster.card.app.exception.FareException;
import org.oyster.card.app.exception.JourneyException;
import org.oyster.card.app.logger.LoggerConfiguration;
import org.oyster.card.app.service.*;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Scanner;
import java.util.logging.Logger;

public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        LoggerConfiguration.config();

            try {
                Scanner scanner = new Scanner(System.in);
                System.out.print("Load the initial amount : ");
                String initialAmount = scanner.next();

                Card card = new Card();
                card.credit(new BigDecimal(initialAmount));
                LOGGER.info("Card has been loaded with : " + initialAmount);

                while(true) {

                    System.out.println("Supported Stations: Holborn, Aldgate, Earls Court, Hammersmith, Arsenal, Wimbledon" );
                    System.out.println(" ");
                    System.out.print("Enter source: ");
                    String source = scanner.next();
                    System.out.print("Enter destination: ");
                    String destination = scanner.next();
                    System.out.println(" ");
                    System.out.println("Supported Transport: Tube, Bus" );
                    System.out.println(" ");
                    System.out.print("Enter Transport Type: ");
                    String tube = scanner.next();


                    Journey journey = new Journey.JourneyBuilder()
                            .source(source)
                            .destination(destination)
                            .card(card)
                            .type(TransportFactory.getInstance(tube))
                            .build();

                    journey.getType().validate(card);
                    journey.getType().initialDebit(card);
                    OysterService service = new OysterService();
                    Map<String, String> zoneMap = service.getStationZone(source, destination);
                    journey.getType().chargedFare(card, zoneMap);
                    LOGGER.info("Traveled from " + source + " to " + destination);
                    LOGGER.info("Remaining balance after journey fare : " + card.getBalance().floatValue());

                    System.out.print("Do you want to continue, Y/N ");
                    String isExit = scanner.next();

                    if (isExit.isEmpty() || isExit.equalsIgnoreCase("No")
                            || isExit.equalsIgnoreCase("N"))
                        break;
                }

            } catch (FareException | JourneyException e) {
                LOGGER.severe(e.getMessage());

            }
    }
}