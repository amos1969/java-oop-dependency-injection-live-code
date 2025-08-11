package com.booleanuk;

public class Main {
    public static void main(String[] args) {
        Door trapDoor = new TrapDoor();
        NormalDoor blackNormalDoor = new NormalDoor("Black", "Steel");
        Building shed = new Building(blackNormalDoor);
        Building dungeonRoom = new Building(trapDoor);

        System.out.println("===============");
        System.out.println("Enter the shed.");
        if (shed.getDoor().isLocked()) {
            System.out.println("You reach out and rattle the handle on the shed door but it is locked.");
        } else {
            System.out.println("You turn the handle and the door swings open.");
        }

        System.out.println("===============");
        System.out.println("Enter the dungeon.");
        if (dungeonRoom.getDoor().isLocked()) {
            System.out.println("You reach out and pull on the trap door but it is locked.");
        } else {
            System.out.println("You lift the trap door and gaze down into the dungeon room. This way lies adventure...");
        }
    }
}
