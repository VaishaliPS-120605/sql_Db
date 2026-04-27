package com.example.myapplication_sqlitedb;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText name, location, designation;
    Button insertBtn, viewBtn;
    DB db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        name = findViewById(R.id.txtName);
        location = findViewById(R.id.txtLocation);
        designation = findViewById(R.id.txtDesignation);
        insertBtn = findViewById(R.id.btnInsert);
        viewBtn = findViewById(R.id.btnView);
        db = new DB(this);

        // INSERT
        insertBtn.setOnClickListener(v -> {
            String nameVal = name.getText().toString();
            String locVal = location.getText().toString();
            String desVal = designation.getText().toString();

            if (nameVal.isEmpty() || locVal.isEmpty() || desVal.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            boolean inserted = db.insertData(nameVal, locVal, desVal);
            Toast.makeText(this,
                    inserted ? "Inserted Successfully" : "Insert Failed",
                    Toast.LENGTH_SHORT).show();
            
            if (inserted) {
                name.setText("");
                location.setText("");
                designation.setText("");
            }
        });

        // OPEN NEXT PAGE
        viewBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Details.class);
            startActivity(intent);
        });
    }
}
