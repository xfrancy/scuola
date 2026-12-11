package adventOfCode;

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

        try {
            dati = leggiFile();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }


    public void trovaMax(){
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
        numeri.forEach(p -> System.out.print(p));
        System.out.println("");
        volte.forEach(p -> System.out.print(p));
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
        Day1 day1 = new Day1("adventOfCode/text.txt");
        day1.trovaMax();
    }
}
