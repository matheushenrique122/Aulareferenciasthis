package Testes;
import Metados.Estudante;

public class Main {
    public static void main(String[] args) {

        Estudante estudante01 = new Estudante();
        Estudante estudante02 = new Estudante();
        estudante01.nome = "Matheus";
        estudante01.idade = 24;
        estudante01.sexo = 'M';

        estudante02.nome = "Maria Fernanda";
        estudante02.idade = 23;
        estudante02.sexo = 'F';

        estudante01.imprime();
        estudante02.imprime();

    }
}