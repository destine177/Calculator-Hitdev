package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class MainActivity extends AppCompatActivity {

    // definiton du textview dans une variable
    private EditText inputView;

    private TextView lastOperationView;


    // variable pour construire l'expression a calculer
    private final StringBuilder inputExpression = new StringBuilder();

    // variable pour check le dernier signe d'operation
    private boolean lastInputWasOperator = false;

    // variable pour controler les parentheses ouverts
    private int openParenthesisCount = 0;

    // détecter les opérateurs
    private boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '%';
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        inputView = findViewById(R.id.txt_input_view);
        lastOperationView = findViewById(R.id.txt_last_operation);

        setupNumberButtons();
        setupOperationButtons();
        setupUtilityButtons();
        setupPercentButton();
        setupParenthesesButton();
    }

    // methode pour les numeros
    private void setupNumberButtons() {
        int[] numberButtonIds = {R.id.button_zero, R.id.button_one, R.id.button_two, R.id.button_three, R.id.button_four, R.id.button_five, R.id.button_six, R.id.button_seven, R.id.button_eight, R.id.button_nine};

        for (int id : numberButtonIds) {
            Button btn = findViewById(id);
            btn.setOnClickListener(v -> {
                inputExpression.append(btn.getText());
                inputView.setText(inputExpression.toString());
                lastInputWasOperator = false;
            });
        }

        Button dotButton = findViewById(R.id.button_dot);
        dotButton.setOnClickListener(v -> {
            inputExpression.append(".");
            inputView.setText(inputExpression.toString());
            lastInputWasOperator = false;
        });
    }

    // methode pour les boutons operations
    private void setupOperationButtons() {
        int[] opButtonIds = {R.id.button_addition, R.id.button_subtraction, R.id.button_multiplication, R.id.button_division};

        String[] operators = {"+", "-", "*", "/"};

        for (int i = 0; i < opButtonIds.length; i++) {
            Button btn = findViewById(opButtonIds[i]);
            String op = operators[i];
            btn.setOnClickListener(v -> {
                if (!lastInputWasOperator && inputExpression.length() > 0) {
                    inputExpression.append(op);
                    inputView.setText(inputExpression.toString());
                    lastInputWasOperator = true;
                }
            });
        }
    }

    // methodes pour les boutons utilitaires
    private void setupUtilityButtons() {
        Button clearButton = findViewById(R.id.button_clear);
        clearButton.setOnClickListener(v -> {
            inputExpression.setLength(0);
            inputView.setText("0");
            lastInputWasOperator = false;
            openParenthesisCount = 0;
            lastOperationView.setText("");
            lastOperationView.setVisibility(View.GONE);
        });

        Button equalButton = findViewById(R.id.button_equal);
        equalButton.setOnClickListener(v -> {
            try {

                // Fermer toutes les parenthèses ouvertes
                for (int i = 0; i < openParenthesisCount; i++) {
                    inputExpression.append(")");
                }
                openParenthesisCount = 0;

                double result = evaluateExpression(inputExpression.toString());

                // si le résultat est un entier
                String expressionStr = inputExpression.toString();

                // Affiche l'expression dans la vue du haut
                lastOperationView.setText(expressionStr + " =");
                lastOperationView.setVisibility(View.VISIBLE);

                // Affiche le résultat
                if (result == (long) result) {
                    inputView.setText(String.valueOf((long) result));
                    inputExpression.setLength(0);
                    inputExpression.append((long) result);
                } else {
                    inputView.setText(String.valueOf(result));
                    inputExpression.setLength(0);
                    inputExpression.append(result);
                }


            } catch (Exception e) {
                inputView.setText("Error");
                inputExpression.setLength(0);
            }
        });
    }

    // methode ppour le bouton pourcentage
    private void setupPercentButton() {
        Button percentButton = findViewById(R.id.button_percent);
        percentButton.setOnClickListener(v -> {
            inputExpression.append("%");
            inputView.setText(inputExpression.toString());
            lastInputWasOperator = false;
        });
    }


    // methode pour gerer les parentheses
    private void setupParenthesesButton() {
        Button parenthesesButton = findViewById(R.id.button_parentheses);
        parenthesesButton.setOnClickListener(v -> {
            int length = inputExpression.length();
            char lastChar = length > 0 ? inputExpression.charAt(length - 1) : '\0';

            // Conditions pour insérer une parenthèse ouvrante
            boolean shouldOpen = length == 0 || lastChar == '(' || isOperator(lastChar);

            // Conditions pour insérer une parenthèse fermante
            boolean shouldClose = openParenthesisCount > 0 && (Character.isDigit(lastChar) || lastChar == ')');

            if (shouldOpen) {
                inputExpression.append("(");
                openParenthesisCount++;
            } else if (shouldClose) {
                inputExpression.append(")");
                openParenthesisCount--;
            }

            inputView.setText(inputExpression.toString());
            lastInputWasOperator = false;
        });
    }

    // evaluation de l'expression construite avec exp4j (module deja importe )
    private double evaluateExpression(String expr) {
        expr = expr.replace("×", "*").replace("÷", "/");

        // Convert 50% → (50/100)
        expr = expr.replaceAll("(\\d+(\\.\\d+)?)%", "($1/100)");

        Expression expression = new ExpressionBuilder(expr).build();
        return expression.evaluate();
    }
}