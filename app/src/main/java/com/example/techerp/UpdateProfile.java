package com.example.techerp;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class UpdateProfile extends AppCompatActivity {

    private EditText newEmpName, newEmpID, newEmpEmail, newEmpDepartment;;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_profile);

        newEmpName = findViewById(R.id.etNameUpdate);
        newEmpID = findViewById(R.id.etIDUpdate);
        newEmpEmail = findViewById(R.id.etEmailUpdate);
        newEmpDepartment = findViewById(R.id.etDepartmentUpdate);
        Button save = findViewById(R.id.btnSave);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        final DatabaseReference databaseReference = getDatabaseReference();

        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = newEmpName.getText().toString();
                String empID = newEmpID.getText().toString();
                String email = newEmpEmail.getText().toString();
                String department = newEmpDepartment.getText().toString();

                UserProfile userProfile = new UserProfile(name, empID, email, department);

                databaseReference.setValue(userProfile);

                finish();
            }
        });

    }

    @NonNull
    private DatabaseReference getDatabaseReference() {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
        FirebaseDatabase firebaseDatabase = FirebaseDatabase.getInstance();

        final DatabaseReference databaseReference = firebaseDatabase.getReference("Employees").child(firebaseAuth.getUid());

        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                UserProfile userProfile = dataSnapshot.getValue(UserProfile.class);
                newEmpName.setText(userProfile.getEmployeeName());
                newEmpID.setText(userProfile.getEmployeeID());
                newEmpEmail.setText(userProfile.getWorkEmail());
                newEmpDepartment.setText(userProfile.getDepartment());
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                Toast.makeText(UpdateProfile.this, databaseError.getCode(), Toast.LENGTH_SHORT).show();
            }
        });
        return databaseReference;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            getOnBackPressedDispatcher().onBackPressed();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}