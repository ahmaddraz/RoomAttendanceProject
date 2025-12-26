package com.example.roomattendanceproject;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import java.util.List;

public class AttendanceViewModel extends AndroidViewModel {

    private AttendanceRepository mRepository;
    private final LiveData<List<Attendance>> mAllAttendance;

    public AttendanceViewModel(Application application) {
        super(application);
        mRepository = new AttendanceRepository(application);
        mAllAttendance = mRepository.getAllAttendance();
    }

    public LiveData<List<Attendance>> getAllAttendance() {
        return mAllAttendance;
    }
    public void insert(Attendance attendance) {
        mRepository.insert(attendance);
    }
}