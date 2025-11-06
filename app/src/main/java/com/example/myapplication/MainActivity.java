package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.QuickContactBadge;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

   EditText userN,userA,userC,userM;
   Button saveData,readData;
   TextView save;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        userN=findViewById(R.id.userName);
        userA=findViewById(R.id.userAge);
        userC=findViewById(R.id.userCity);
        userM=findViewById(R.id.userMobile);
        save=findViewById(R.id.showData);
        saveData=findViewById(R.id.save);
        readData=findViewById(R.id.read);


        saveData.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SharedPreferences sh=getSharedPreferences("Share",MODE_PRIVATE);
                SharedPreferences.Editor editor=sh.edit();
                editor.putString("Name",userN.getText().toString());
                editor.putInt("Age",Integer.parseInt(userA.getText().toString()));
                editor.putString("City",userC.getText().toString());
                editor.putString("Mobile",userM.getText().toString());
                editor.commit();
            }
        });
        readData.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SharedPreferences sharedPreferences = getSharedPreferences("Share",MODE_PRIVATE);
                String name=sharedPreferences.getString("Name","");
                int age=sharedPreferences.getInt("Age",0);
                String city=sharedPreferences.getString("City","");
                String mobile=sharedPreferences.getString("Mobile","");

                save.setText(name+"\n "+age+"\n"+city+"\n"+mobile);
            }
        });
    }
}