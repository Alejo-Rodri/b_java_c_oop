package com.training.primitives;

public class ProfileGenerator {
    public static void main(String[] args) {
        // declaramos variables
        String dinoName = "Rexy";
        int dinoAge = 7; // en anhos
        String species = "T-Rex";
        String diet = "Carnivore";
        double weight = 8000; // en kilogramos

        // imprimimos
        System.out.println("Meet " + dinoName + ", a " + dinoAge + "-year-old " + species +
                ". As a " + diet + ", it has a robust weight of " + weight + " kilograms.");
    }
}
