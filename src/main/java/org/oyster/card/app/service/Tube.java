package org.oyster.card.app.service;

import org.oyster.card.app.utils.Constants;

import java.math.BigDecimal;
import java.util.Map;
import java.util.logging.Logger;

public class Tube implements Transport {

    private static final Logger LOGGER = Logger.getLogger(Tube.class.getName());

    private OysterService service = new OysterService();

    public Tube(){}

    @Override
    public void validate(Card card) {

        LOGGER.info("Tube :: validate() starts from here");
        card.validate(Constants.MAX_TUBE_FARE);
    }

    @Override
    public void initialDebit(Card card) {
        LOGGER.info("Tube :: initialDebit() starts from here");
        card.debit(Constants.MAX_TUBE_FARE);
    }

    @Override
    public BigDecimal chargedFare(Card card, Map<String,String> zoneMap) {

        LOGGER.info("Tube :: chargedFare() starts from here");

        String sourceZoneId = zoneMap.get(Constants.SOURCE);
        String destinationZoneId = zoneMap.get(Constants.DESTINATION);

        if(destinationZoneId.isEmpty()) {
            return getChargeCard(card,Constants.MAX_TUBE_FARE);
        }

       BigDecimal fare = getFareByZone(sourceZoneId, destinationZoneId);

        return getChargeCard(card,fare);
    }

    private BigDecimal getFareByZone(String sourceZoneId, String destinationZoneId) {
            BigDecimal fare = null;

            BigDecimal withInZoneOne = service.isWithInZoneOne(sourceZoneId, destinationZoneId);
            if(null != withInZoneOne) {
                fare = withInZoneOne;
            } if (null == fare) {
                fare = service.isAnyZonesOutsideZoneOne(sourceZoneId, destinationZoneId);
            } if(null == fare ) {
                fare = service.isTwoZonesIncludingZoneOne(sourceZoneId, destinationZoneId);
            } if (null == fare){
                fare = service.isTwoZonesExcludingZoneOne(sourceZoneId, destinationZoneId);
            } if (null == fare){
                fare = service.isMoreThanTwoZones(sourceZoneId, destinationZoneId);
            }

        return fare;
    }

    private BigDecimal getChargeCard(Card card,BigDecimal fare){
        LOGGER.info("Tube :: getChargeCard() starts from here");
        BigDecimal orginalFare = null;

        orginalFare =  Constants.MAX_TUBE_FARE.subtract(fare);
        card.credit(orginalFare);

        return card.getBalance();
    }
}
