/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package main;

import vista.VistaPrincipal;
import java.io.File;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.Clip;
import javax.sound.sampled.AudioSystem;

/**
 *
 * @author carva
 */
public class Principal {

    public static void main(String[] args) {

        VistaPrincipal vista = new VistaPrincipal();
        vista.setVisible(true);
        
        //Concurrencia.
        String filepath = "little_bee.wav";
        tocarMusica(filepath);
        
    }

    private static void tocarMusica(String location) {
        try {
            File musicPath = new File("src/resources/little_bee.wav" +location);
            if (musicPath.exists()) {
                AudioInputStream audioInput = AudioSystem.getAudioInputStream(musicPath);
                Clip clip = AudioSystem.getClip();
                clip.open(audioInput);
                clip.start();
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }//Fin método.

}//Fin clase.
