/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aggregazione;

/**
 *
 * @author bianconi.yurinabil
 */
public class Brano {
    private String titolo;
    private String artista;
    private int durataSecondi;

    public Brano(String titolo, String artista, int durataSecondi) {
        this.titolo = titolo;
        this.artista = artista;
        this.durataSecondi = durataSecondi;
    }

    public String getTitolo() {
        return titolo;
    }

    public String getArtista() {
        return artista;
    }

    public int getDurataSecondi() {
        return durataSecondi;
    }

    @Override
    public String toString() {
        return "Brano(titolo='" + titolo + "', artista='" + artista + "', durataSecondi=" + durataSecondi + ")";
    }
}

