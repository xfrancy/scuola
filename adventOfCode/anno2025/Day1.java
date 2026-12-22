package adventOfCode.anno2025;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Day1 {
    File file;

    ArrayList<String> dati;

    public Day1(String filePath) {
        file = new File(filePath);

        this.dati = new ArrayList<>();
        try {
            dati = leggiFile();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Integer> converti(){
        ArrayList<Integer> numeri = new ArrayList<>();

        for (String s : dati) {
            int n = Integer.valueOf(s.substring(1));

            if (s.charAt(0) == 'L') n = n * -1;

            numeri.add(n);
        }

        return numeri;
    }

    public int numeroFermateSuZero(){
        ArrayList<Integer> numeri = converti();
        int puntatore = 50;
        int counter = 0;
        for (Integer n : numeri) {
            puntatore = puntatore + n;

            while (puntatore < 0 || puntatore >= 100){

                if (puntatore >= 100) puntatore = puntatore -100;
            
                if (puntatore < 0) puntatore = 100 + puntatore;

            }
            
            if (puntatore == 0) counter++;

        }

        return counter;
    }

    public int numeroPassaggi(){
        ArrayList<Integer> numeri = converti();
        int puntatore = 50;
        int counter = 0;
        for (Integer n : numeri) {    
            boolean suZero = puntatore == 0;

            puntatore = puntatore + n;  
        
            while (puntatore < 0 || puntatore >= 100){
                if (puntatore >= 100) {
                    puntatore = puntatore -100;
                    counter++;
                }
                if (puntatore < 0) {
                    if (suZero) {
                        counter--;
                        suZero = false;
                    }
                    puntatore = 100 + puntatore;
                    counter++;
                }

            }

            if (n < 0 && puntatore == 0) {
                counter++;
            }

        }

        return counter;

    }

    public ArrayList<String> leggiFile() throws FileNotFoundException {
        ArrayList<String> dat = new ArrayList<>();

        Scanner s = new Scanner(file);
        while(s.hasNext()) {
            dat.add(s.nextLine());
        }
        s.close();
        
        return dat;
    }


    public static void main(String[] args) {
        Day1 day1 = new Day1("adventOfCode/anno2025/text.txt");
        System.out.println(day1.numeroPassaggi());
    }
}
