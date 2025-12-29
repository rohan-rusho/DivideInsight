package com.appworld34.realbreakapp45;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editA, editB;
    private TextView textResult;
    private AppCompatButton btnCopy, btnShare;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editA = findViewById(R.id.editA);
        editB = findViewById(R.id.editB);
        textResult = findViewById(R.id.textDivideResult);
        btnCopy = findViewById(R.id.btnCopyDivide);
        btnShare = findViewById(R.id.btnShareDivide);

        findViewById(R.id.btnCalculateDivide).setOnClickListener(v -> calculateDivide());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        findViewById(R.id.btnResetDivide).setOnClickListener(v -> reset());
    }

    private void calculateDivide() {
        String aStr = editA.getText().toString().trim();
        String bStr = editB.getText().toString().trim();

        if (aStr.isEmpty() || bStr.isEmpty()) {
            Toast.makeText(this, "Enter both values", Toast.LENGTH_SHORT).show();
            return;
        }

        double a = Double.parseDouble(aStr);
        double b = Double.parseDouble(bStr);

        if (b == 0) {
            Toast.makeText(this, "Division by zero not allowed", Toast.LENGTH_SHORT).show();
            return;
        }

        double quotient = a / b;
        double remainder = a % b;
        long rounded = Math.round(quotient);

        DecimalFormat df = new DecimalFormat("#.##");

        resultText =
                "Quotient: " + df.format(quotient) + "\n" +
                        "Remainder: " + df.format(remainder) + "\n" +
                        "Rounded result: " + rounded;

        textResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        ClipboardManager clipboard =
                (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        clipboard.setPrimaryClip(
                ClipData.newPlainText("DivideInsight", resultText));
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(intent, "Share Result"));
    }

    private void reset() {
        editA.setText("");
        editB.setText("");
        textResult.setText("Division result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
        resultText = "";
    }
}
