package org.oyster.card.service;

import org.junit.Before;
import org.junit.Test;
import org.oyster.card.app.exception.FareException;
import org.oyster.card.app.exception.JourneyException;
import org.oyster.card.app.service.Bus;
import org.oyster.card.app.service.Card;
import org.oyster.card.app.service.Journey;

import java.math.BigDecimal;

import static org.junit.Assert.assertNotNull;

public class JourneyTest {

    private String dummyStation = null;
    private String validStation = null;
    private Bus bus = null;
    private Card card = null;


    @Before
    public void before() {
        this.dummyStation = "Test";
        this.validStation = "Holborn";
        this.bus = new Bus();
        this.card = new Card();

    }

    @Test(expected = JourneyException.class)
    public void buildJourneyObjectWithoutParamsTest(){
        Journey journey = new Journey.JourneyBuilder().build();
    }

    @Test(expected = JourneyException.class)
    public void buildJourneyObjectWithoutSourceTest(){
        Journey journey = new Journey.JourneyBuilder()
                .source(null)
                .build();
    }

    @Test(expected = JourneyException.class)
    public void buildJourneyObjectWithouDestinationTest(){
        Journey journey = new Journey.JourneyBuilder()
                .destination(null)
                .build();
    }

    @Test(expected = JourneyException.class)
    public void buildJourneyObjectDummySourceTest(){
        Journey journey = new Journey.JourneyBuilder()
                .source(dummyStation)
                .build();
    }

    @Test(expected = JourneyException.class)
    public void buildJourneyObjectDummyDestinationTest(){
        Journey journey = new Journey.JourneyBuilder()
                .destination(dummyStation)
                .build();
    }

    @Test(expected = FareException.class)
    public void buildJourneyObjectNullCardTest(){
        Journey journey = new Journey.JourneyBuilder()
                .source(validStation)
                .destination(validStation)
                .type(bus)
                .card(null)
                .build();
    }

    @Test(expected = FareException.class)
    public void buildJourneyObjectZeroBalanceCardTest(){
        Journey journey = new Journey.JourneyBuilder()
                .source(validStation)
                .destination(validStation)
                .type(bus)
                .card(card)
                .build();
    }

    @Test(expected = JourneyException.class)
    public void buildJourneyObjectNullTypeTest(){
        Journey journey = new Journey.JourneyBuilder()
                .source(validStation)
                .destination(validStation)
                .type(null)
                .build();
    }

    @Test
    public void buildJourneyObjectTest(){
        card.credit(new BigDecimal(10));
        Journey journey = new Journey.JourneyBuilder()
                .source(validStation)
                .destination(validStation)
                .type(bus)
                .card(card)
                .build();
        assertNotNull(journey);
    }


}
