package org.oyster.card.app.service;

import org.oyster.card.app.logger.LoggerConfiguration;
import org.oyster.card.app.utils.Constants;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.logging.Logger;

public class Stations {

    private static final Logger LOGGER = Logger.getLogger(Stations.class.getName());
    private static Stations stations = null;
    private Properties stationProp = null;

    private Stations(){
    }

    public static Stations getInstance(){

        LOGGER.info("Stations :: getInstance() start from here");

        if (null == stations) {

            stations = new Stations();

            stations.getStations();
        }

        return stations;
    }

    private void getStations(){

        LOGGER.info("Stations :: getStations() start from here");

        try (InputStream input = new FileInputStream(Constants.STATION_PROPERTY_FILE_PATH)) {

            stationProp = new Properties();

            stationProp.load(input);

        } catch (IOException ex) {

            LOGGER.severe("Error occured while loading stations from properties file");
        }
    }

    public Properties getProps() {

        LOGGER.info("Stations :: getProps() start from here");

        return stationProp;
    }

}
