package com.example.roomattendanceproject;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class AttendanceListAdapter extends RecyclerView.Adapter<AttendanceListAdapter.AttendanceViewHolder> {

    private List<Attendance> mAttendanceList = new ArrayList<>();

    @NonNull
    @Override
    public AttendanceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_attendance, parent, false);
        return new AttendanceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AttendanceViewHolder holder, int position) {
        Attendance current = mAttendanceList.get(position);
        holder.nameItemView.setText(current.getName());
        holder.dateItemView.setText(current.getDate());
    }

    @Override
    public int getItemCount() {
        return mAttendanceList.size();
    }

    public void setAttendanceList(List<Attendance> list) {
        this.mAttendanceList = list;
        notifyDataSetChanged();
    }

    class AttendanceViewHolder extends RecyclerView.ViewHolder {
        private final TextView nameItemView;
        private final TextView dateItemView;

        private AttendanceViewHolder(View itemView) {
            super(itemView);
            nameItemView = itemView.findViewById(R.id.textViewName);
            dateItemView = itemView.findViewById(R.id.textViewDate);
        }
    }
}