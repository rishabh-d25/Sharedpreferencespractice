package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.content.SharedPreferences;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity1 extends AppCompatActivity {

    EditText EditText;
    TextView myTextView;
    Button myButton;

    SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText = findViewById(R.id.editText);
        myTextView = findViewById(R.id.textView);
        myButton = findViewById(R.id.button);

        sharedPreferences = getSharedPreferences("UserPreferences", MODE_PRIVATE);

        myButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                myTextView.setText(sharedPreferences.getString("user_name", ""));
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        // Retrieving stored data from SharedPreferences

        String savedName = sharedPreferences.getString("user_name", "");

        // Populating EditText fields with stored data
        EditText.setText(savedName);
    }

    @Override
    protected void onPause() {
        super.onPause();

        // Storing data in SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences("UserPreferences", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();

        // Retrieving user input and saving it
        editor.putString("user_name", EditText.getText().toString());


        editor.apply();
    }
}
