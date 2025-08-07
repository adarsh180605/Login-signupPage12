package com.example.registerloginpage;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class afterlogin extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_afterlogin);
        Button out;
        FirebaseAuth auth;
        FirebaseUser user ;
        auth = FirebaseAuth.getInstance();
        out =findViewById(R.id.out);
        user = auth.getCurrentUser();
        if (user == null) {
            Intent inext ;
            inext = new Intent(afterlogin.this,MainActivity.class);
            startActivity(inext);
        }
        else {
            String email = user.getEmail();
        }
        out.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                auth.signOut();
                Intent inext ;
                inext = new Intent(afterlogin.this,MainActivity.class);
                startActivity(inext);
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}