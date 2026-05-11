package com.faceattend.app.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import com.faceattend.app.R;
import com.faceattend.app.databinding.FragmentHomeBinding;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.btnCheckIn.setOnClickListener(v -> 
            Navigation.findNavController(v).navigate(R.id.action_home_to_attendance));
            
        binding.btnCheckOut.setOnClickListener(v -> 
            Navigation.findNavController(v).navigate(R.id.action_home_to_attendance));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}