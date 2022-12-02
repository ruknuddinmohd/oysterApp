package org.oyster.card.service;

import org.junit.Before;
import org.junit.Test;
import org.oyster.card.app.exception.FareException;
import org.oyster.card.app.service.Bus;
import org.oyster.card.app.service.Card;
import org.oyster.card.app.utils.Constants;

import java.math.BigDecimal;

import static org.junit.Assert.assertEquals;

public class BusTest {

    private Card card = null;
    private Bus bus = null;

    private BigDecimal initialAmount = null;

    private BigDecimal expectedValue =null;

    @Before
    public void before() {
        this.initialAmount = new BigDecimal(30);
        this.expectedValue=initialAmount.subtract(Constants.BUS_FARE);
        this.card = new Card();
        card.credit(initialAmount);
    }

    @Test(expected = FareException.class)
    public void carValidationWithoutAmountTest(){
        card.debit(initialAmount);
        bus = new Bus();
        bus.validate(card);
    }

    @Test
    public void carValidationWithMaxFareTest(){
        bus = new Bus();
        bus.validate(card);
    }

    @Test
    public void initialDebitTest(){
        bus = new Bus();
        bus.initialDebit(card);
        assertEquals(expectedValue,card.getBalance());
    }

    @Test
    public void chargedFareTest(){
        bus = new Bus();
        bus.initialDebit(card);
        BigDecimal result = bus.chargedFare(card,null);
        assertEquals(expectedValue,result);
    }
}
