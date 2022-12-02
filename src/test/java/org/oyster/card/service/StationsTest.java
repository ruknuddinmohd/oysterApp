package org.oyster.card.service;

import org.junit.Before;
import org.junit.Test;
import org.oyster.card.app.service.Stations;

import java.util.Properties;

import static org.junit.Assert.*;

public class StationsTest {

    private Stations stations=null;
    private Properties props=null;

    private String invalidStationName;

    private String validStationName;

    @Before
    public void before() {
        this.invalidStationName = "Test";
        this.validStationName = "Holborn";
    }

    @Test
    public void stationInstanceTest(){
        stations = Stations.getInstance();
        assertNotNull(stations);
    }

    @Test
    public void stationsNotNullTest(){
        stations = Stations.getInstance();
        props = stations.getProps();
        assertNotNull(props);
    }

    @Test
    public void stationsPropsSizeTest(){
        stations = Stations.getInstance();
        props = stations.getProps();
        assertTrue(props.size()>0);
    }

    @Test
    public void stationInvalidNameTest(){
        stations = Stations.getInstance();
        props = stations.getProps();
        assertFalse(props.containsKey(invalidStationName));
    }

    @Test
    public void stationValidNameTest(){
        stations = Stations.getInstance();
        props = stations.getProps();
        assertTrue(props.containsKey(validStationName));
    }

    @Test
    public void stationInvalidZoneTest(){
        stations = Stations.getInstance();
        props = stations.getProps();
        assertNull(props.getProperty(invalidStationName));
    }

    @Test
    public void stationZoneTest(){
        String zoneId = "1";
        stations = Stations.getInstance();
        props = stations.getProps();
        assertEquals(zoneId,props.getProperty(validStationName));
    }

}
