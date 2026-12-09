public class Main {

    public static int policzSamogloski(String tekst) {

        char[] samogloski = {
                'a', 'ą', 'e', 'ę', 'i', 'o', 'u', 'ó', 'y',
                'A', 'Ą', 'E', 'Ę', 'I', 'O', 'U', 'Ó', 'Y'
        };
        int suma = 0;

        for (int i = 0; i < tekst.length(); i++) {
            char znak = tekst.charAt(i);

            for (char x : samogloski) {
                if(znak == x) {
                    suma++;
                }
            }

        }

        return suma;
    }

    public static String usunPowtorzenia(String tekst) {

        StringBuilder wynik = new StringBuilder();

        for (int i = 0; i < tekst.length(); i++) {
            char znak = tekst.charAt(i);
            char nastepnyZnak = 0;
            
            if(i<tekst.length()-1) nastepnyZnak = tekst.charAt(i+1);

            if(znak == nastepnyZnak) {
                wynik.append("");
            } else {
                wynik.append(znak);
            }

        }

        return wynik.toString();
    }

    public static void main(String[] args) {

        String tekst = "ala ma kota";
        String tekst2 = "Abba;;;to zespół ";

        System.out.println(policzSamogloski(tekst));
        System.out.println(usunPowtorzenia(tekst2));

    }
}