package com.example.dialog;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    LinearLayout myBackground;
    Button btnOpen;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        myBackground = findViewById(R.id.main);
        btnOpen = findViewById(R.id.btnOpenDialog);

        btnOpen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showCustomDialog();
            }
        });
    }

    private void showCustomDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.ofriii, null);
        builder.setView(dialogView);

        RadioGroup radioGroup = dialogView.findViewById(R.id.myRadioGroup);

        builder.setPositiveButton("OK", (dialog, which) -> {
            int selectedId = radioGroup.getCheckedRadioButtonId();

            if (selectedId == R.id.radioRed) myBackground.setBackgroundColor(Color.RED);
            if (selectedId == R.id.radioYellow) myBackground.setBackgroundColor(Color.YELLOW);
            if (selectedId == R.id.radioGreen) myBackground.setBackgroundColor(Color.GREEN);
            if (selectedId == R.id.radioBlue) myBackground.setBackgroundColor(Color.BLUE);
        });

        builder.setNegativeButton("Cancel", null);
        builder.create().show();
    }
}