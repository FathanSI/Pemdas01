import java.util.Scanner;

public class InOut{
    public static void main(String[] args) {

        // Memasukkan angka 
        Scanner userInput = new Scanner(System.in);
        System.out.println("Perhitungan Energi Potensial, Kinetik, dan Mekanik");
        System.out.print("Masukkan Nilai Massa : ");
        int input = userInput.nextInt();
        System.out.print("Masukkan Nilai Kecepatan : ");
        int input2 = userInput.nextInt();
        System.out.print("Masukkan Nilai Ketinggian : ");
        int input3 = userInput.nextInt();

        int EP = input*10*input3;
        int EK = 10*10/2*input;
        int EM = EP + EK;

        System.out.println("Nilai dari Energi Potensial = " + EP);
        System.out.println("Nilai dari Energi Kinetik = " + EK);
        System.out.println("Nilai dari Energi Mekanik =  " + EM);
        
        


    }
}