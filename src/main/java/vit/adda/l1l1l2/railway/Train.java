/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vit.adda.l1l1l2.railway;

/**
 *
 * @author gokulnath
 */


public class Train {
    private String model;
    private String trainId;
    private String startLocation;
    private String endLocation;

    public Train(String model, String trainId, String startLocation, String endLocation) {
        this.model = model;
        this.trainId = trainId;
        this.startLocation = startLocation;
        this.endLocation = endLocation;
    }

    public String getModel() { return model; }
    public String getTrainId() { return trainId; }
    public String getStartLocation() { return startLocation; }
    public String getEndLocation() { return endLocation; }

    public void displayTrain() {
        System.out.println("Train ID: " + trainId + " | Model: " + model +
                " | Route: " + startLocation + " ➡ " + endLocation);
    }
}  


