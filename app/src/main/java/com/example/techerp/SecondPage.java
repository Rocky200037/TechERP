package com.example.techerp;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;

public class SecondPage extends AppCompatActivity {
    private FirebaseAuth firebaseAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second_page);

        firebaseAuth = FirebaseAuth.getInstance();

        Button logout = findViewById(R.id.btnLogout);
        Button employees = findViewById(R.id.btnEmployees);
        Button projects = findViewById(R.id.btnProjects);
        Button tasks = findViewById(R.id.btnTasks);
        Button expenses = findViewById(R.id.btnExpenses);

        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Logout();
            }
        });

        employees.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(SecondPage.this, "This content is currently unavailable", Toast.LENGTH_SHORT).show();
            }
        });

        projects.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(SecondPage.this, ProjectsActivity.class));
            }
        });

        tasks.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(SecondPage.this, "This content is currently unavailable", Toast.LENGTH_SHORT).show();
            }
        });

        expenses.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(SecondPage.this, "This content is currently unavailable", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void Logout()
    {
        firebaseAuth.signOut();
        finish();
        startActivity(new Intent(SecondPage.this, MainActivity.class));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.logoutMenu) {
            Logout();
        } else if (id == R.id.profileMenu) {
            startActivity(new Intent(SecondPage.this, ProfileActivity.class));
        } else if (id == R.id.refreshMenu) {
            startActivity(new Intent(SecondPage.this, SecondPage.class));
        }

        return true;
    }
}
