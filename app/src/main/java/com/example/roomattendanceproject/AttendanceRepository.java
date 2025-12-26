package com.example.roomattendanceproject;

import android.app.Application;
import androidx.lifecycle.LiveData;
import java.util.List;

public class AttendanceRepository {

    private AttendanceDao mAttendanceDao;
    private LiveData<List<Attendance>> mAllAttendance;
    AttendanceRepository(Application application) {
        AttendanceRoomDatabase db = AttendanceRoomDatabase.getDatabase(application);
        mAttendanceDao = db.attendanceDao();
        mAllAttendance = mAttendanceDao.getAllAttendance();
    }
    LiveData<List<Attendance>> getAllAttendance() {
        return mAllAttendance;
    }
    void insert(Attendance attendance) {
        AttendanceRoomDatabase.databaseWriteExecutor.execute(() -> {
            mAttendanceDao.insert(attendance);
        });
    }
}
