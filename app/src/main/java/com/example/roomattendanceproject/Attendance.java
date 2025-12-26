package com.example.roomattendanceproject;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "attendance_table")
public class Attendance {

    @PrimaryKey(autoGenerate = true)
    private int id;

    @NonNull
    @ColumnInfo(name = "person_name")
    private String mName;

    @ColumnInfo(name = "add_date")
    private String mDate;

    // Constructor
    public Attendance(@NonNull String name, String date) {
        this.mName = name;
        this.mDate = date;
    }


    public int getId() { return id; }
    public String getName() { return mName; }
    public String getDate() { return mDate; }
    public void setId(int id) { this.id = id; }
}