package Services;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class Exchange {
    private final String key = new ApiKey().getApiKey();
    private final String fromCurrency;
    private final String toCurrency;
    private final double amount;
    private final Http http = new Http();

    public Exchange(String fromCurrency, String toCurrency, double amount) throws Exception {
        this.fromCurrency = fromCurrency;
        this.toCurrency = toCurrency;
        this.amount = amount;
    }

    public String getUrl() {
        return "https://v6.exchangerate-api.com/v6/" + key + "/pair/" + fromCurrency + "/" + toCurrency + "/" + amount;
    }

    public String result() throws Exception {
        String jsonStr = http.get(getUrl());
        JsonObject jsonObject = JsonParser.parseString(jsonStr).getAsJsonObject();
        String result = jsonObject.get("conversion_result").getAsString();

        double conversionResult = jsonObject.get("conversion_result").getAsDouble();
        return String.format("%.2f", conversionResult);
    }
}
