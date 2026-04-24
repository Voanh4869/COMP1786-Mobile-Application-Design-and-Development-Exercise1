package com.example.temperatureconverter;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText editTemperature;
    Spinner spinnerInput, spinnerOutput;
    Button btnConvert;
    TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTemperature = findViewById(R.id.editTemperature);
        spinnerInput = findViewById(R.id.spinnerInput);
        spinnerOutput = findViewById(R.id.spinnerOutput);
        btnConvert = findViewById(R.id.btnConvert);
        textResult = findViewById(R.id.textResult);

        // Setup Spinner
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.temperature_units,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        spinnerInput.setAdapter(adapter);
        spinnerOutput.setAdapter(adapter);

        // Button Click
        btnConvert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String inputStr = editTemperature.getText().toString();

                // Validation: Empty input
                if (inputStr.isEmpty()) {
                    editTemperature.setError("Please enter a value");
                    return;
                }

                double inputValue;

                try {
                    inputValue = Double.parseDouble(inputStr);
                } catch (NumberFormatException e) {
                    editTemperature.setError("Invalid number");
                    return;
                }

                // Range validation
                if (inputValue < -273.15) {
                    editTemperature.setError("Temperature too low!");
                    return;
                }

                String inputUnit = spinnerInput.getSelectedItem().toString();
                String outputUnit = spinnerOutput.getSelectedItem().toString();

                double result = convertTemperature(inputValue, inputUnit, outputUnit);

                textResult.setText("Result: " + result + " " + outputUnit);
            }
        });
    }

    private double convertTemperature(double value, String from, String to) {

        // Convert to Celsius first
        double celsius;

        switch (from) {
            case "Celsius":
                celsius = value;
                break;

            case "Fahrenheit":
                celsius = (value - 32) * 5 / 9;
                break;

            case "Kelvin":
                celsius = value - 273.15;
                break;

            default:
                return value;
        }

        // Convert from Celsius to target
        switch (to) {
            case "Celsius":
                return celsius;

            case "Fahrenheit":
                return (celsius * 9 / 5) + 32;

            case "Kelvin":
                return celsius + 273.15;

            default:
                return celsius;
        }
    }
}