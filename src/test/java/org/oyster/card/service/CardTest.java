package org.oyster.card.service;

import org.junit.Before;
import org.junit.Test;
import org.oyster.card.app.exception.FareException;
import org.oyster.card.app.service.Card;

import java.math.BigDecimal;

import static org.junit.Assert.assertEquals;

public class CardTest {

    private Card card;
    private BigDecimal initalAmont;
    BigDecimal creditAmount;
    BigDecimal fareAmount;
    BigDecimal debitAmount;

    @Before
    public void before(){
        card = new Card();
        this.initalAmont = BigDecimal.ZERO;
        this.creditAmount = new BigDecimal(30);
        this.fareAmount = new BigDecimal(50);
        this.debitAmount = new BigDecimal(10);
    }

    @Test
    public void initialBalanceTest(){
        Card card = new Card();
        assertEquals(initalAmont, card.getBalance());
    }

    @Test
    public void creditToCardTest(){
        card.credit(creditAmount);
        assertEquals(creditAmount, card.getBalance());
    }

    @Test
    public void debitFromCardTest(){
        BigDecimal expectedAmount = new BigDecimal(20);
        card.credit(creditAmount);
        card.debit(debitAmount);
        assertEquals(expectedAmount, card.getBalance());
    }

    @Test(expected = FareException.class)
    public void validateFareExceptionTest() {
        card.credit(creditAmount);
        card.validate(fareAmount);
    }

    @Test(expected = FareException.class)
    public void largeAmount_DebitFromCardTest(){
        card.credit(creditAmount);
        card.debit(fareAmount);
    }
}
