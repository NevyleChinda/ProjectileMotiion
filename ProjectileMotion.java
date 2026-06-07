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

        // Iputs and Validtion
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
        // processing

        // total time of fligth
        // to gt the total time of flight i need the vertical velocity component which is the sine of the initial velocity
        // converting the angle to rad first
        double radians = Math.toRadians(initialAngle);

        // calculating time of flight using the formula
        double timeOfFlight = ( 2 * initialVelocity * Math.sin(radians)) / GRAVITATION_CONSTANT;
        
        


    }

}