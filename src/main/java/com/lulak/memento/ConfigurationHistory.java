package com.lulak.memento;

import java.util.ArrayDeque;
import java.util.Deque;

public class ConfigurationHistory {
    private final Deque<ConfigurationMemento> history = new ArrayDeque<>();

    public void save(ConfigurationMemento memento){
        if(memento == null){
            throw new IllegalArgumentException("Memento nesmí být null.");
        }
        history.push(memento);
    }

    public boolean canUndo(){
        return !history.isEmpty();
    }

    public ConfigurationMemento undo(){
        if(history.isEmpty()){
            throw new IllegalStateException("Není k dispozici žádný předchozí stav pro návrat zpět.");
        }
        return history.pop();
    }

    public ConfigurationMemento undoToBeginning(){
        if(history.isEmpty()){
            throw new IllegalStateException("Není k dispozici žádný předchozí stav pro návrat zpět.");
        }
        ConfigurationMemento oldest = history.peekLast();
        history.clear();
        return oldest;
    }
}
