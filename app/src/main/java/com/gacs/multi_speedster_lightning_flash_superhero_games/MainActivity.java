package com.gacs.multi_speedster_lightning_flash_superhero_games;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextDistance, editTextTime;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textRunPaceResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextDistance = findViewById(R.id.editTextDistance);
        editTextTime = findViewById(R.id.editTextTime);
        btnCalculate = findViewById(R.id.btnCalculateRunPace);
        btnCopy = findViewById(R.id.btnCopyRunPace);
        btnShare = findViewById(R.id.btnShareRunPace);
        btnReset = findViewById(R.id.btnResetRunPace);
        resultCard = findViewById(R.id.resultCardRunPace);
        textRunPaceResult = findViewById(R.id.textRunPaceResult);

        resultCard.setVisibility(View.VISIBLE);
        textRunPaceResult.setText("Pace per km will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateRunPace();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateRunPace() {
        String distanceStr = editTextDistance.getText().toString().trim();
        String timeStr = editTextTime.getText().toString().trim();

        if (distanceStr.isEmpty() || timeStr.isEmpty()) {
            Toast.makeText(this, "Enter both distance and time.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double distance = Double.parseDouble(distanceStr);
            double time = Double.parseDouble(timeStr);

            if (distance <= 0 || time <= 0) {
                resultText = "Distance and time must be greater than zero.";
            } else {
                double pace = time / distance; // min per km
                int mins = (int) pace;
                int secs = (int) Math.round((pace - mins) * 60);
                resultText = "Pace per km: " + mins + " min " + String.format("%02d", secs) + " sec";
            }
            textRunPaceResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textRunPaceResult.setText("Pace per km will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("RunPace Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextDistance.setText("");
        editTextTime.setText("");
        resultText = "";
        textRunPaceResult.setText("Pace per km will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}