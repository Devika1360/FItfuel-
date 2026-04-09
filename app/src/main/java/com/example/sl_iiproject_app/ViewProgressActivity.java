package com.example.sl_iiproject_app;

import android.database.Cursor;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ViewProgressActivity extends AppCompatActivity {

    private RecyclerView rvWorkouts;
    private WorkoutAdapter adapter;
    private List<Workout> workoutList;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_progress);

        rvWorkouts = findViewById(R.id.rvWorkouts);
        rvWorkouts.setLayoutManager(new LinearLayoutManager(this));

        dbHelper = new DatabaseHelper(this);
        workoutList = new ArrayList<>();

        loadWorkouts();

        adapter = new WorkoutAdapter(workoutList);
        rvWorkouts.setAdapter(adapter);
    }

    private void loadWorkouts() {
        Cursor cursor = dbHelper.getAllData();
        if (cursor.getCount() == 0) {
            return;
        }

        while (cursor.moveToNext()) {
            String exercise = cursor.getString(1);
            int sets = cursor.getInt(2);
            int reps = cursor.getInt(3);
            double weight = cursor.getDouble(4);
            workoutList.add(new Workout(exercise, sets, reps, weight));
        }
        cursor.close();
    }
}