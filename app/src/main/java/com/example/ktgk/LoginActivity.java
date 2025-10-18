package com.example.ktgk;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    private Button btnLogin;
    private EditText txtEmail, txtPassword;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login_ativity);

        btnLogin = findViewById(R.id.btnLogin);
        txtEmail = findViewById(R.id.txtEmail);
        txtPassword = findViewById(R.id.txtPassword);
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = txtEmail.getText().toString();
                String password = txtPassword.getText().toString();
                if(
                        email.equals("congkiet")&& password.equals("abc123")                       
                ){

                    Intent intent = new Intent(LoginActivity.this, ProfileActivity.class);
                    intent.putExtra("ten", "Cong Kiet");
                    intent.putExtra("gioitinh", "nam");
                    intent.putExtra("tuoi", 20);
                    startActivity(intent);
                } else {
                    Toast.makeText(LoginActivity.this, "Sai tai khoan hoac mat khau", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
