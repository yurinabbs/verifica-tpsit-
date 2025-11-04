/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package associazione;

/**
 *
 * @author bianconi.yurinabil
 */
public class Aula {
    private String codice;
    private int posti;
    private Docente docente;

    public Aula(String codice, int posti) {
        this.codice = codice;
        this.posti = posti;
    }

    public String getCodice() {
        return codice;
    }

    public int getPosti() {
        return posti;
    }

    public Docente getDocente() {
        return docente;
    }

    public void setDocente(Docente docente) {
        if (this.docente != null && this.docente != docente) {
            this.docente.assegnaAula(null);
        }
        this.docente = docente;
        if (docente != null && docente.getAula() != this) {
            docente.assegnaAula(this);
        }
    }

    @Override
    public String toString() {
        return "Aula{codice='" + codice + "', posti=" + posti + 
                ", docente=" + (docente != null ? docente.getNome() : "null") + "}"; 
    }
}
