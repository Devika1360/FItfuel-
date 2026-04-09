package com.example.sl_iiproject_app;

public class Workout {
    private String exercise;
    private int sets;
    private int reps;
    private double weight;

    public Workout(String exercise, int sets, int reps, double weight) {
        this.exercise = exercise;
        this.sets = sets;
        this.reps = reps;
        this.weight = weight;
    }

    public String getExercise() { return exercise; }
    public int getSets() { return sets; }
    public int getReps() { return reps; }
    public double getWeight() { return weight; }
}