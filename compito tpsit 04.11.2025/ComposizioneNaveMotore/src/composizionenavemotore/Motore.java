/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package composizionenavemotore;

/**
 *
 * @author bianconi.yurinabil
 */
public class Motore {
    private int cilindrata;
    private int cavalli;

    public Motore(int cilindrata, int cavalli) {
        this.cilindrata = cilindrata;
        this.cavalli = cavalli;
    }

    public int getCilindrata() {
        return cilindrata;
    }

    public int getCavalli() {
        return cavalli;
    }

    @Override
    public String toString() {
        return "Motore{cilindrata=" + cilindrata + ", cavalli=" + cavalli + "}";
    }
}

