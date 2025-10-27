/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vit.adda.l1l1l2.railway;

/**
 *
 * @author gokulnath
 */


public class Ticket {
    private String ticketNo;
    private String startingLocation;
    private String destinationLocation;
    private String passengerName;
    private double paymentAmount;

    public Ticket(String ticketNo, String start, String dest, String passengerName, double amount) {
        this.ticketNo = ticketNo;
        this.startingLocation = start;
        this.destinationLocation = dest;
        this.passengerName = passengerName;
        this.paymentAmount = amount;
    }

    public String getTicketNo() {
        return ticketNo;
    }

    public void displayTicket() {
        System.out.println("\n===  Ticket Details ===");
        System.out.println("Ticket No: " + ticketNo);
        System.out.println("Passenger: " + passengerName);
        System.out.println("From: " + startingLocation + "  To: " + destinationLocation);
        System.out.println("Amount Paid: ₹" + paymentAmount);
    }
}

