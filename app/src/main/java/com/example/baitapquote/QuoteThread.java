package com.example.baitapquote;
import android.app.Activity;
import android.widget.TextView;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class QuoteThread extends Thread {
    private Activity activity;
    private TextView textView;
    private final String API_URL = "https://dummyjson.com/quotes/random";

    public QuoteThread(Activity activity, TextView textView) {
        this.activity = activity;
        this.textView = textView;
    }

    @Override
    public void run() {
        try {

            URL url = new URL(API_URL);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            JSONObject jsonObject = new JSONObject(response.toString());
            String quote = jsonObject.getString("quote");
            String author = jsonObject.getString("author");
            final String result = "\"" + quote + "\"\n\n— " + author;


            activity.runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    textView.setText(result);
                }
            });

        } catch (Exception e) {
            e.printStackTrace();
            activity.runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    textView.setText("Lỗi kết nối mạng!");
                }
            });
        }
    }
}