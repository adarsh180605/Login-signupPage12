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
import com.google.firebase.Firebase;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class register extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        String name,age,mobile,email,id;


        EditText rname,rage,rphone,rmail,rpass,rid;
        Button rbtn;
        TextView rlogin;
        FirebaseAuth auth;
        ProgressBar progress;

        progress =findViewById(R.id.progress);
        rname =findViewById(R.id.rname);
        rage =findViewById(R.id.rage);
        rphone =findViewById(R.id.rphone);
        rmail =findViewById(R.id.rmail);
        rpass =findViewById(R.id.rpass);
        rid =findViewById(R.id.rid);
        rbtn =findViewById(R.id.rbtn);
        rlogin =findViewById(R.id.rlogin);
        auth = FirebaseAuth.getInstance();


        rlogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent inext ;
                inext = new Intent(register.this,MainActivity.class);
                startActivity(inext);
            }
        });


        rbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                progress.setVisibility(View.VISIBLE);
                String name = String.valueOf(rname.getText());
                String age = String.valueOf(rage.getText());
                String phone = String.valueOf(rphone.getText());
                String mail = String.valueOf(rmail.getText());
                String pass = String.valueOf(rpass.getText());
                String id = String.valueOf(rid.getText());

                if (name.isEmpty() || age.isEmpty() || phone.isEmpty() || mail.isEmpty() || pass.isEmpty() || id.isEmpty()) {
                    Toast.makeText(register.this, "Please fill all the fields", Toast.LENGTH_SHORT).show();
                    return;
                }
                auth.createUserWithEmailAndPassword(mail, pass)
                        .addOnCompleteListener( new OnCompleteListener<AuthResult>() {
                            @Override
                            public void onComplete(@NonNull Task<AuthResult> task) {
                                progress.setVisibility(View.GONE);
                                if (task.isSuccessful()) {
                                    Toast.makeText(register.this, "Account created.", Toast.LENGTH_SHORT).show();

                                } else {
                                    Toast.makeText(register.this, "Authentication failed.",
                                            Toast.LENGTH_SHORT).show();

                                }
                            }
                        });
                if (!name.isEmpty() && !age.isEmpty() && !phone.isEmpty() && !mail.isEmpty() && !pass.isEmpty() && !id.isEmpty()) {
                    Users users = new Users(name,age,phone,mail,id);
                    FirebaseDatabase db = FirebaseDatabase.getInstance();
                    final DatabaseReference  reference =db.getReference("users");
                    reference.child(name).setValue(users).addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {
                            rname.setText("");
                            rage.setText("");
                            rphone.setText("");
                            rmail.setText("");
                            rid.setText("");
                            rpass.setText("");
                        }
                    });

                }
            }
        });




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}