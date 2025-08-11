package com.booleanuk;

import java.util.HashMap;
import java.util.Map;

public class Building {

    // Window
    // Roof
    // Walls
    private Door door;

    public Building(Door door){
        this.door = door;
    }

    public Door getDoor() {
        return door;
    }

    public void setDoor(Door door) {
        this.door = door;
    }



}
