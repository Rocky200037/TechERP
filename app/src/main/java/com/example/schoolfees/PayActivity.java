package com.example.schoolfees;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class PayActivity extends AppCompatActivity {

    private EditText enterPName, enterPMatric, enterAmount, enterRNumber;
    String pname, pmatric, amount, rnumber;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pay);

        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();

        enterPName = findViewById(R.id.etPayName);
        enterPMatric = findViewById(R.id.etPayMatric);
        enterAmount = findViewById(R.id.etEnterAmount);
        enterRNumber = findViewById(R.id.etEnterNumber);
        Button proceed = findViewById(R.id.btnProceed);

        proceed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(validation())
                {
                    Toast.makeText(PayActivity.this, "Successfully transferred", Toast.LENGTH_SHORT).show();
                    //sendUserAmount();
                    startActivity(new Intent(PayActivity.this, ReceiptActivity.class));
                }
            }
        });
    }

    private Boolean validation()
    {
        Boolean result = false;

        pname = enterPName.getText().toString();
        pmatric = enterPMatric.getText().toString();
        amount = enterAmount.getText().toString();
        rnumber = enterRNumber.getText().toString();

        if(pname.isEmpty() || pmatric.isEmpty() || rnumber.isEmpty() || amount.isEmpty())
        {
            Toast.makeText(this, "Please enter all the details", Toast.LENGTH_SHORT).show();
        }

        else
        {
            result = true;
        }

        return result;
    }

//    private void sendUserAmount()
//    {
//        FirebaseDatabase firebaseDatabase = FirebaseDatabase.getInstance();
//        DatabaseReference myRef = firebaseDatabase.getReference(firebaseAuth.getUid());
//
//        FeesProfile feesProfile = new FeesProfile(pname, pmatric, amount, rnumber);
//        myRef.setValue(feesProfile);
//    }
}
