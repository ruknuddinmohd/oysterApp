package org.oyster.card.service;

import org.junit.Before;
import org.junit.Test;
import org.oyster.card.app.exception.FareException;
import org.oyster.card.app.service.Card;
import org.oyster.card.app.service.Tube;
import org.oyster.card.app.utils.Constants;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class TubeTest {

    private Card card = null;
    private Tube tube = null;
    private BigDecimal initialAmount = null;

    private Map<String,String> zoneMap = null;

    @Before
    public void before() {
        this.initialAmount = new BigDecimal(30);
        this.zoneMap = new HashMap<>();
        this.zoneMap.put(Constants.SOURCE,"1");
        this.zoneMap.put(Constants.DESTINATION,"2");
        this.card = new Card();
        card.credit(initialAmount);
    }

    @Test(expected = FareException.class)
    public void tubeInstanceCreationWithoutAmountTest(){
        card.debit(initialAmount);
        tube = new Tube();
        tube.validate(card);
    }

    @Test
    public void tubeInstanceCreationWithSufficientAmountTest(){
        tube = new Tube();
        tube.validate(card);
        assertNotNull(tube);
    }


    @Test
    public void tubeGetCardBalanceWithoutDestinationTest(){
        BigDecimal expected = initialAmount.subtract(Constants.MAX_TUBE_FARE);
        tube = new Tube();
        tube.initialDebit(card);
        zoneMap.replace(Constants.SOURCE,"1");
        zoneMap.replace(Constants.DESTINATION,"");
        BigDecimal actual = tube.chargedFare(card,zoneMap);
        assertEquals(expected,actual);
    }

    @Test
    public void tubeGetCardBalanceWithIncludeZoneOneTest(){
        BigDecimal expected = initialAmount.subtract(Constants.TWO_ZONES_INCLUDING_ZONE_ONE_FARE);
        tube = new Tube();
        tube.initialDebit(card);
        zoneMap.replace(Constants.SOURCE,"1");
        zoneMap.replace(Constants.DESTINATION,"2");
        BigDecimal actual = tube.chargedFare(card,zoneMap);
        assertEquals(expected.intValue(),actual.intValue());
    }

    @Test
    public void tubeGetCardBalanceWithOutSideZoneONeTest(){
        BigDecimal expected = initialAmount.subtract(Constants.ANY_ZONE_OUTSIDE_ZONE_ONE_FARE);
        tube = new Tube();
        tube.initialDebit(card);
        zoneMap.replace(Constants.SOURCE,"2");
        zoneMap.replace(Constants.DESTINATION,"2");
        BigDecimal actual = tube.chargedFare(card,zoneMap);
        assertEquals(expected.intValue(),actual.intValue());
    }

    @Test
    public void tubeGetCardBalanceWithExcludeZoneONeTest(){
        BigDecimal expected = initialAmount.subtract(Constants.TWO_ZONES_EXCLUDING_ZONE_ONE_FARE);
        tube = new Tube();
        tube.initialDebit(card);
        zoneMap.replace(Constants.SOURCE,"2");
        zoneMap.replace(Constants.DESTINATION,"3");
        BigDecimal actual = tube.chargedFare(card,zoneMap);
        assertEquals(expected.floatValue(),actual.floatValue(),0f);
    }

    @Test
    public void tubeGetCardBalanceWithinZoneONeTest(){
        BigDecimal expected = initialAmount.subtract(Constants.ZONE_ONE_FARE);
        tube = new Tube();
        tube.initialDebit(card);
        zoneMap.replace(Constants.SOURCE,"1");
        zoneMap.replace(Constants.DESTINATION,"1");
        BigDecimal actual = tube.chargedFare(card,zoneMap);
        assertEquals(expected.floatValue(),actual.floatValue(),0f);
    }

    @Test
    public void tubeGetCardBalanceWithinMoreThanTwoZoneTest(){
        BigDecimal expected = initialAmount.subtract(Constants.MORE_THAN_TWO_ZONES_FARE);
        tube = new Tube();
        tube.initialDebit(card);
        zoneMap.replace(Constants.SOURCE,"1");
        zoneMap.replace(Constants.DESTINATION,"3");
        BigDecimal actual = tube.chargedFare(card,zoneMap);
        assertEquals(expected.floatValue(),actual.floatValue(),0f);
    }


}
