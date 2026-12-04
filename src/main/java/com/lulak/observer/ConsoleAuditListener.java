package com.lulak.observer;

public class ConsoleAuditListener implements CarEventListener{

    @Override
    public void onEvent(String eventType, String message){
        System.out.println("[AUDIT | " + eventType + "] " + message);
    }
}
