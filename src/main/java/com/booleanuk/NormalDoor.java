package com.booleanuk;

public class NormalDoor implements Door, Decorated {
    private String colour;
    private String material;
    private boolean locked;

    public NormalDoor(String colour, String material) {
        this.colour = colour;
        this.material = material;
        this.locked = true;
    }

    public boolean isLocked() {
        return locked;
    }

    public boolean isPainted() {
        return true;
    }

    public void setLocked(boolean locked) {
        this.locked = locked;
    }

    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }
}
