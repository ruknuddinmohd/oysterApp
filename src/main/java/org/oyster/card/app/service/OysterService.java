package org.oyster.card.app.service;

import org.oyster.card.app.utils.Constants;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.logging.Logger;

public class OysterService {

    private static final Logger LOGGER = Logger.getLogger(OysterService.class.getName());

    public boolean validateStationName(String station){

        LOGGER.info("OysterService :: validateStationName() start from here");

        return getStationZone(station) == null ? false : true ;

    }

    public String getStationZone(String station){
        LOGGER.info("OysterService :: getStattionZone() start from here");

        Stations s = Stations.getInstance();
        Properties props = s.getProps();

        return props.getProperty(station.trim().replace(" ","_"));
    }
    public BigDecimal isWithInZoneOne(String sourceZoneId, String destinationZoneId){
        LOGGER.info("OysterService :: isZoneOne() start from here");

        if(sourceZoneId.contains("1") && destinationZoneId.contains("1"))
            return Constants.ZONE_ONE_FARE;
        return null;
    }

    public BigDecimal isAnyZonesOutsideZoneOne(String source,String destination){
        LOGGER.info("OysterService :: isAnyZonesOutsideZoneOne() start from here");

        if((source.contains("2") && destination.contains("2"))
            || (source.contains("3") && destination.contains("3")))
            return Constants.ANY_ZONE_OUTSIDE_ZONE_ONE_FARE;
        return null;
    }

    public BigDecimal isTwoZonesIncludingZoneOne(String source,String destination){
        LOGGER.info("OysterService :: isTwoZonesIncludingZoneOne() start from here");

        if((source.contains("1") && destination.contains("2"))
                || (source.contains("2") && destination.contains("1")))
            return Constants.TWO_ZONES_INCLUDING_ZONE_ONE_FARE;
        return null;
    }

    public BigDecimal isTwoZonesExcludingZoneOne(String source,String destination){
        LOGGER.info("OysterService :: isTwoZonesExcludingZoneOne() start from here");

        if((source.contains("2") && destination.contains("3"))
                || (source.contains("3") && destination.contains("2")))
            return Constants.TWO_ZONES_EXCLUDING_ZONE_ONE_FARE;
        return null;
    }

    public BigDecimal isMoreThanTwoZones(String source,String destination){
        LOGGER.info("OysterService :: isMoreThanTwoZones() start from here");

        if((source.contains("1") && destination.contains("3"))
                || (source.contains("3") && destination.contains("1")))
            return Constants.MORE_THAN_TWO_ZONES_FARE;
        return null;
    }

    public Map<String,String> getStationZone(String source, String destination){
        LOGGER.info("JourneyValidation :: getStattionZone() start from here");

        Map<String,String> zoneMap = new HashMap<>();

        Stations s = Stations.getInstance();
        Properties props = s.getProps();

        zoneMap.put(Constants.SOURCE,props.getProperty(source.trim().replace(" ","_")));
        zoneMap.put(Constants.DESTINATION, destination != null ? props.getProperty(destination.trim().replace(" ","_")) : "");

        return zoneMap;
    }


}
