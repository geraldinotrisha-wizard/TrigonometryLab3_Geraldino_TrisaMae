/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.trigonometrylab3_geraldino_trisamae;

/**
 *
 * @author hp
 */
import java.util.Scanner;
public class TrigonometryLab3_Geraldino_TrisaMae {

    public static void main(String[] args) {
       
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Problem 1");
            System.out.print("Enter angle in degrees: ");
            double degrees = input.nextDouble();
            System.out.println("Choose a function:");
            System.out.println("1: Sine");
            System.out.println("2: Cosine");
            System.out.println("3: Tangent");
            System.out.println("4: All three");
            int choice = input.nextInt();
            double radians = Math.toRadians(degrees);
            switch (choice) {
                case 1:
                    double sine = Math.sin(radians);
                    System.out.println("Sine(" + degrees + "°) = " + sine);
                    break;
                case 2:
                    double cosine = Math.cos(radians);
                    System.out.println("Cosine(" + degrees + "°) = " + cosine);
                    break;
                case 3:
                    if (Math.abs(degrees % 180 - 90) <= 1) {
                        System.out.println("Warning: Tangent is undefined near " + degrees + "°");
                    } else {
                        double tangent = Math.tan(radians);
                        System.out.println("Tangent(" + degrees + "°) = " + tangent);
                    }
                    break;
                case 4:
                    double sine4 = Math.sin(radians);
                    double cosine4 = Math.cos(radians);
                    if (Math.abs(degrees % 180 - 90) <= 1) {
                        System.out.println("Warning: Tangent is undefined near " + degrees + "°");
                        System.out.println("Sine(" + degrees + "°) = " + sine4);
                        System.out.println("Cosine(" + degrees + "°) = " + cosine4);
                    } else {
                        double tangent = Math.tan(radians);
                        System.out.println("Sine(" + degrees + "°) = " + sine4);
                        System.out.println("Cosine(" + degrees + "°) = " + cosine4);
                        System.out.println("Tangent(" + degrees + "°) = " + tangent);
                    }
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1 to 4.");
                    break;
            }   //======================================================================
            System.out.println();
            System.out.println("Problem 2");
            System.out.print("Enter an angle in degrees: ");
            double angle = input.nextDouble();
            angle = angle % 360;
            if (angle < 0) {
                angle += 360;
            }
            if (angle == 0 || angle == 180 || angle == 360) {
                System.out.println("Angle lies on the X-axis.");
                System.out.println("Sine: 0");
                System.out.println("Cosine: " + (angle == 180 ? "-1" : "1"));
                System.out.println("Tangent: 0");
            } else if (angle == 90 || angle == 270) {
                System.out.println("Angle lies on the Y-axis.");
                System.out.println("Sine: " + (angle == 90 ? "1" : "-1"));
                System.out.println("Cosine: 0");
                System.out.println("Tangent: Undefined");
            } else if (angle > 0 && angle < 90) {
                System.out.println("Quadrant I");
                System.out.println("Sine: Positive");
                System.out.println("Cosine: Positive");
                System.out.println("Tangent: Positive");
            } else if (angle > 90 && angle < 180) {
                System.out.println("Quadrant II");
                System.out.println("Sine: Positive");
                System.out.println("Cosine: Negative");
                System.out.println("Tangent: Negative");
            } else if (angle > 180 && angle < 270) {
                System.out.println("Quadrant III");
                System.out.println("Sine: Negative");
                System.out.println("Cosine: Negative");
                System.out.println("Tangent: Positive");
            } else if (angle > 270 && angle < 360) {
                System.out.println("Quadrant IV");
                System.out.println("Sine: Negative");
                System.out.println("Cosine: Positive");
                System.out.println("Tangent: Negative");
            } else {
                System.out.println("Unexpected angle value.");
            }   //======================================================================
            System.out.println();
        System.out.println();
        System.out.println("Problem 3");
        System.out.println("What do you know?");
        System.out.println("1: Two sides");
        System.out.println("2: One side and one angle (not the right angle)");
        int desisyon = input.nextInt();

        double a = 0, b = 0, c = 0;
        double A = 0, B = 0;
        double area = 0;

        switch (desisyon) {
            case 1:
                System.out.println("Enter side a:");
                a = input.nextDouble();
                System.out.println("Enter side b:");
                b = input.nextDouble();

                c = Math.sqrt(a * a + b * b);
                A = Math.toDegrees(Math.atan(a / b));
                B = 90 - A;
                area = 0.5 * a * b;
                break;

            case 2:
                System.out.println("Enter known side:");
                double side = input.nextDouble();
                System.out.println("Enter known angle (less than 90):");
                double angle2 = input.nextDouble();

                A = angle2; 
                B = 90 - A;

                System.out.println("Is the known side opposite (1) or adjacent (2) to the angle?");
                int type = input.nextInt();

                if (type == 1) {
                    a = side;
                    b = a / Math.tan(Math.toRadians(A));
                } else {
                    b = side;
                    a = b * Math.tan(Math.toRadians(A));
                }

                c = Math.sqrt(a * a + b * b);
                area = 0.5 * a * b;
                break;

            default:
                System.out.println("Invalid choice.");
                break;
        }

        if (desisyon == 1 || desisyon == 2) {
            System.out.println("\n--- Results ---");
            System.out.println("Sides: a = " + a + ", b = " + b + ", c = " + c);
            System.out.println("Angles: A = " + A + "°, B = " + B + "°, C = 90°");
            System.out.println("Area = " + area);
        }
            }   //========================================================================
            System.out.println();
            System.out.println();
            System.out.println("Problem 4");
            final double epsilon = 1e-9;
            System.out.print("Enter an angle in degrees: ");
            double angleDegrees = input.nextDouble();
            double angleRadians = Math.toRadians(angleDegrees);
            double sinVal = Math.sin(angleRadians);
            double cosVal = Math.cos(angleRadians);
            double tanVal = Math.tan(angleRadians);
            System.out.println("\nVerifying identities for an angle of " + angleDegrees + " degrees...");          
            System.out.println("\nChecking sin^2(theta)  cos^2(theta) = 1");
            double leftSide1 = Math.pow(sinVal, 2) + Math.pow(cosVal, 2);
            double rightSide1 = 1.0;           
            if (Math.abs(leftSide1 - rightSide1) < epsilon) {
                System.out.println("    The identity holds true.");
            } else {
                double difference1 = Math.abs(leftSide1 - rightSide1);
                System.out.printf("    The identity does not hold true.%n");
                System.out.printf("      Difference: %.10f%n", difference1);
            }   
            System.out.println("\nChecking 1 + tan^2(theta) = sec^2(theta)");
            if (Math.abs(cosVal) < epsilon) {
                System.out.println("    Skipped: The identity is undefined for this angle.");
            } else {
                double leftSide2 = 1 + Math.pow(tanVal, 2);
                double rightSide2 = 1 / Math.pow(cosVal, 2);
                
                if (Math.abs(leftSide2 - rightSide2) < epsilon) {
                    System.out.println("    The identity holds true.");
                } else {
                    double difference2 = Math.abs(leftSide2 - rightSide2);
                    System.out.printf("    The identity does not hold true.%n");
                    System.out.printf("      Difference: %.10f%n", difference2);
                }
            }   
            System.out.println("\nChecking sin(2theta) = 2sin(theta)cos(theta)");
            double leftSide3 = Math.sin(2 * angleRadians);
            double rightSide3 = 2 * sinVal * cosVal;
            if (Math.abs(leftSide3 - rightSide3) < epsilon) {
                System.out.println("    The identity holds true.");
            } else {
                double difference3 = Math.abs(leftSide3 - rightSide3);
                System.out.printf("    The identity does not hold true.%n");
                System.out.printf("      Difference: %.10f%n", difference3);
            }   //======================================================================
            System.out.println();
            System.out.println();
            System.out.println("Problem 5");
            System.out.println("Enter the wave properties:");
            System.out.print("Amplitude (A): ");
            double amplitude = input.nextDouble();
            System.out.print("Frequency (f) in Hz: ");
            double frequency = input.nextDouble();
            System.out.print("Phase shift (phi) in radians: ");
            double phaseShift = input.nextDouble();
            System.out.print("\nEnter a time value (t) in seconds: ");
            double time = input.nextDouble();            
            double omega = 2 * Math.PI * frequency;
            double instantaneousValue = amplitude * Math.sin(omega * time + phaseShift);
            System.out.printf("\nInstantaneous value of the wave at t=%.2f s is: %.4f%n", time, instantaneousValue);
            if (Math.abs(instantaneousValue - amplitude) < epsilon) {
                System.out.println("The wave is currently at a PEAK.");
            } else if (Math.abs(instantaneousValue - (-amplitude)) < epsilon) {
                System.out.println("The wave is currently at a TROUGH.");
            } else if (Math.abs(instantaneousValue) < epsilon) {
                System.out.println("The wave is currently at a ZERO-CROSSING.");
            } else {
                System.out.println("The wave is not at a peak, trough, or zero-crossing at this time.");
            }  
            double nextPeakTime;
            double ab = (Math.PI / 2) - phaseShift;
            double k = Math.ceil((omega * time - ab) / (2 * Math.PI)); 
            nextPeakTime = (ab + 2 * k * Math.PI) / omega;
            System.out.printf("\nThe next time the wave will reach a peak is: %.4f seconds%n", nextPeakTime);
        }
    }

    

