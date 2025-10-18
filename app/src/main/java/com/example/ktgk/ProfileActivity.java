package com.example.ktgk;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {
    private Button btnLogout;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.profile_activity);

        Intent intent = getIntent();
        String ten = intent.getStringExtra("ten");
        String gioitinh = intent.getStringExtra("gioitinh");
        int tuoi = intent.getIntExtra("tuoi",0);

        String str = ten + " " + gioitinh + " " + tuoi;

        Toast.makeText(ProfileActivity.this,str,Toast.LENGTH_SHORT).show();

        btnLogout = findViewById(R.id.btnLogout);
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent _intent = new Intent(ProfileActivity.this, LoginActivity.class);
                _intent.putExtra("message","Ban da dang xuat");
                startActivity(_intent);
            }
        });
    }
}
