package org.oyster.card.app.service;

import java.math.BigDecimal;
import java.util.Map;

public interface Transport {


    public void validate(Card card);

    public void initialDebit(Card card);

    public BigDecimal chargedFare(Card card,Map<String,String> zoneMap);
}
