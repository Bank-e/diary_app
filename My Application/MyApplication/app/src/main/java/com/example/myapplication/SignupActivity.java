package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SignupActivity extends AppCompatActivity {

    EditText etName, etEmail, etPass, etConfirm;
    Button btnNext;
    ImageButton btnBack;
    TextView tvSignIn;
    DatabaseHelper DB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        DB = new DatabaseHelper(this);
        etName = findViewById(R.id.etSignName);
        etEmail = findViewById(R.id.etSignEmail);
        etPass = findViewById(R.id.etSignPass);
        etConfirm = findViewById(R.id.etSignConfirmPass);
        btnNext = findViewById(R.id.btnNextToBirth);
        btnBack = findViewById(R.id.btnBackSignUp);
        tvSignIn = findViewById(R.id.tvBackToSignIn);

        // ปุ่มย้อนกลับ
        View.OnClickListener goBack = new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        };
        btnBack.setOnClickListener(goBack);
        tvSignIn.setOnClickListener(goBack);

        // ปุ่ม Next -> เช็ค Username -> ส่งค่าไปหน้าถัดไป
        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = etName.getText().toString();
                String email = etEmail.getText().toString();
                String pass = etPass.getText().toString();
                String confirm = etConfirm.getText().toString();

                if(name.equals("")||email.equals("")||pass.equals("")||confirm.equals(""))
                    Toast.makeText(SignupActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                else{
                    if(pass.equals(confirm)){
                        Boolean checkUser = DB.checkUsername(name);
                        if(!checkUser){
                            // ถ้าชื่อไม่ซ้ำ ส่งข้อมูลไปหน้า BirthDate
                            Intent intent = new Intent(SignupActivity.this, BirthDateActivity.class);
                            intent.putExtra("NAME", name);
                            intent.putExtra("EMAIL", email);
                            intent.putExtra("PASS", pass);
                            startActivity(intent);
                        }else{
                            Toast.makeText(SignupActivity.this, "Username already exists", Toast.LENGTH_SHORT).show();
                        }
                    }else{
                        Toast.makeText(SignupActivity.this, "Passwords not matching", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }
}
