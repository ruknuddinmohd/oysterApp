package org.oyster.card.service;

import org.junit.Before;
import org.junit.Test;
import org.oyster.card.app.exception.FareException;
import org.oyster.card.app.service.Card;
import org.oyster.card.app.service.OysterService;
import org.oyster.card.app.utils.Constants;

import java.math.BigDecimal;

import static org.junit.Assert.*;

public class OysterServiceTest {

    private OysterService service = null;

    private String invalidStationName;

    private String validStationName;
    private String dummySourceZone;
    private String dummyDestinationZone;
    private Card card;

    @Before
    public void before() {
        service = new OysterService();
        this.invalidStationName = "Test";
        this.validStationName = "Holborn";
        this.dummySourceZone = " ";
        this.dummyDestinationZone = " ";
        this.card = new Card();
    }

    @Test
    public void validateStationNameTest(){
        boolean result = service.validateStationName(validStationName);
        assertTrue(result);
    }

    @Test
    public void validateDummyStationNameTest(){
        boolean result = service.validateStationName(invalidStationName);
        assertFalse(result);
    }

    @Test
    public void getStationZoneByDummyStationNameTest(){
        String result = service.getStationZone(invalidStationName);
        assertNull(result);
    }

    @Test
    public void getStationZoneByEmptyStringTest(){
        String result = service.getStationZone(" ");
        assertNull(result);
    }

    @Test
    public void getStationZoneByStationNameTest(){
        String result = service.getStationZone(validStationName);
        assertNotNull(result);
    }

    @Test
    public void isZoneOneWithDummySourceZoneAndDestinationZoneTest(){
        BigDecimal result = service.isWithInZoneOne(dummySourceZone,dummyDestinationZone);
        assertNull(result);
    }

    @Test
    public void isZoneOneWithValidSourceZoneAndDestinationZoneTest(){
        String sourceZone = "1";
        String destinationZone = "1";
        BigDecimal result = service.isWithInZoneOne(sourceZone,destinationZone);
        assertEquals(Constants.ZONE_ONE_FARE,result);
    }

    @Test
    public void isAnyZonesOutsideZoneOneWithDummySourceZoneAndDestinationZoneTest(){
        BigDecimal result = service.isAnyZonesOutsideZoneOne(dummySourceZone,dummyDestinationZone);
        assertNull(result);
    }

    @Test
    public void isAnyZonesOutsideZoneOneWithValidSourceZoneAndDestinationZoneTest(){
        String sourceZone = "2";
        String destinationZone = "2";
        BigDecimal result = service.isAnyZonesOutsideZoneOne(sourceZone,destinationZone);
        assertEquals(Constants.ANY_ZONE_OUTSIDE_ZONE_ONE_FARE,result);
    }

    @Test
    public void isTwoZonesIncludingZoneOneWithDummySourceZoneAndDestinationZoneTest(){
        BigDecimal result = service.isTwoZonesIncludingZoneOne(dummySourceZone,dummyDestinationZone);
        assertNull(result);
    }

    @Test
    public void isTwoZonesIncludingZoneOneWithValidSourceZoneAndDestinationZoneTest(){
        String sourceZone = "1";
        String destinationZone = "2";
        BigDecimal result = service.isTwoZonesIncludingZoneOne(sourceZone,destinationZone);
        assertEquals(Constants.TWO_ZONES_INCLUDING_ZONE_ONE_FARE,result);
    }

    @Test
    public void isTwoZonesExcludingZoneOneWithDummySourceZoneAndDestinationZoneTest(){
        BigDecimal result = service.isTwoZonesExcludingZoneOne(dummySourceZone,dummyDestinationZone);
        assertNull(result);
    }

    @Test
    public void isTwoZonesExcludingZoneOneWithValidSourceZoneAndDestinationZoneTest(){
        String sourceZone = "2";
        String destinationZone = "3";
        BigDecimal result = service.isTwoZonesExcludingZoneOne(sourceZone,destinationZone);
        assertEquals(Constants.TWO_ZONES_EXCLUDING_ZONE_ONE_FARE,result);
    }

    @Test
    public void isMoreThanTwoZonesWithDummySourceZoneAndDestinationZoneTest(){
        BigDecimal result = service.isMoreThanTwoZones(dummySourceZone,dummyDestinationZone);
        assertNull(result);
    }

    @Test
    public void isMoreThanTwoZonesWithValidSourceZoneAndDestinationZoneTest(){
        String sourceZone = "1";
        String destinationZone = "3";
        BigDecimal result = service.isMoreThanTwoZones(sourceZone,destinationZone);
        assertEquals(Constants.MORE_THAN_TWO_ZONES_FARE,result);
    }

}
