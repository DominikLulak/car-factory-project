package com.lulak.observer;

import java.util.ArrayList;
import java.util.List;

public class CarEventPublisher {
    private final List<CarEventListener> listeners = new ArrayList<>();

    public void subscribe(CarEventListener listener){
        if(listener == null){
            throw new IllegalArgumentException("Posluchač nesmí být null.");
        }
        if(!listeners.contains(listener)){
            listeners.add(listener);
        }
    }

    public void unsubscribe(CarEventListener listener){
        listeners.remove(listener);
    }

    public void notifyListeners(String eventType, String message){
        for(CarEventListener listener : List.copyOf(listeners)){
            listener.onEvent(eventType, message);
        }
    }
}
