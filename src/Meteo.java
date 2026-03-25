import java.util.Scanner;
import java.io.BufferedReader;
import java.net.URL;
import java.net.HttpURLConnection;
import java.io.InputStreamReader;
public class Meteo {
    public static void main(String[] args) {

        String API_key = "cc79d6323660635692e42a53f545ac63";


        System.out.println("Bine ati venit!");

        Scanner input = new Scanner(System.in);
        System.out.println(" ");

        System.out.println("Orasele sunt: 1.Paris; 2.Roma; 3.Berlin; 4.Bucuresti; 5.Madrid; 6.Chisinau; 7.Viena");
        System.out.println(" ");

        System.out.println("Pentru a afla temperatura alegeti numarul corespunzator: ");
        int raspuns = input.nextInt();

        String orasSelectat;
        switch (raspuns) {
            case 1:
                orasSelectat = "Paris";
                break;
            case 2:
                orasSelectat = "Rome";
                break;
            case 3:
                orasSelectat = "Berlin";
                break;
            case 4:
                orasSelectat = "Bucharest";
                break;
            case 5:
                orasSelectat = "Madrid";
                break;
            case 6:
                orasSelectat = "Chisinau";
                break;
            case 7:
                orasSelectat = "Viena";
                break;
            default:
                System.out.printf("Nu exista acest număr, alege de la 1 la 5");
                return;
        }
        System.out.println("Se conecteaza serverul...");
        obtineTemperaturaLive(orasSelectat, API_key);
    }
    //fac conexiunea la internet
    public static void obtineTemperaturaLive(String oras, String cheiaAPI) {

        try {
            String urlString = "https://api.openweathermap.org/data/2.5/weather?q=" + oras + "&appid=" + cheiaAPI + "&units=metric";
            URL url = new URL (urlString);

            HttpURLConnection conexiune = (HttpURLConnection) url.openConnection();
            conexiune.setRequestMethod("GET");

            if (conexiune.getResponseCode() == 200) {
                BufferedReader cititor = new BufferedReader(new InputStreamReader(conexiune.getInputStream()));
                StringBuilder raspunsText = new StringBuilder();
                String linie;

                while ((linie = cititor.readLine()) != null) {
                    raspunsText.append(linie);
                }
                cititor.close();

                String json = raspunsText.toString();
                int indexTemp = json.indexOf("\"temp\":") + 7;
                int indexVirgula = json.indexOf(",", indexTemp);
                String temperatura = json.substring(indexTemp, indexVirgula);

                System.out.println("Temperatura in " + oras + " este de " + temperatura + " grade");
            } else {
                System.out.println("Eroare: API-ul a raspuns cu codul: " + conexiune.getResponseCode());
            }
        } catch (Exception e ) {
            System.out.println("Eroare la conexiune " + e.getMessage());
        }
    }
    //am foolosit AI, dar am incercat sa inteleg fiecare linie ce face, aici ma refer la partea 2 cu conexiunea

}
