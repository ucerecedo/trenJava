package com.example;

public class Main {
    public static void main(String[] args) {
        Vagon myVagon1 = new Vagon(1300, 3000, "madera",500);
        Vagon myVagon2 = new Vagon(1300, 3000, "carbón",3000);
        
        myVagon1.draw(0,20);
        myVagon2.draw(135,20);
        Locomotora myLocomotora = new Locomotora ("MEVA", "LSI0809", 4500, 30000);
        myLocomotora.draw(260,0);
    }
}