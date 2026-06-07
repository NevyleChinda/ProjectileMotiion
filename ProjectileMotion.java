// Author:   Nevyle Chinda
// Date:     June 7, 2026
// Program Name: ProjectileMotion
// Description: Determines the coordinates of a projectile from given user input

public class ProjectileMotion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Declarations
        double initialVelocity;
        double initialAngle;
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
            System.out.print("Enter the angle of projection");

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

    }

}