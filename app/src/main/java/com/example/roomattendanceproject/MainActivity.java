package com.example.roomattendanceproject;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private AttendanceViewModel mAttendanceViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        RecyclerView recyclerView = findViewById(R.id.recyclerview);
        final AttendanceListAdapter adapter = new AttendanceListAdapter();
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        mAttendanceViewModel = new ViewModelProvider(this).get(AttendanceViewModel.class);

        mAttendanceViewModel.getAllAttendance().observe(this, attendances -> {
            adapter.setAttendanceList(attendances);
        });

        FloatingActionButton fab = findViewById(R.id.fab);
        fab.setOnClickListener(view -> showAddPersonDialog());
    }

    private void showAddPersonDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("إضافة اسم جديد");

        final EditText input = new EditText(this);
        input.setHint("اكتب الاسم هنا...");
        builder.setView(input);

        builder.setPositiveButton("إضافة", (dialog, which) -> {
            String name = input.getText().toString().trim();
            if (!name.isEmpty()) {
                String currentDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());

                Attendance attendance = new Attendance(name, currentDate);
                mAttendanceViewModel.insert(attendance);
                Toast.makeText(this, "تمت الإضافة بنجاح", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "يرجى كتابة اسم", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("إلغاء", (dialog, which) -> dialog.cancel());
        builder.show();
    }
}