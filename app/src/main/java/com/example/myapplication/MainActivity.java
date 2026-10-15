package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText editText;
    private Button button;
    private TextView textView2;
    private Spinner spinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editText = findViewById(R.id.editText);
        button = findViewById(R.id.button);
        textView2 = findViewById(R.id.textView2);
        spinner = findViewById(R.id.spinner);


        // Set default selection for the spinner
        spinner.setSelection(0);  // Words

        button.setOnClickListener(v -> {
            String inputText = editText.getText().toString();
            TextCounter counter = new TextCounter(inputText);

            String selectedOption = spinner.getSelectedItem() != null ? spinner.getSelectedItem().toString() : "Words";

            String resultText = selectedOption + ": " + getCountForOption(selectedOption, counter);

            textView2.setText(resultText);
        });
    }

    private int getCountForOption(String option, TextCounter counter) {
        if (option == null) return 0;
        switch (option) {
            case "Words":
                return counter.getWordCount();
            case "Letters":
                return counter.getLetterCount();
            case "Numbers":
                return counter.getNumberCount();
            case "Symbols":
                return counter.getSymbolCount();
            default:
                return 0;
        }
    }
}
