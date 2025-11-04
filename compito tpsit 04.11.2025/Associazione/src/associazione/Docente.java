/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package associazione;

/**
 *
 * @author bianconi.yurinabil
 */
public class Docente {
    private String nome;
    private String materia;
    private Aula aula;

    public Docente(String nome, String materia) {
        this.nome = nome;
        this.materia = materia;
    }

    public void assegnaAula(Aula aula) {
        if (this.aula != null) {
            this.aula.setDocente(null);
        }
        this.aula = aula;
        if (aula != null && aula.getDocente() != this) {
            aula.setDocente(this);
        }
    }

    public void rimuoviAula() {
        if (this.aula != null) {
            Aula t               
