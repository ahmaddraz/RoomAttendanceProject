package com.example.roomattendanceproject;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


@Database(entities = {Attendance.class}, version = 1, exportSchema = false)
public abstract class AttendanceRoomDatabase extends RoomDatabase {

    public abstract AttendanceDao attendanceDao();
    private static volatile AttendanceRoomDatabase INSTANCE;
    private static final int NUMBER_OF_THREADS = 4;

    static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    static AttendanceRoomDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AttendanceRoomDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    AttendanceRoomDatabase.class, "attendance_database")
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}