package com.example.simplecalculatorseg;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.TextView;
import android.widget.Button;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    // TextView for displaying numbers and results
    TextView display;

    // A flag to track if the last action was calculating a result
    private boolean isResultDisplayed = false;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display = findViewById(R.id.textView);

        // Set this activity as the OnClickListener for all buttons
        findViewById(R.id.btn1).setOnClickListener(this);
        findViewById(R.id.btn2).setOnClickListener(this);
        findViewById(R.id.btn3).setOnClickListener(this);
        findViewById(R.id.btn4).setOnClickListener(this);
        findViewById(R.id.btn5).setOnClickListener(this);
        findViewById(R.id.btn6).setOnClickListener(this);
        findViewById(R.id.btn7).setOnClickListener(this);
        findViewById(R.id.btn8).setOnClickListener(this);
        findViewById(R.id.btn9).setOnClickListener(this);
        findViewById(R.id.btn0).setOnClickListener(this);
        findViewById(R.id.btndot).setOnClickListener(this);
        findViewById(R.id.btnplus).setOnClickListener(this);
        findViewById(R.id.btnminus).setOnClickListener(this);
        findViewById(R.id.btnx).setOnClickListener(this);
        findViewById(R.id.btndivide).setOnClickListener(this);
        findViewById(R.id.btnclr).setOnClickListener(this);
        findViewById(R.id.btnequal).setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        // A single onClick method handles all button presses
        int id = v.getId();

        if (id == R.id.btnclr) {
            display.setText("Enter Values");
            isResultDisplayed = false;
        } else if (id == R.id.btnequal) {
            calculateResult();
        } else {
            // Handle number and operator buttons
            Button button = (Button) v;
            String buttonText = button.getText().toString();
            String currentText = display.getText().toString();

            // If the display shows the initial text or a result, replace it
            if (currentText.equals("Enter Values") || currentText.equals("Error") || isResultDisplayed) {
                display.setText(buttonText);
                isResultDisplayed = false;
            } else {
                // Otherwise, append the new character
                display.setText(currentText + buttonText);
            }
        }
    }

    private void calculateResult() {
        String expression = display.getText().toString();
        if (expression.equals("Error") || expression.equals("Enter Values")) {
            return;
        }

        try {
            // Find the operator in the expression
            String operator = "";
            if (expression.contains("+")) operator = "+";
            else if (expression.contains("-")) operator = "-";
            else if (expression.contains("x")) operator = "x";
            else if (expression.contains("÷")) operator = "÷";
            else return; // No operator found

            // Split the expression into two numbers
            String[] parts = expression.split("[\\+\\-x÷]");
            if (parts.length != 2) {
                display.setText("Error");
                return;
            }

            double val1 = Double.parseDouble(parts[0]);
            double val2 = Double.parseDouble(parts[1]);
            double result = 0;

            switch (operator) {
                case "+":
                    result = val1 + val2;
                    break;
                case "-":
                    result = val1 - val2;
                    break;
                case "x":
                    result = val1 * val2;
                    break;
                case "÷":
                    if (val2 == 0) {
                        display.setText("Error");
                        isResultDisplayed = true;
                        return;
                    }
                    result = val1 / val2;
                    break;
            }
            display.setText(String.valueOf(result));
            isResultDisplayed = true;
        } catch (Exception e) {
            display.setText("Error");
            isResultDisplayed = true;
        }
    }
}