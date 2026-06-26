package com.example.techerp;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;

public class CreateProjectActivity extends AppCompatActivity {

    private Spinner status;

    private EditText projectName, description;

    private Button saveButton;

    private FirebaseAuth firebaseAuth;

    String pName, pDesc, pStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_create_project);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        setupUIViews();

        firebaseAuth = FirebaseAuth.getInstance();

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(validate()) {
                    saveProjectData();
                }
            }
        });

        /*
        status.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                //String item = status.getSelectedItem().toString();
                Toast.makeText(CreateProjectActivity.this, "Selected status: " + status, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        */

        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("Pending");
        arrayList.add("In Progress");
        arrayList.add("On Hold");
        arrayList.add("Completed");
        arrayList.add("Cancelled");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, arrayList);

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        status.setAdapter(adapter);
    }

    private void setupUIViews()
    {
        projectName = findViewById(R.id.etProjectName);
        description = findViewById(R.id.etProjectDescription);
        status = findViewById(R.id.spStatus);
        saveButton = findViewById(R.id.btnSave);
    }

    private Boolean validate()
    {
        Boolean result = false;

        pName = projectName.getText().toString();
        pDesc = description.getText().toString();
        pStatus = status.getSelectedItem().toString();

        if(pName.isEmpty() || pDesc.isEmpty())
        {
            Toast.makeText(this, "Please enter all the details", Toast.LENGTH_SHORT).show();
        }

        else
        {
            result = true;
        }

        return result;
    }

    private void saveProjectData()
    {
        FirebaseDatabase firebaseDatabase = FirebaseDatabase.getInstance();
        DatabaseReference projectRef = firebaseDatabase.getReference("Projects").child(firebaseAuth.getUid());

        String projectId = projectRef.push().getKey();

        AllProjects allProjects = new AllProjects(pName, pDesc, pStatus);
        projectRef.child(projectId).setValue(allProjects).addOnCompleteListener(task -> {
            if(task.isSuccessful())
            {
                Toast.makeText(CreateProjectActivity.this, "Project created successfully", Toast.LENGTH_SHORT).show();
                finish();
                startActivity(new Intent(CreateProjectActivity.this, ProjectsActivity.class));
            }

            else {
                Toast.makeText(CreateProjectActivity.this, "Project creation failed", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void Logout()
    {
        firebaseAuth.signOut();
        finish();
        startActivity(new Intent(CreateProjectActivity.this, MainActivity.class));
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
            startActivity(new Intent(CreateProjectActivity.this, ProfileActivity.class));
        } else if (id == R.id.refreshMenu) {
            startActivity(new Intent(CreateProjectActivity.this, CreateProjectActivity.class));
        }

        return true;
    }
}