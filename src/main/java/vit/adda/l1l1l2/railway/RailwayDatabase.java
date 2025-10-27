/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vit.adda.l1l1l2.railway;

/**
 *
 * @author gokulnath
 */


public class RailwayDatabase {
    private String id;
    private String response;

    public RailwayDatabase(String id, String response) {
        this.id = id;
        this.response = response;
    }

    public void showResponse() {
        System.out.println("\n Database ID: " + id);
        System.out.println("Response: " + response);
    }
}

