package org.oyster.card.app.service;

public class TransportFactory {

    private TransportFactory(){}

    public static Transport getInstance(String type){
        if(type == null){
            return null;
        }
        if(type.equalsIgnoreCase("Tube")){
            return new Tube();

        } else if(type.equalsIgnoreCase("Bus")){
            return new Bus();
        }

        return null;
    }
}
