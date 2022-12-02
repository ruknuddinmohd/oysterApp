package org.oyster.card.app.service;

import org.oyster.card.app.exception.FareException;
import org.oyster.card.app.exception.JourneyException;
import org.oyster.card.app.utils.JourneyValidation;

import java.math.BigDecimal;
import java.util.logging.Logger;

public class Journey {
    private static final Logger LOGGER = Logger.getLogger(Journey.class.getName());

    private String source;
    private String destination;
    private Card card;
    private Transport type;

    private Journey(JourneyBuilder builder){
        this.source = builder.source;
        this.destination = builder.destination;
        this.card = builder.card;
        this.type = builder.type;
    }

    public static class JourneyBuilder{

        private String source;
        private String destination;
        private Card card;
        private Transport type;

        public JourneyBuilder(){

        }

        public Journey build(){
            Journey journey = new Journey(this);
            validateStation(journey);
            validateCard(journey);
            return journey;
        }

        private void validateCard(Journey journey){
            LOGGER.info("Journey :: validateCard() starts from here");
            if(null == journey.getCard()) {
                throw new FareException("Invalid Card");
            }else if(journey.getCard().getBalance().compareTo(new BigDecimal(0)) <= 0){
                throw new FareException("Insufficient balance");
            }
        }


        private void validateStation(Journey journey){
            LOGGER.info("Journey :: validateStation() starts from here");
            JourneyValidation validation = new JourneyValidation();

                if(null == journey.getSource() || journey.getSource().trim().isEmpty()
                        || null == validation.validateStationName(journey.getSource()))
                    throw new JourneyException("Invalid Source");

                if(null != journey.getDestination() && !journey.getDestination().trim().isEmpty() &&
                        null == validation.validateStationName(journey.getDestination()))
                    throw new JourneyException("Invalid Destination");

                if(null == journey.getType())
                    throw new JourneyException("Invalid Transport type");
        }

        public JourneyBuilder source(String source){
            this.source = source;
            return this;
        }

        public JourneyBuilder destination(String destination){
            this.destination = destination;
            return this;
        }

        public JourneyBuilder card(Card card){
            this.card = card;
            return this;
        }

        public JourneyBuilder type(Transport type){
            this.type = type;
            return this;
        }

    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public Card getCard() {
        return card;
    }

    public void setCard(Card card) {
        this.card = card;
    }

    public Transport getType() {
        return type;
    }

    public void setType(Transport type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "Journey{" +
                "source='" + source + '\'' +
                ", destination='" + destination + '\'' +
                ", card=" + card  + '\'' +
                '}';
    }
}
