package com.some_feeling.class31;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText edtext1, edtext2;
    Button button;
    TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edtext1 = findViewById(R.id.editTextNumber);
        edtext2 = findViewById(R.id.editTextNumber2);
        button = findViewById(R.id.button);
        textView = findViewById(R.id.textView);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                textView.setText("leep year; \n");

                int loar = Integer.parseInt(edtext1.getText().toString());
                int high = Integer.parseInt(edtext2.getText().toString());

                for (int year=loar; year<=high; year++){

                    if((year%400==0) || (year%4==0 && year%100!=0)){

                        textView.append(" "+year);

                    }


                }





            }
        });




    }
}