package com.example.myapplication;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class BirthDateActivity extends AppCompatActivity {

    LinearLayout layoutDate;
    TextView tvShowDate;
    Button btnDone;
    ImageButton btnBack;
    DatabaseHelper DB;
    String selectedDate = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_birthdate);

        DB = new DatabaseHelper(this);

        // รับข้อมูลจากหน้า Signup
        Intent intent = getIntent();
        String name = intent.getStringExtra("NAME");
        String email = intent.getStringExtra("EMAIL");
        String pass = intent.getStringExtra("PASS");

        layoutDate = findViewById(R.id.layoutDatePicker);
        tvShowDate = findViewById(R.id.tvShowDate);
        btnDone = findViewById(R.id.btnDone);
        btnBack = findViewById(R.id.btnBackBirth);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        // เมื่อกดเลือกวันที่
        layoutDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Calendar c = Calendar.getInstance();
                int mYear = c.get(Calendar.YEAR);
                int mMonth = c.get(Calendar.MONTH);
                int mDay = c.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog datePickerDialog = new DatePickerDialog(BirthDateActivity.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker view, int year,
                                                  int monthOfYear, int dayOfMonth) {
                                // เมื่อกด OK ในปฏิทิน
                                selectedDate = dayOfMonth + "/" + (monthOfYear + 1) + "/" + year;
                                tvShowDate.setText(selectedDate);
                            }
                        }, mYear, mMonth, mDay);
                // เมื่อกด Cancel Dialog จะปิดเองโดยไม่ทำอะไร
                datePickerDialog.show();
            }
        });

        // ปุ่ม Done -> บันทึกลง DB
        btnDone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(selectedDate.equals("")){
                    Toast.makeText(BirthDateActivity.this, "Please select birth date", Toast.LENGTH_SHORT).show();
                } else {
                    Boolean insert = DB.insertUser(name, email, pass, selectedDate);
                    if(insert){
                        Toast.makeText(BirthDateActivity.this, "Registered Successfully", Toast.LENGTH_SHORT).show();

                        // กลับไปหน้า Login และล้างประวัติหน้าเก่าออก (ไม่ให้กด Back กลับมาหน้านี้ได้)
                        Intent intentLogin = new Intent(BirthDateActivity.this, LoginActivity.class);
                        intentLogin.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(intentLogin);
                    } else {
                        Toast.makeText(BirthDateActivity.this, "Registration Failed", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }
}
