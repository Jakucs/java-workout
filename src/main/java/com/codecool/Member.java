package com.codecool;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Member {
    private String name;
    private Membership membership;
    private List<Workout> workouts;

    public Member(String name){
        this.name = name;
        this.workouts = new ArrayList<>();
    }

    public Member(String name, Membership membership){
        this.name = name;
        this.membership = membership;
        this.workouts = new ArrayList<>();
    }

    public Member(String name, Membership membership, List<Workout> workouts){
        this.name = name;
        this.membership = membership;
        this.workouts = new ArrayList<>(workouts);
    }

    public String getName(){
        return this.name;
    }

    public Membership getMemberShip(){
        return this.membership;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setMembership(Membership membership){
        this.membership = membership;
    }

    public void addWorkout(Workout workout){
            this.workouts.add(workout);
    }

    public List<Workout> getMemberWorkouts(){
        return Collections.unmodifiableList(this.workouts);
    }

    public int getTotalWorkoutTime(){
        int minutes = 0;
        for(Workout wo: workouts){
            minutes += wo.getMinutes();
        }
        return minutes;
    }

    public boolean checkEquipmentUsed(Equipment equipment){
            for(Workout wo: workouts){
                if(wo.getEquipments().contains(equipment)){
                    return true;
                }
            }
            return false;

    }


}
