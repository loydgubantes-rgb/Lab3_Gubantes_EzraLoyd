/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/** 
 *
 * @author Ezra Loyd P. Gubantes
 */

import java.util.Scanner;
import static java.lang.Math.*; // import math stuff so we don't type Math. everywhere

public class TrigonometryLab {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        
        // Loop variable to keep the menu running
        boolean run = true;
        
        while (run) {
            // Main menu using a switch statement
            System.out.println(" === LAB ACTIVITY 3 MENU === ");
            System.out.println("1. Problem 1");
            System.out.println("2. Problem 2");
            System.out.println("3. Problem 3");
            System.out.println("4. Problem 4");
            System.out.println("5. Exit");
            System.out.print("Choose problem (1-5): ");
            int menuChoice = s.nextInt();
            System.out.println("--------------------");
            
            switch (menuChoice) {
                
                //Problem 1: Trigonometric Function Calculator
                case 1:
                    System.out.print("Enter angle in degrees: ");
                    double deg = s.nextDouble();
                    
                    System.out.println("1: Sine 2: Cosine 3: Tangent 4: All Three");
                    System.out.print("Choose (1-4): ");
                    int choice = s.nextInt();
                    
                    //convert degrees to radians because java requires it
                    double rad = toRadians(deg);
                    
                    //fix full spins so it stays under 360
                    double check = deg % 360;
                    if (check < 0) {
                        check += 360;
                    }
                    
                    //checks if angle is within 1 degree of 90 or 270 where tan breaks
                    boolean badTan = (check >= 89 && check <= 91) || (check >= 269 && check <= 271);
                    System.out.println("--------------------");
                    
                    //Inner switch for printing the choice
                    switch (choice) {
                        case 1:
                            System.out.println("Sine: " + sin(rad));
                            break;
                        case 2:
                            System.out.println("Cosine: " + cos(rad));
                            break;
                        case 3:
                            if (badTan) {
                                System.out.println("Warning: Tangent is undefined at this angle!");
                            } else {
                                System.out.println("Tangent: " + tan(rad));
                            }
                            break;
                        case 4:
                            System.out.println("Sine: " + sin(rad));
                            System.out.println("Cosine: " + cos(rad));
                            if (badTan) {
                                System.out.println("Tangent: Undefined/Dangerous range!");
                            } else {
                                System.out.println("Tangent: " + tan(rad));
                            }
                            break;
                        default:
                            System.out.println("Invalid choice.");
                            break;
                    }
                    
                    //Critical Thinking Questions:
                    //1. Why do we need to convert angles from degrees to radians?
                    //Java's standard trigonometric methods are programmed to only process radian inputs; passing raw degree values yields incorrect mathematical computations.       
                    //2. What makes tangent undefined at certain angles?
                    //Tangent represents the ratio of sine over cosine. At 90 and 270 degrees, cosine reaches zero, causing an invalid division-by-zero operation.
                    //3. How could you modify this program to also calculate reciprocal functions (cosecant, secant, cotangent)?
                    //Calculate the primary functions first, then divide 1.0 by that result. For example, secant is simply 1.0 / cosine.
                    
                    
                    
                    //end of problem 1//
                    break;
                
                //Problem 2: Angle Quadrant Detector
                case 2:
                    System.out.print("Enter angle: ");
                    double a = s.nextDouble(); 

                    //normalize angle to standard 0 to 360 scale
                    a = a % 360;
                    if (a < 0) {
                        a += 360;
                    }

                    System.out.println("Normalized: " + a);
                    System.out.println("---");
                    
                    double t = 0.0001; // small error room for decimals on axis lines
                    
                    //check if it hits straight on an axis line first    
                    if (abs(a - 0) < t || abs(a - 360) < t) {
                        System.out.println("On positive x axis sin: 0 cos: + tan: 0");
                    } else if (abs(a - 90) < t) {
                        System.out.println("On positive y axis sin: + cos: 0 tan: undefined");
                    } else if (abs(a - 180) < t) {
                        System.out.println("On negative x axis sin: 0 cos: - tan: 0");
                    } else if (abs(a - 270) < t) {
                        System.out.println("On negative y axis sin: - cos: 0 tan: undefined");
                    } 
                    // check which quadrant block it falls into
                    else if (a > 0 && a < 90) {
                        System.out.println("Quad 1 sin is + cos is + tan is +");
                    } else if (a > 90 && a < 180) {
                        System.out.println("Quad 2 sin is + cos is - tan is -");
                    } else if (a > 180 && a < 270) {
                        System.out.println("Quad 3 sin is - cos is - tan is +");
                    } else if (a > 270 && a < 360) {
                        System.out.println("Quad 4 sin is - cos is + tan is -");
                    }
                    
                    //Critical Thinking Questions:
                    //1. Why is it important to normalize angles before determining their quadrant?
                    //Negative inputs or inputs over 360 degrees must wrap into a standard 0 to 360 range for range checks to work.
                    //2. How does the sign of trigonometric functions change across different quadrants?
                    //Signs follow coordinate grid axes; sine tracks the vertical y-axis direction while cosine tracks the horizontal x-axis direction.
                    // 3. What special considerations are needed for angles exactly on the axes?
                    //Boundary angles sit between quadrants and require exact equality checks, especially to flag tangent as undefined at 90 and 270 degrees.
                    
                    
                    
                    //end of problem 2//
                    break;
               
                    
                    
                //Problem 3: Right Triangle Solver
                case 3:
                    System.out.println("1: Know 2 sides (Opposite and Adjacent)");
                    System.out.println("2: Know 1 side and 1 angle (Opposite and Angle)");
                    System.out.print("Pick what you have (1-2): ");
                    int type = s.nextInt();
                    
                    double s1 = 0, s2 = 0, s3 = 0;
                    double ang1 = 0, ang2 = 0;
                    double area = 0;

                    if (type == 1) {
                        System.out.print("Enter Side A (Opposite): ");
                        s1 = s.nextDouble();
                        System.out.print("Enter Side B (Adjacent): ");
                        s2 = s.nextDouble();

                        //makes sure inputs aren't negative or zero
                        if (s1 <= 0 || s2 <= 0) {
                            System.out.println("Error: Sides have to be positive numbers!");
                            break; 
                        }

                        //pythagorean math for hypotenuse
                        s3 = sqrt((s1 * s1) + (s2 * s2));
                        ang1 = toDegrees(atan2(s1, s2));
                        ang2 = 90.0 - ang1;
                        area = 0.5 * s1 * s2;
                    } 
                    else if (type == 2) {
                        System.out.print("Enter Side A (Opposite): ");
                        s1 = s.nextDouble();
                        System.out.print("Enter Angle A in degrees: ");
                        ang1 = s.nextDouble();

                        //checks if inputs make geometric sense
                        if (s1 <= 0 || ang1 <= 0 || ang1 >= 90) {
                            System.out.println("Error: Angle has to be less than 90 and sides must be positive.");
                            break; 
                        }

                        double rads = toRadians(ang1);
                        s3 = s1 / sin(rads);
                        s2 = s3 * cos(rads);
                        ang2 = 90.0 - ang1;
                        area = 0.5 * s1 * s2;
                    } 
                    else {
                        System.out.println("Invalid choice.");
                        break;
                    }

                    System.out.println("--------------------");
                    System.out.println("Side A: " + s1 + " | Side B: " + s2 + " | Side C: " + s3);
                    System.out.println("Angle A: " + ang1 + " | Angle B: " + ang2 + " | Angle C: 90.0");
                    System.out.println("Total Area: " + area);
                    
                    //Critical Thinking Questions: 
                    //1. Why must we validate that angles in a right triangle are less than 90°?
                    //Interior angles total 180°. Since the right angle takes 90°, any single remaining angle must be under 90° to leave room for the third corner.
                    //2. How does your program handle the different cases of known values?
                    //An initial menu choice splits the logic; one path calculates missing parts from two sides via square roots, while the other uses basic sine and cosine ratios.
                    //3. What would happen if a user entered values that don't form a valid right triangle?
                    //Input checks catch impossible values early, print a quick error message, and trigger a break statement to stop calculations before errors crash it.
                    
                    
                    //end of problem 3//
                    break;                 
                    
                    
                    
                    
                    
                // Problem 4: Trigonometric Identity Verifier
                case 4:
                    System.out.print("Enter angle in degrees: ");
                    double d4 = s.nextDouble();
                    
                    double r4 = toRadians(d4);
                    
                    double sVal = sin(r4);
                    double cVal = cos(r4);
                    double tVal = tan(r4);
                    double secVal = 1.0 / cVal; 
                    
                    double tol = 0.0001; // room for small decimal errors
                    System.out.println("----------------------------------------");
                   
                    // identity 1 check    
                    double left1 = (sVal * sVal) + (cVal * cVal);
                    double diff1 = abs(left1 - 1.0);

                    System.out.println("Identity 1 (sin^2 + cos^2 = 1):");
                    if (diff1 <= tol) {
                        System.out.println("Result: True");
                    } else {
                        System.out.println("Result: False | Diff: " + diff1);
                    }

                    // identity 2 check
                    System.out.println("Identity 2 (1 + tan^2 = sec^2):");
                    double chk4 = d4 % 360;
                    if (chk4 < 0) {
                        chk4 += 360;
                    }
                    
                    if (abs(chk4 - 90) <= 1 || abs(chk4 - 270) <= 1) {
                        System.out.println("Result: Undefined at this angle range!");
                    } else {
                        double left2 = 1.0 + (tVal * tVal);
                        double right2 = secVal * secVal;
                        double diff2 = abs(left2 - right2);
                        if (diff2 <= tol) {
                            System.out.println("Result: True");
                        } else {
                            System.out.println("Result: False | Diff: " + diff2);
                        }
                    }

                    // identity 3 check
                    double left3 = sin(2.0 * r4);
                    double right3 = 2.0 * sVal * cVal;
                    double diff3 = abs(left3 - right3);
                    
                    System.out.println("Identity 3 (sin(2θ) = 2sinθcosθ):");
                    if (diff3 <= tol) {
                        System.out.println("Result: True");
                    } else {
                        System.out.println("Result: False | Diff: " + diff3);
                    }
                    
                    // Critical Thinking Questions:
                    //1. Why do we need a tolerance when comparing floating-point values?
                    //Fractional values use binary floating-point representation (IEEE 754), which cannot perfectly capture infinite decimals, generating tiny rounding discrepancies.
                    //2. Which identity might be most susceptible to floating-point precision issues and why?
                    //The second formula (1 + tan²θ = sec²θ). Tangent and secant values approach infinity near 90° and 270°, compounding tiny rounding errors.
                    //3. How could you extend this program to verify more complex identities?
                    //Evaluate the left and right math sides independently using standalone variables, subtract them, and test if the discrepancy stays below the tolerance cap.
                    
                    
                    
                    //end of problem 4//
                    break;

            }
        }
    }
}