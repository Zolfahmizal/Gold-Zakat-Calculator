package com.example.goldzakatcalculator;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // 1. Declare variables to match your XML layout components
    private EditText etWeight, etValue;
    private RadioGroup rgType;
    private RadioButton rbKeep;
    private Button btnCalculate;
    private TextView tvTotalValue, tvPayableValue, tvTotalZakat;

    // Use your own assignment GitHub repository link here
    private final String APP_URL = "https://github.com/yourusername/gold-zakat-calculator";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 2. Customize the Title Bar text at runtime
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Zakat Gold Calculator");
        }

        // 3. Link your Java variables to your XML Layout Elements (using their android:id)
        etWeight = findViewById(R.id.etWeight);
        etValue = findViewById(R.id.etValue);
        rgType = findViewById(R.id.rgType);
        rbKeep = findViewById(R.id.rbKeep);
        btnCalculate = findViewById(R.id.btnCalculate);
        tvTotalValue = findViewById(R.id.tvTotalValue);
        tvPayableValue = findViewById(R.id.tvPayableValue);
        tvTotalZakat = findViewById(R.id.tvTotalZakat);

        // 4. Set up the Click Listener for the Calculate Button
        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                runZakatCalculations();
            }
        });
    }

    // 5. The core mathematical assignment logic
    private void runZakatCalculations() {
        String weightInput = etWeight.getText().toString().trim();
        String valueInput = etValue.getText().toString().trim();

        // Error Validation: Stops app crash if user leaves inputs empty
        if (weightInput.isEmpty()) {
            etWeight.setError("Weight is required");
            return;
        }
        if (valueInput.isEmpty()) {
            etValue.setError("Gold value per gram is required");
            return;
        }

        // Convert text strings to decimals for calculation
        double weight = Double.parseDouble(weightInput);
        double valuePerGram = Double.parseDouble(valueInput);

        // Determine exemption limit threshold (Keep = 85g, Wear = 200g)
        double thresholdX = rbKeep.isChecked() ? 85.0 : 200.0;

        // Formula 1: Total Gold Value = Weight * Value
        double totalGoldValue = weight * valuePerGram;

        // Formula 2: Zakat Payable Value = (Weight - X) * Value
        double netWeight = weight - thresholdX;
        double zakatPayableValue = 0.0;

        // Ensure calculations under the weight limit safely fall back to 0 (No negative values)
        if (netWeight > 0) {
            zakatPayableValue = netWeight * valuePerGram;
        }

        // Formula 3: Total Zakat = 2.5% * Zakat Payable Value
        double totalZakat = zakatPayableValue * 0.025;

        // 6. Update the user interface text rounded to two decimal places
        tvTotalValue.setText(String.format("Total Gold Value: RM %.2f", totalGoldValue));
        tvPayableValue.setText(String.format("Zakat Payable Value: RM %.2f", zakatPayableValue));
        tvTotalZakat.setText(String.format("Total Zakat: RM %.2f", totalZakat));

        // Toast feedback message
        Toast.makeText(this, "Calculation Completed", Toast.LENGTH_SHORT).show();
    }

    // 7. Initialize the top action bar menu layout
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    // 8. Capture clicks on menu items (Share Button and About menu option)
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_share) {
            // Android Share Intent (Fulfills native sharing requirement)
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Zakat Gold Calculator App");
            shareIntent.putExtra(Intent.EXTRA_TEXT, "Calculate your gold zakat easily with this app! Repo link: " + APP_URL);
            startActivity(Intent.createChooser(shareIntent, "Share via"));
            return true;
        } else if (id == R.id.action_about) {
            // Open the secondary screen (AboutActivity)
            Intent aboutIntent = new Intent(MainActivity.this, AboutActivity.class);
            startActivity(aboutIntent);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}