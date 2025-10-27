/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package vit.adda.l1l1l2.railway;

/**
 *
 * @author gokulnath
 */

import java.util.*;

public class Railway {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=====  RAILWAY RESERVATION SYSTEM =====");
        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine(); // clear newline

        System.out.print("Enter Address: ");
        String address = sc.nextLine();

        Passenger passenger = new Passenger(name, age, address);
        passenger.searchTrains();
        passenger.viewSchedule();

        //  Predefined train list with routes
        List<Train> availableTrains = new ArrayList<>();
        availableTrains.add(new Train("Express AC", "1007", "Chennai", "Bangalore"));
        availableTrains.add(new Train("SuperFast", "1008", "Bangalore", "Hyderabad"));
        availableTrains.add(new Train("Passenger Local", "1009", "Chennai", "Madurai"));

        System.out.println("\nAvailable Trains:");
        for (Train t : availableTrains) {
            System.out.println("Train ID: " + t.getTrainId() + " | Model: " + t.getModel()
                    + " | Route: " + t.getStartLocation() + " ➡ " + t.getEndLocation());
        }

        System.out.print("\nEnter Train ID to book: ");
        String enteredId = sc.nextLine();

        Train selectedTrain = null;
        for (Train t : availableTrains) {
            if (t.getTrainId().equalsIgnoreCase(enteredId)) {
                selectedTrain = t;
                break;
            }
        }

        //  Train existence check
        if (selectedTrain == null) {
            System.out.println(" Error: Train with ID '" + enteredId + "' not found!");
            System.out.println("⚠️ Please run the program again and select a valid Train ID.");
            return;
        }

        System.out.print("\nEnter Starting Location: ");
        String start = sc.nextLine();

        System.out.print("Enter Destination Location: ");
        String dest = sc.nextLine();

        //  Route validation before seat reservation
        if (selectedTrain.getStartLocation().equalsIgnoreCase(start)
                && selectedTrain.getEndLocation().equalsIgnoreCase(dest)) {

            passenger.reserveSeat(selectedTrain);
            System.out.println(" Seat reserved successfully on Train: " + selectedTrain.getModel());

        } else {
            System.out.println(" Error: This train will not go from " + start + " to " + dest + "!");
            System.out.println(" Please check the train route and try again.");
            return;
        }

        System.out.print("\nEnter Ticket Amount: ₹");
        double amount = sc.nextDouble();

        passenger.makePayment(amount);
        Ticket ticket = passenger.purchaseTicket(selectedTrain, start, dest, amount);
        ticket.displayTicket();

        sc.nextLine(); // clear newline
        System.out.print("\nDo you want to cancel the ticket? (yes/no): ");
        String choice = sc.nextLine();

        if (choice.equalsIgnoreCase("yes")) {
            passenger.cancelTicket(ticket);
        }

        System.out.println("\n Payment made successfully!");

        RailwayDatabase db = new RailwayDatabase("DB101", "Booking Record Updated Successfully!");
        db.showResponse();

        System.out.println("\n Thank you for using Railway Reservation System!");
    }
}


