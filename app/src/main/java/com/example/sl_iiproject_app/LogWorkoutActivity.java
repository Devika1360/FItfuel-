package com.example.sl_iiproject_app;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;

public class LogWorkoutActivity extends AppCompatActivity {

    private TextInputEditText etExercise, etSets, etReps, etWeight;
    private Button btnLog;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_log_workout);

        dbHelper = new DatabaseHelper(this);

        etExercise = findViewById(R.id.etExercise);
        etSets = findViewById(R.id.etSets);
        etReps = findViewById(R.id.etReps);
        etWeight = findViewById(R.id.etWeight);
        btnLog = findViewById(R.id.btnLog);

        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                checkInputs();
            }
            @Override
            public void afterTextChanged(Editable s) {}
        };

        etExercise.addTextChangedListener(textWatcher);
        etSets.addTextChangedListener(textWatcher);
        etReps.addTextChangedListener(textWatcher);
        etWeight.addTextChangedListener(textWatcher);

        btnLog.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveWorkout();
            }
        });
    }

    private void checkInputs() {
        String exercise = etExercise.getText().toString().trim();
        String sets = etSets.getText().toString().trim();
        String reps = etReps.getText().toString().trim();
        String weight = etWeight.getText().toString().trim();

        btnLog.setEnabled(!exercise.isEmpty() && !sets.isEmpty() && !reps.isEmpty() && !weight.isEmpty());
    }

    private void saveWorkout() {
        String exercise = etExercise.getText().toString().trim();
        String sets = etSets.getText().toString().trim();
        String reps = etReps.getText().toString().trim();
        String weight = etWeight.getText().toString().trim();

        boolean isInserted = dbHelper.insertData(exercise, sets, reps, weight);

        if (isInserted) {
            Toast.makeText(this, "Workout Logged!", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Error logging workout", Toast.LENGTH_SHORT).show();
        }
    }
}