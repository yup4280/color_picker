package com.example.color_picker;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.github.dhaval2404.colorpicker.ColorPickerDialog;
import com.github.dhaval2404.colorpicker.model.ColorShape;

public class MainActivity extends AppCompatActivity {

    Button btnPickColor;
    RelativeLayout relativeLayout;
    TextView tvStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnPickColor = findViewById(R.id.btnPickColor);
        relativeLayout = findViewById(R.id.rlVar1);
        tvStatus = findViewById(R.id.tvVar1);

        btnPickColor.setOnClickListener(view -> {
            new ColorPickerDialog.Builder(this)
                .setTitle(" Color")
                .setColorShape(ColorShape.SQAURE)
                .setDefaultColor(R.color.black)
                .setColorListener((color, colorHex) -> {
                    relativeLayout.setBackgroundColor(color);
                    tvStatus.setText("Selected Color: " + colorHex);
                    
                    // Adjust text color based on brightness for visibility
                    if (isColorDark(color)) {
                        tvStatus.setTextColor(getResources().getColor(android.R.color.white));
                    } else {
                        tvStatus.setTextColor(getResources().getColor(android.R.color.black));
                    }
                })
                .show();
        });
    }

    private boolean isColorDark(int color) {
        double darkness = 1 - (0.299 * android.graphics.Color.red(color) + 
                             0.587 * android.graphics.Color.green(color) + 
                             0.114 * android.graphics.Color.blue(color)) / 255;
        return darkness >= 0.5;
    }
}
