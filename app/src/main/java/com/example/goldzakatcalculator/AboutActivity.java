package com.example.goldzakatcalculator;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("About Developer");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true); // Enables standard back-arrow navigation
        }

        TextView tvAppUrl = findViewById(R.id.tvAppUrl);
        tvAppUrl.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Clickable URL handler using Implicit Intent
                String repositoryUrl = "https://github.com/yourusername/gold-zakat-calculator";
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(repositoryUrl));
                startActivity(intent);
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish(); // Finish this activity and return gracefully to MainActivity
        return true;
    }
}