package com.example.intentsapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {
    TextView previous;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        previous = findViewById(R.id.textV2);
        previous.setOnClickListener(v ->
                startActivity(new Intent(this, MainActivity.class))
                );
    }
}
