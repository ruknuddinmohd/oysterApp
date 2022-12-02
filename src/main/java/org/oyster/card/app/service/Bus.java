package org.oyster.card.app.service;

import org.oyster.card.app.utils.Constants;

import java.math.BigDecimal;
import java.util.Map;
import java.util.logging.Logger;

public class Bus implements Transport {

    private static final Logger LOGGER = Logger.getLogger(Bus.class.getName());
    public Bus(){

    }

    @Override
    public void validate(Card card) {
        LOGGER.info("Bus :: validate() start from here");
        card.validate(Constants.BUS_FARE);
    }

    @Override
    public void initialDebit(Card card) {
        LOGGER.info("Bus :: initialDebit() start from here");
        card.debit(Constants.BUS_FARE);
    }

    @Override
    public BigDecimal chargedFare(Card card, Map<String,String> zoneMap) {
        LOGGER.info("Bus :: calculateFare() start from here");
        return card.getBalance();
    }
}
