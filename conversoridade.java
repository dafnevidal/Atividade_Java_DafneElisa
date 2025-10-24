public class conversoridade {
    public static void main(String[] args) {
        int idade = 18;
        int meses = idade * 12;
        int dias = idade * 365 + idade / 4;
        
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Equivale a " + meses + " meses ou " + dias + " dias");
    }
}