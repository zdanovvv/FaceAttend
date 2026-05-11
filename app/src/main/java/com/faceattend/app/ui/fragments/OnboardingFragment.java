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
import com.faceattend.app.databinding.FragmentOnboardingBinding;

public class OnboardingFragment extends Fragment {

    private FragmentOnboardingBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentOnboardingBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.btnNext.setOnClickListener(v -> 
            Navigation.findNavController(view).navigate(R.id.action_onboarding_to_login));
            
        binding.btnSkip.setOnClickListener(v -> 
            Navigation.findNavController(view).navigate(R.id.action_onboarding_to_login));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}