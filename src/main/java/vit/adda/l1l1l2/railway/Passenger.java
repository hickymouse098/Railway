/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vit.adda.l1l1l2.railway;

/**
 *
 * @author gokulnath
 */
import java.util.Scanner;
import java.util.UUID;

public class Passenger {
   private String name;
    private int age;
    private String address;

    public Passenger(String name, int age, String address) {
        this.name = name;
        this.age = age;
        this.address = address;
    }

    public void searchTrains() {
        System.out.println("\n " + name + " is searching for available trains...");
    }

    public void viewSchedule() {
        System.out.println(" Viewing train schedule for " + name);
    }

    public void reserveSeat(Train train) {
        System.out.println(" Seat reserved successfully on Train: " + train.getModel());
    }

    public Ticket purchaseTicket(Train train, String start, String dest, double amount) {
        System.out.println(" Ticket purchased successfully!");
        return new Ticket(UUID.randomUUID().toString(), start, dest, name, amount);
    }

    public void cancelTicket(Ticket ticket) {
        System.out.println(" Ticket " + ticket.getTicketNo() + " has been cancelled.");
    }

    public void makePayment(double amount) {
        Payment payment = new Payment(amount);
        payment.displayPayment();
    }

    public String getName() { return name; } 
}
