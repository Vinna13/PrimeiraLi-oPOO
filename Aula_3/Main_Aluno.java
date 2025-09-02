package Aula_3;

public class Main_Aluno {
    public static void main(String[] args) {
        
        Aluno alu = new Aluno();

        alu.setNome("Vinicius");
        alu.setCurso("ADS");
        alu.setRa("151515");

        
        System.out.println(alu.getNome());
        System.out.println(alu.getCurso());
        System.out.println(alu.getRa());
    }
}
