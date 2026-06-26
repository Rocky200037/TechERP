package com.example.techerp;

import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class ProfileActivity extends AppCompatActivity {

    private FirebaseAuth firebaseAuth;

    private TextView profileName, profileEID, profileEmail, empDepartment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        firebaseAuth = FirebaseAuth.getInstance();

        profileName = findViewById(R.id.tvProfileName);
        profileEID = findViewById(R.id.tvEmployeeID);
        profileEmail = findViewById(R.id.tvProfileEmail);
        empDepartment = findViewById(R.id.tvEmpDepartment);
        Button profileUpdate = findViewById(R.id.btnProfileUpdate);
        Button changePassword = findViewById(R.id.btnChangePassword);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        FirebaseDatabase firebaseDatabase = FirebaseDatabase.getInstance();

        //DatabaseReference databaseReference = firebaseDatabase.getReference(firebaseAuth.getUid());

        DatabaseReference databaseReference = firebaseDatabase.getReference("Employees").child(firebaseAuth.getUid());

        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                UserProfile userProfile = dataSnapshot.getValue(UserProfile.class);
                profileName.setText("Employee Name: " + userProfile.getEmployeeName());
                profileEID.setText("Employee ID: " + userProfile.getEmployeeID());
                profileEmail.setText("Work Email: " + userProfile.getWorkEmail());
                empDepartment.setText("Department: " + userProfile.getDepartment());
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                Toast.makeText(ProfileActivity.this, databaseError.getCode(), Toast.LENGTH_SHORT).show();
            }
        });

        profileUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ProfileActivity.this, UpdateProfile.class));
            }        });
        changePassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ProfileActivity.this, UpdatePassword.class));
            }
        });
    }

    private void Logout()
    {
        firebaseAuth.signOut();
        finish();
        startActivity(new Intent(ProfileActivity.this, MainActivity.class));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (item.getItemId() == android.R.id.home) {
            getOnBackPressedDispatcher().onBackPressed();
            return true;
        }

        if (id == R.id.logoutMenu) {
            Logout();
        } else if (id == R.id.profileMenu) {
            startActivity(new Intent(ProfileActivity.this, ProfileActivity.class));
        } else if (id == R.id.refreshMenu) {
            startActivity(new Intent(ProfileActivity.this, ProfileActivity.class));
        }

        return true;
    }
}
