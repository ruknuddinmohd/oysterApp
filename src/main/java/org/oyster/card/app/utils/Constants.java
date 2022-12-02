package org.oyster.card.app.utils;

import java.math.BigDecimal;

public interface Constants {

    String SOURCE = "Source";
    String DESTINATION = "Destination";

    BigDecimal ZONE_ONE_FARE = new BigDecimal(2.50);

    BigDecimal ANY_ZONE_OUTSIDE_ZONE_ONE_FARE = new BigDecimal(2.00);

    BigDecimal TWO_ZONES_INCLUDING_ZONE_ONE_FARE = new BigDecimal(3.00);

    BigDecimal TWO_ZONES_EXCLUDING_ZONE_ONE_FARE = new BigDecimal(2.25);

    BigDecimal MORE_THAN_TWO_ZONES_FARE = new BigDecimal(3.20);

    BigDecimal MAX_TUBE_FARE = new BigDecimal(3.20);

    BigDecimal BUS_FARE = new BigDecimal(1.80);

    String STATION_PROPERTY_FILE_PATH = "./src/main/resources/stations.properties";

    String LOGGER_PROPERTY_FILE_PATH = "./src/main/resources/logger.properties";
}
