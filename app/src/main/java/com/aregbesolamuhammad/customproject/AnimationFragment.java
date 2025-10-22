package com.aregbesolamuhammad.customproject;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;


public class AnimationFragment extends Fragment {

    private GameViewModel gameViewModel;
    private TextView highScoreTextView;

    /**
     * It is a best practice for Fragments to have a public, empty constructor.
     * The Android Framework uses this constructor when recreating the fragment
     * (e.g., after screen rotation).
     */
    public AnimationFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_animation, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        highScoreTextView = view.findViewById(R.id.textView);
        gameViewModel = new ViewModelProvider(requireActivity()).get(GameViewModel.class);
        updateHighScoreText(gameViewModel.highScore.getValue());
        gameViewModel.highScore.observe(getViewLifecycleOwner(), newHighScore -> {
            updateHighScoreText(newHighScore);
        });
    }

    private void updateHighScoreText(@Nullable Integer score) {
        int currentScore = (score != null) ? score : 0;
        highScoreTextView.setText("High score: " + currentScore);
    }
}
