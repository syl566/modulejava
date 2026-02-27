package com;

import java.util.Scanner;

public class Demenagement {
    static void main(String[] args) {
        int numberOfBoxe;
        int capacityTruck;
        int numberOfTrip;
        Scanner clavier = new Scanner(System.in);
        System.out.print("nombre total de cartons :");
        numberOfBoxe= clavier.nextInt();
        clavier.nextLine();

        System.out.print("contenance du camion :");
        capacityTruck = Integer.parseInt(clavier.nextLine());

        System.out.print("nombre de voyages :");
        numberOfTrip = Integer.parseInt(clavier.nextLine());

        while (numberOfBoxe > 0) {
            numberOfTrip++;

            int loadedBoxe = Math.min(numberOfBoxe, capacityTruck);
            numberOfBoxe-= loadedBoxe;
            System.out.println("un voyage : " +numberOfTrip + " cartons "+ loadedBoxe );

            // fermer le scanner
            clavier.close();
        }
    }
}


