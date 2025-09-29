package aulajava;

public class Aluno extends Pessoa {
    private int matricula;
    private double nota1, nota2, nota3, media;

    
        public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public void calcularMedia(){
        media=(nota1+nota2+nota3);



    }
}
