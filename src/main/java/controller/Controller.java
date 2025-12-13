package controller;

import model.enums.Command;
import model.Game;

public abstract class Controller<T> {
    private T model;

    public Controller(T model){
        this.model = model;
    }

    public T getModel(){
        return model;
    }

    public abstract void update(Game game, Command command);
}
