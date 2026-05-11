package com.faceattend.app.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.faceattend.app.data.models.AttendanceRecord;
import com.faceattend.app.databinding.FragmentHistoryBinding;
import com.faceattend.app.ui.adapters.HistoryAdapter;
import java.util.ArrayList;
import java.util.List;

public class HistoryFragment extends Fragment {

    private FragmentHistoryBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentHistoryBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.rvHistory.setLayoutManager(new LinearLayoutManager(getContext()));
        
        List<AttendanceRecord> dummyData = new ArrayList<>();
        dummyData.add(new AttendanceRecord("1", "Check In", "11 May 2026, 08:45 AM", "Success"));
        dummyData.add(new AttendanceRecord("2", "Check Out", "10 May 2026, 05:15 PM", "Success"));
        dummyData.add(new AttendanceRecord("3", "Check In", "10 May 2026, 08:30 AM", "Success"));
        dummyData.add(new AttendanceRecord("4", "Check In", "09 May 2026, 09:05 AM", "Late"));
        dummyData.add(new AttendanceRecord("5", "Check Out", "08 May 2026, 05:00 PM", "Success"));

        HistoryAdapter adapter = new HistoryAdapter(dummyData);
        binding.rvHistory.setAdapter(adapter);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}