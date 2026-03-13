package com.example.androiduitesting;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class ShowActivity extends AppCompatActivity {

<<<<<<< HEAD
    TextView cityNameText;
    Button backButton;

=======
>>>>>>> 8b87be8e51df9876edd2ff3ad19fe4ef024c2bd1
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_show);

<<<<<<< HEAD
        cityNameText = findViewById(R.id.text_city_name);
        backButton = findViewById(R.id.button_back);

        // receive city name
        Intent intent = getIntent();
        String city = intent.getStringExtra("CITY_NAME");

        cityNameText.setText(city);

        backButton.setOnClickListener(v -> finish());
=======
        // Retrieve the city name passed via Intent
        String cityName = getIntent().getStringExtra("city_name");

        TextView cityTextView = findViewById(R.id.text_city_name);
        cityTextView.setText(cityName);

        Button backButton = findViewById(R.id.button_back);
        backButton.setOnClickListener(v -> {
            // Navigate back to MainActivity
            Intent intent = new Intent(ShowActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });
>>>>>>> 8b87be8e51df9876edd2ff3ad19fe4ef024c2bd1
    }
}