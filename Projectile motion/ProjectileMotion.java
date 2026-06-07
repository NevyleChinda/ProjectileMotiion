// Author:   Nevyle Chinda
// Date:     June 7, 2026
// Program Name: ProjectileMotion
// Description: Determines the coordinates of a projectile from given user input

import java.util.Scanner;

public class ProjectileMotion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Declarations
        double initialVelocity = 0;
        double initialAngle = 0;
        final double GRAVITATION_CONSTANT = 9.81;
        double height = 0;
        double distance = 0;

        // ---INPUTS AND VALIDATION---
        boolean isValid = false;
        // velocity

        while (!isValid) {
            System.out.print("Enter the initial velocity of projection:");

            if (input.hasNextDouble()) {
                initialVelocity = input.nextDouble();
                if (initialVelocity > 0) {
                    isValid = true;
                } else {
                    System.out.println("Error: Please enter a postive number:");
                    
                } 
                }else {
                    
                    System.out.println("Enter a valid velocity...");
                    input.next();
            }
        }
        isValid = false;
        // angle

        while (!isValid) {
            System.out.print("Enter the angle of projection:");

            if (input.hasNextDouble()) {
                initialAngle = input.nextDouble();
                if (initialAngle > 0) {
                    isValid = true;
                } else {
                    System.out.println("Error: Please enter a postive number:");
                    
                } 
                }else {
                    
                    System.out.println("Enter a valid angle...");
                    input.next();
            }
        }
        // --- PROCESSING ---

        // total time of flight signifies the projectile has already hit the ground
        // to get the total time of flight i need the vertical velocity component which is the sine of the initial velocity
        // converting the angle to rad first
        double radians = Math.toRadians(initialAngle);

        // calculating time of flight using the formula
        double timeOfFlight = ( 2 * initialVelocity * Math.sin(radians)) / GRAVITATION_CONSTANT;
        
        // calculating distance and height
        for (double time = 0; time < timeOfFlight; time++) {
            // distance
             distance = (initialVelocity * Math.cos(radians)) * time;
            // height
            height = (initialVelocity * Math.sin(radians)) * time - 0.5*GRAVITATION_CONSTANT*time*time;

            System.out.println("At time " + time + "s the projectile is " + distance + "m away from the ground " );
            System.out.println("and " + height + "m off the ground. ");

        }

        // --- OUTPUT ---

        System.out.println("The projectile travelled a total distance of " + distance + "m");

        System.out.println("Program ended...");
        


    }

}