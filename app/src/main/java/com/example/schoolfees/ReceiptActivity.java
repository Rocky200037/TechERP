package com.example.schoolfees;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.text.SimpleDateFormat;
import java.util.Calendar;

public class ReceiptActivity extends AppCompatActivity {

    private TextView receiptName;
    private TextView mNumber;
    private TextView amountTransferred;
    private TextView rAccountNumber;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_receipt);

        receiptName = findViewById(R.id.tvReceiptName);
        mNumber = findViewById(R.id.tvMNumber);
        TextView dateTime = findViewById(R.id.tvDate);
        amountTransferred = findViewById(R.id.tvAmountTransferred);
        rAccountNumber = findViewById(R.id.tvRAccountNum);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
        FirebaseDatabase firebaseDatabase = FirebaseDatabase.getInstance();

        DatabaseReference databaseReference = firebaseDatabase.getReference(firebaseAuth.getUid());

        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                FeesProfile feesProfile = dataSnapshot.getValue(FeesProfile.class);
                receiptName.setText("Name: " + feesProfile.getUserPName());
                mNumber.setText("Matric Number: " + feesProfile.getUserPMatric());
                amountTransferred.setText("Amount: " + feesProfile.getUserAmount());
                rAccountNumber.setText("Receiver: " + feesProfile.getUserAcc());
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                Toast.makeText(ReceiptActivity.this, databaseError.getCode(), Toast.LENGTH_SHORT).show();
            }
        });

        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MMM-yyyy hh:mm:ss a");
        String dateT = simpleDateFormat.format(calendar.getTime());
        dateTime.setText(dateT);
    }
}
