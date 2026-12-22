package adventOfCode.anno2026;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;


public class Day1 {
    File file;

    ArrayList<String> dati;
    ArrayList<Integer> numeri;
    ArrayList<Integer> volte;

    

    public Day1(String filePath) {
        file = new File(filePath);

        this.volte = new ArrayList<>();
        this.numeri = new ArrayList<>();
        this.dati = new ArrayList<>();
        try {
            dati = leggiFile();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }


    public void trovaVolte(){
        for (String s : dati) {
            int valore = Integer.parseInt(s);
            int idx = numeri.indexOf(valore);

            if (idx != -1){
                volte.set(idx , volte.get(idx) +1);
            }
            else {
                numeri.add(valore);
                volte.add(1);
            }
        }
    }

    public int[] trovaMax(){
        trovaVolte();
        int[] massimi = new int[3];

        for (int i = 0; i < 3; i++) {
            int max = -1;
            int idxMax = -1;

            for (int j = 0; j < volte.size(); j++) {
                int num = volte.get(j);
                if (num > max){
                    max = num;
                    idxMax = j;
                }
            }
            volte.remove(idxMax);
            volte.add(idxMax, 0);
            massimi[i] = idxMax;
        }
        return massimi;
    }

    public int[] trovaMin(){
        trovaVolte();
        int[] minimi = new int[3];

        for (int i = 0; i < 3; i++) {
            int min = Integer.MAX_VALUE;
            int idxMin = -1;

            for (int j = 0; j < volte.size(); j++) {
                int num = volte.get(j);

                if (num < min){
                    min = num;
                    idxMin = j;
                }
            }

            volte.remove(idxMin);
            volte.add(idxMin, Integer.MAX_VALUE);
            minimi[i] = idxMin;
        }

        return minimi;
    }

    public void calcola(int[] n){
        int prodotto = 1;

        for (int i = 0; i < n.length; i++) {
            prodotto = numeri.get(n[i]) * prodotto;
        }

        System.out.println(prodotto);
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
        Day1 day1 = new Day1("adventOfCode/anno2026/text.txt");

        int[] d = day1.trovaMin();
        day1.calcola(d);
    }
}
