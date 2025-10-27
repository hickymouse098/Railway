/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vit.adda.l1l1l2.railway;

/**
 *
 * @author gokulnath
 */


public class TicketClerk {
    private String name;
    private String location;

    public TicketClerk(String name, String location) {
        this.name = name;
        this.location = location;
    }

    public void reserveSeat(Passenger passenger, Train train) {
        System.out.println(" " + name + " reserved a seat for " + passenger.getName() + " on " + train.getModel());
    }

    public void cancelTicket(Passenger passenger, Ticket ticket) {
        System.out.println(" " + name + " cancelled ticket for " + passenger.getName());
        passenger.cancelTicket(ticket);
    }

    public void receivePayment(double amount) {
        System.out.println(" " + name + " received payment of ₹" + amount);
    }
}

