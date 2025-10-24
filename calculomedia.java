public class calculomedia {
    public static void main(String[] args) {
        double nota1 = 8.5;
        double nota2 = 7.5;
        double nota3 = 9.5;
        double media = (nota1 + nota2 + nota3) / 3;
        
        System.out.println("Média final: " + media);
        
        if (media >= 7) {
            System.out.println("Aprovado!");
        } else {
            System.out.println("Reprovado!");
        }
    }
}