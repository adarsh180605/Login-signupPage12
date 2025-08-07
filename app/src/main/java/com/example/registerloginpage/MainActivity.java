package com.example.registerloginpage;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        EditText lmail,lpass;
        Button lbtn;
        TextView lsign;
        ProgressBar lprogress;
        FirebaseAuth mAuth;
        lprogress =findViewById(R.id.lprogress);
        lmail =findViewById(R.id.lmail);
        lpass=findViewById(R.id.lpass);
        lbtn =findViewById(R.id.lbtn);
        lsign =findViewById(R.id.lsign);
        mAuth = FirebaseAuth.getInstance();


        lsign.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent inext ;
                inext = new Intent(MainActivity.this,register.class);
                startActivity(inext);
            }
        });

        lbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                lprogress.setVisibility(View.VISIBLE);
                String email = String.valueOf(lmail.getText());
                String password = String.valueOf(lpass.getText());

                if (email.isEmpty() || password.isEmpty() ) {
                    Toast.makeText(MainActivity.this, "Please fill all the fields", Toast.LENGTH_SHORT).show();
                    return;
                }
                mAuth.signInWithEmailAndPassword(email, password)
                        .addOnCompleteListener( new OnCompleteListener<AuthResult>() {
                            @Override
                            public void onComplete(@NonNull Task<AuthResult> task) {
                                lprogress.setVisibility(View.GONE);
                                if (task.isSuccessful()) {
                                    Toast.makeText(MainActivity.this, "Login Succesfully", Toast.LENGTH_SHORT).show();
                                    Intent inext ;
                                    inext = new Intent(MainActivity.this,afterlogin.class);
                                    startActivity(inext);
                                } else {

                                    Toast.makeText(MainActivity.this, "Authentication failed.",
                                            Toast.LENGTH_SHORT).show();

                                }
                            }
                        });
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}