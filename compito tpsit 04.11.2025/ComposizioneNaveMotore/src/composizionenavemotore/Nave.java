/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package composizionenavemotore;

/**
 *
 * @author bianconi.yurinabil
 */
public class Nave {
    private String nome;
    private double stazzaTonnellate;
    private Motore motore;

    public Nave(String nome, double stazzaTonnellate, int cilindrata, int cavalli) {
        this.nome = nome;
        this.stazzaTonnellate = stazzaTonnellate;
        this.motore = new Motore(cilindrata, cavalli);
    }

    public Motore getMotore() {
        return motore;
    }

    @Override
    public String toString() {
        return "Nave{nome='" + nome + "', stazzaTonnellate=" + stazzaTonnellate +
               ", motore=" + motore + "}";
    }
}

