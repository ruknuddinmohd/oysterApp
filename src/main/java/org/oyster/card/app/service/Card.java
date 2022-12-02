package org.oyster.card.app.service;

import org.oyster.card.app.exception.FareException;

import java.math.BigDecimal;
import java.util.logging.Logger;

public class Card {

    private static final Logger LOGGER = Logger.getLogger(Card.class.getName());

    private BigDecimal balance;

    public Card() {
        this.balance = BigDecimal.ZERO;
    }

    public void credit(BigDecimal amount) {

        LOGGER.info("Card :: credit() start from here");

        balance = balance.add(amount);
    }

    public void debit(BigDecimal fareAmount) {

        LOGGER.info("Card :: debit() start from here");

        validate(fareAmount);

        this.balance = this.balance.subtract(fareAmount);

    }

    public void validate(BigDecimal fareAmount) throws FareException {

        LOGGER.info("Card :: validate() start from here");

        if (balance.compareTo(fareAmount) < 0)
            throw new FareException("Insufficient balance");
    }

    public BigDecimal getBalance() {

        LOGGER.info("Card :: getBalance() start from here");

        return balance;
    }

}