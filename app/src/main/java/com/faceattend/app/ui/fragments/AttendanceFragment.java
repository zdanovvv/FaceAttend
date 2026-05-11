package com.faceattend.app.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import com.faceattend.app.databinding.FragmentAttendanceBinding;

public class AttendanceFragment extends Fragment {

    private FragmentAttendanceBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentAttendanceBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.btnBack.setOnClickListener(v -> Navigation.findNavController(v).navigateUp());

        binding.btnStartScan.setOnClickListener(v -> startScanningSimulation());
    }

    private void startScanningSimulation() {
        binding.btnStartScan.setEnabled(false);
        binding.tvStatus.setText("BIOMETRIC SCANNING...");

        // Start Lottie animation
        binding.scanAnimation.playAnimation();

        // Simulate success after 4 seconds
        binding.getRoot().postDelayed(() -> {
            if (isAdded()) {
                binding.scanAnimation.cancelAnimation();
                binding.tvStatus.setText("BIOMETRIC VERIFIED");
                Toast.makeText(getContext(), "Attendance Recorded!", Toast.LENGTH_SHORT).show();
                Navigation.findNavController(binding.getRoot()).navigateUp();
            }
        }, 4000);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}