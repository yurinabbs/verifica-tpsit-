/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aggregazione;

/**
 *
 * @author bianconi.yurinabil
 */
import java.util.ArrayList;

public class Playlist {
    private String nome;
    private String proprietario;
    private ArrayList<Brano> brani;

    public Playlist(String nome, String proprietario) {
        this.nome = nome;
        this.proprietario = proprietario;
        this.brani = new ArrayList<>();
    }

    public void aggiungi(Brano b) {
        brani.add(b);
    }

    public ArrayList<Brano> getBrani() {
        return brani;
    }

    public int getDurataTotale() {
        int somma = 0;
        for (Brano b : brani) {
            somma += b.getDurataSecondi();
        }
        return somma;
    }

    @Override
    public String toString() {
        return "Playlist(nome='" + nome + "', proprietario='" + proprietario + 
               "', nBrani=" + brani.size() + 
               ", durataTotaleSec=" + getDurataTotale() + ")";
    }
}

