package com.example.viewmodellivedatademoenrichi;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

public class MainActivity extends AppCompatActivity {

    private CounterViewModel nia_vm;
    private TextView nia_txtDisplay;
    private Button nia_btnPlus, nia_btnMinus, nia_btnClr;

    @Override
    protected void onCreate(Bundle nia_state) {
        super.onCreate(nia_state);
        setContentView(R.layout.activity_main);

        nia_txtDisplay = findViewById(R.id.nia_txtDisplay);
        nia_btnPlus = findViewById(R.id.nia_btnPlus);
        nia_btnMinus = findViewById(R.id.nia_btnMinus);
        nia_btnClr = findViewById(R.id.nia_btnClr);

        nia_vm = new ViewModelProvider(this).get(CounterViewModel.class);

        nia_vm.getCount().observe(this, new Observer<Integer>() {
            @Override
            public void onChanged(Integer nia_updatedVal) {
                nia_txtDisplay.setText(String.valueOf(nia_updatedVal));
            }
        });

        nia_btnPlus.setOnClickListener(nia_view -> nia_vm.increment());
        nia_btnMinus.setOnClickListener(nia_view -> nia_vm.decrement());
        nia_btnClr.setOnClickListener(nia_view -> nia_vm.reset());
    }
}