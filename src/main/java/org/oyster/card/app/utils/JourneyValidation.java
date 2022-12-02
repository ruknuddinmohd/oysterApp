package org.oyster.card.app.utils;

import org.oyster.card.app.service.Stations;

import java.util.Properties;
import java.util.logging.Logger;

public class JourneyValidation {
    private static final Logger LOGGER = Logger.getLogger(JourneyValidation.class.getName());

    public String validateStationName(String station){
        LOGGER.info("JourneyValidation :: validateStationName() start from here");

        Stations s = Stations.getInstance();
        Properties props = s.getProps();

        return props.getProperty(station.trim().replace(" ","_"));
    }

}
