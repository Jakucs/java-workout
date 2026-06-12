package com.codecool;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class Workout {
    private LocalDate date;
    private int minutes;
    private Set<Equipment> equipments;

    public Workout(LocalDate date, int minutes, Set<Equipment> equipments){
        this.date=date;
        this.minutes=minutes;
        this.equipments = new HashSet<>(equipments);
    }

    public Workout(LocalDate date){
        this.date=date;
        this.equipments = new HashSet<>();
    }

    public LocalDate getDate(){
        return this.date;
    }

    public int getMinutes(){
        return this.minutes;
    }

    public Set<Equipment> getEquipments(){
        return this.equipments;
    }

    public void setMinutes(int minutes){
        this.minutes = minutes;
    }

    public void addEquipment(Equipment equipment){
        this.equipments.add(equipment);
    }
}
