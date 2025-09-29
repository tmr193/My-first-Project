package com.example.testtamar;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
public class MainActivity extends AppCompatActivity {
    private EditText etName, etlastName;
    private TextView tvWelcome;
    private Button btn1;
    private RadioButton radioLeft,radioRight;
    private ImageView img;
    private SeekBar sb;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        etName = findViewById(R.id.editTextText);
        etlastName = findViewById(R.id.editTextText2);
        tvWelcome = findViewById(R.id.textView2);
        btn1 = findViewById(R.id.button);
        img = findViewById(R.id.imageView4);
        sb = findViewById(R.id.seekBar);
        radioRight = findViewById(R.id.radioButton);
        radioLeft = findViewById(R.id.radioButton2);
        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String newLabel = "Welcome ";
                String name = etName.getText().toString();
                String lName = etlastName.getText().toString();
                if (!(name.isEmpty()) && !(lName.isEmpty())) {
                    newLabel += name;
                    newLabel += " " + lName;
                    tvWelcome.setText(newLabel);
                    tvWelcome.setTextSize(25);
                } else {
                    Toast.makeText(MainActivity.this, "please enter your name and last name", Toast.LENGTH_SHORT).show();
                }
            }
        });
        radioRight.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                img.setImageResource(R.drawable.sad2);
            }
        });
        radioLeft.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                img.setImageResource(R.drawable.happpy2);
            }
        });
        sb.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tvWelcome.setTextSize(progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
    }

}
