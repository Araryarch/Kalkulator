package com.example.kalkulator;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    TextView displayTextView;
    TextView calculationHistoryTextView;
    Button btn0, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9;
    Button btnAdd, btnSubtract, btnMultiply, btnDivide;
    Button btnClear, btnPlusMinus, btnPercent, btnDecimal, btnEquals;
    StringBuilder currentNumber;
    String pendingOperation = null;
    Double operand1 = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        displayTextView = findViewById(R.id.display);
        calculationHistoryTextView = findViewById(R.id.calculation_history);

        btn0 = findViewById(R.id.btn_0);
        btn1 = findViewById(R.id.btn_1);
        btn2 = findViewById(R.id.btn_2);
        btn3 = findViewById(R.id.btn_3);
        btn4 = findViewById(R.id.btn_4);
        btn5 = findViewById(R.id.btn_5);
        btn6 = findViewById(R.id.btn_6);
        btn7 = findViewById(R.id.btn_7);
        btn8 = findViewById(R.id.btn_8);
        btn9 = findViewById(R.id.btn_9);

        btnAdd = findViewById(R.id.btn_add);
        btnSubtract = findViewById(R.id.btn_subtract);
        btnMultiply = findViewById(R.id.btn_multiply);
        btnDivide = findViewById(R.id.btn_divide);

        btnClear = findViewById(R.id.btn_clear);
        btnPlusMinus = findViewById(R.id.btn_plus_minus);
        btnPercent = findViewById(R.id.btn_percent);
        btnDecimal = findViewById(R.id.btn_decimal);
        btnEquals = findViewById(R.id.btn_equals);

        currentNumber = new StringBuilder();

        View.OnClickListener numberClickListener = v -> {
            Button b = (Button) v;
            if (displayTextView.getText().toString().equals(getString(R.string._0)) || currentNumber.toString().equals(getString(R.string.error))) {
                currentNumber.setLength(0);
                displayTextView.setText("");
            }
            currentNumber.append(b.getText().toString());
            displayTextView.setText(currentNumber.toString());
        };

        btn0.setOnClickListener(numberClickListener);
        btn1.setOnClickListener(numberClickListener);
        btn2.setOnClickListener(numberClickListener);
        btn3.setOnClickListener(numberClickListener);
        btn4.setOnClickListener(numberClickListener);
        btn5.setOnClickListener(numberClickListener);
        btn6.setOnClickListener(numberClickListener);
        btn7.setOnClickListener(numberClickListener);
        btn8.setOnClickListener(numberClickListener);
        btn9.setOnClickListener(numberClickListener);

        btnClear.setOnClickListener(v -> {
            currentNumber.setLength(0);
            displayTextView.setText(getString(R.string._0));
            calculationHistoryTextView.setText("");
            operand1 = null;
            pendingOperation = null;
        });

        btnDecimal.setOnClickListener(v -> {
            if (currentNumber.toString().equals(getString(R.string.error))) {
                return;
            }
            if (!currentNumber.toString().contains(".")) {
                if (currentNumber.length() == 0) {
                    currentNumber.append("0");
                }
                currentNumber.append(".");
                displayTextView.setText(currentNumber.toString());
            }
        });

        View.OnClickListener operatorClickListener = new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View v) {
                if (currentNumber.length() == 0 && operand1 == null) {
                    return;
                }

                if (currentNumber.toString().equals(getString(R.string.error))) {
                    return;
                }

                Button b = (Button) v;
                String operator = b.getText().toString();

                if (pendingOperation != null && currentNumber.length() > 0) {
                    calculateResult();
                    if (displayTextView.getText().toString().equals(getString(R.string.error))) {
                        return;
                    }
                }

                if (currentNumber.length() > 0) {
                    try {
                        operand1 = Double.parseDouble(currentNumber.toString());
                    } catch (NumberFormatException e) {
                        displayTextView.setText(getString(R.string.error));
                        calculationHistoryTextView.setText(getString(R.string.error));
                        currentNumber.setLength(0);
                        currentNumber.append(getString(R.string.error));
                        pendingOperation = null;
                        operand1 = null;
                        return;
                    }
                    currentNumber.setLength(0);
                }

                pendingOperation = operator;
                if (operand1 != null) {
                    calculationHistoryTextView.setText(formatDouble(operand1) + " " + pendingOperation);
                } else {
                    calculationHistoryTextView.setText("");
                }
                displayTextView.setText(getString(R.string._0));
            }
        };

        btnAdd.setOnClickListener(operatorClickListener);
        btnSubtract.setOnClickListener(operatorClickListener);
        btnMultiply.setOnClickListener(operatorClickListener);
        btnDivide.setOnClickListener(operatorClickListener);

        btnEquals.setOnClickListener(v -> {
            calculateResult();
            if (!displayTextView.getText().toString().equals(getString(R.string.error))) {
                calculationHistoryTextView.setText("");
                if (currentNumber.length() > 0 && !currentNumber.toString().equals(getString(R.string.error))) {
                    try {
                        operand1 = Double.parseDouble(currentNumber.toString());
                    } catch (NumberFormatException e) {
                        displayTextView.setText(getString(R.string.error));
                        calculationHistoryTextView.setText(getString(R.string.error));
                        currentNumber.setLength(0);
                        currentNumber.append(getString(R.string.error));
                        operand1 = null;
                    }
                }} else {
                operand1 = null;}
            pendingOperation = null;
        });

        btnPlusMinus.setOnClickListener(v -> {
            if (currentNumber.length() > 0 && !currentNumber.toString().equals(getString(R.string.error))) {
                try {
                    double number = Double.parseDouble(currentNumber.toString());
                    number *= -1;
                    currentNumber.setLength(0);
                    currentNumber.append(formatDouble(number));
                    displayTextView.setText(currentNumber.toString());
                } catch (NumberFormatException e) {
                    displayTextView.setText(getString(R.string.error));
                    currentNumber.setLength(0);
                    currentNumber.append(getString(R.string.error));
                }
            } else if (operand1 != null && currentNumber.length() == 0 && pendingOperation == null) {
                operand1 *= -1;
                currentNumber.append(formatDouble(operand1));
                displayTextView.setText(currentNumber.toString());
            }
        });

        btnPercent.setOnClickListener(v -> {
            if (currentNumber.length() > 0 && !currentNumber.toString().equals(getString(R.string.error))) {
                try {
                    double number = Double.parseDouble(currentNumber.toString());
                    number /= 100.0;
                    currentNumber.setLength(0);
                    currentNumber.append(formatDouble(number));
                    displayTextView.setText(currentNumber.toString());
                } catch (NumberFormatException e) {
                    displayTextView.setText(getString(R.string.error));
                    currentNumber.setLength(0);
                    currentNumber.append(getString(R.string.error));
                }
            }
        });
    }

    @SuppressLint("SetTextI18n")
    private void calculateResult() {
        if (pendingOperation == null || currentNumber.length() == 0) {
            return;
        }
        if (currentNumber.toString().equals(getString(R.string.error))) {
            return;
        }

        if (operand1 == null) {
            displayTextView.setText(getString(R.string.error));
            calculationHistoryTextView.setText(getString(R.string.error));
            currentNumber.setLength(0);
            currentNumber.append(getString(R.string.error));
            pendingOperation = null;
            return;
        }

        double num2;
        try {
            num2 = Double.parseDouble(currentNumber.toString());
        } catch (NumberFormatException e) {
            displayTextView.setText(getString(R.string.error));
            calculationHistoryTextView.setText(getString(R.string.error));
            currentNumber.setLength(0);
            currentNumber.append(getString(R.string.error));
            pendingOperation = null;
            operand1 = null;
            return;
        }

        double result = 0;
        String historyEntry = formatDouble(operand1) + " " + pendingOperation + " " + formatDouble(num2) + " = ";
        boolean divisionByZero = false;

        switch (pendingOperation) {
            case "+":
                result = operand1 + num2;
                break;
            case "-":
                result = operand1 - num2;
                break;
            case "×":
                result = operand1 * num2;
                break;
            case "÷":
                if (num2 == 0) {
                    divisionByZero = true;
                } else {
                    result = operand1 / num2;
                }
                break;
        }

        if (divisionByZero) {
            displayTextView.setText(getString(R.string.error));
            calculationHistoryTextView.setText(historyEntry + getString(R.string.error));
            currentNumber.setLength(0);
            currentNumber.append(getString(R.string.error));
        } else {
            currentNumber.setLength(0);
            currentNumber.append(formatDouble(result));
            displayTextView.setText(currentNumber.toString());
            calculationHistoryTextView.setText(historyEntry + formatDouble(result));
            operand1 = result;
        }
    }

    @SuppressLint("DefaultLocale")
    private String formatDouble(double number) {
        if (Double.isNaN(number) || Double.isInfinite(number)) {
            return getString(R.string.error);
        }
        if (number == (long) number) {
            return String.format("%d", (long) number);
        } else {
            return String.format("%s", number);
        }
    }
}
