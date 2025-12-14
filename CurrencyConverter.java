import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

import org.json.JSONObject;

public class CurrencyConverter {

    // Replace with your own API key
    private static final String API_KEY = "YOUR_API_KEY";
    private static final String API_URL =
            "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base currency (e.g., USD): ");
        String baseCurrency = sc.next().toUpperCase();

        System.out.print("Enter target currency (e.g., INR): ");
        String targetCurrency = sc.next().toUpperCase();

        System.out.print("Enter amount to convert: ");
        double amount = sc.nextDouble();

        try {
            double rate = getExchangeRate(baseCurrency, targetCurrency);
            double convertedAmount = amount * rate;

            System.out.println("\n--- Conversion Result ---");
            System.out.println(amount + " " + baseCurrency + " = "
                    + convertedAmount + " " + targetCurrency);

        } catch (Exception e) {
            System.out.println("Error fetching exchange rates.");
        }

        sc.close();
    }

    // Fetch exchange rate from API
    private static double getExchangeRate(String base, String target) throws Exception {
        URL url = new URL(API_URL + base);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        BufferedReader br = new BufferedReader(
                new InputStreamReader(conn.getInputStream()));

        StringBuilder response = new StringBuilder();
        String line;

        while ((line = br.readLine()) != null) {
            response.append(line);
        }

        br.close();

        JSONObject jsonObject = new JSONObject(response.toString());
        JSONObject rates = jsonObject.getJSONObject("conversion_rates");

        return rates.getDouble(target);
    }
}
