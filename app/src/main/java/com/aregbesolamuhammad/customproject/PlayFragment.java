package com.aregbesolamuhammad.customproject;

import static androidx.core.content.ContextCompat.getSystemService;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;
import java.util.List;

public class PlayFragment extends Fragment {
    Vibrator vibrator;
    private List<String> playerInputList;
    private List<String> computerInputList;
    private GridLayout gameLayout;
    private LinearLayout mainLayout, lossLayout;

    @Override
    public View onCreateView( LayoutInflater inflater,  ViewGroup container,
                              Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_play, container, false);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);
        vibrator = (Vibrator) getActivity().getSystemService(Context.VIBRATOR_SERVICE);
        playerInputList = new ArrayList<>();
        computerInputList = new ArrayList<>();
        gameLayout = view.findViewById(R.id.buttonLayout);
        mainLayout = view.findViewById(R.id.main);
        lossLayout = view.findViewById(R.id.loss);
        Button redButton = view.findViewById(R.id.redButton);
        Button yellowButton = view.findViewById(R.id.yellowButton);
        Button greenButton = view.findViewById(R.id.greenButton);
        Button blueButton = view.findViewById(R.id.blueButton);
        redButton.setTag("red");
        yellowButton.setTag("yellow");
        greenButton.setTag("green");
        blueButton.setTag("blue");
        Action action = new Action();
        redButton.setOnClickListener(action);
        yellowButton.setOnClickListener(action);
        greenButton.setOnClickListener(action);
        blueButton.setOnClickListener(action);
        gameLayout.setVisibility(View.INVISIBLE);
        lossLayout.setVisibility(View.INVISIBLE);
        Button playButton = view.findViewById(R.id.playButton);
        Button resetButton = view.findViewById(R.id.resetButton);
        playButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                gameLayout.setVisibility(View.VISIBLE);
                mainLayout.setVisibility(View.INVISIBLE);
                startNewRound();
            }
        });
        resetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                gameLayout.setVisibility(View.VISIBLE);
                lossLayout.setVisibility(View.INVISIBLE);
                restartGame();
            }
        });

    }

    private void startNewRound() {
        setButtonsEnabled(false);
        playerInputList.clear();
        addColor();
        runThroughColors();
    }

    private void restartGame() {
        computerInputList.clear();
        startNewRound();
    }


    private void addColor() {
        String[] colors = {"red", "yellow", "green", "blue"};
        int number = (int) (Math.random() * 4);
        computerInputList.add(colors[number]);
    }

    private boolean checkColor(String color) {
        int currentIndex = playerInputList.size();
        return color.equals(computerInputList.get(currentIndex));
    }
    private class Action implements View.OnClickListener {
        @Override
        public void onClick(View v) {
            String clickedColor = v.getTag().toString();
            if (checkColor(clickedColor)) {
                playerInputList.add(clickedColor);
                if (playerInputList.size() == computerInputList.size()) {
                    triggerVibration();
                    startNewRound();
                }

            } else {
                triggerVibration();
                gameLayout.setVisibility(View.INVISIBLE);
                lossLayout.setVisibility(View.VISIBLE);
            }
        }
    }
    private void triggerVibration() {
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            vibrator.vibrate(VibrationEffect.createOneShot(500, VibrationEffect.DEFAULT_AMPLITUDE));
        } else {
            vibrator.vibrate(500);
        }
    }

    public void runThroughColors() {
        setButtonsEnabled(false);
        Handler handler = new Handler(Looper.getMainLooper());
        long delay = 500;

        for (int i = 0; i < computerInputList.size(); i++) {
            final int index = i;
            handler.postDelayed(() -> {
                if (getContext() != null) {
                    Toast.makeText(getContext(), computerInputList.get(index).toUpperCase(), Toast.LENGTH_SHORT).show();
                }
                if (index == computerInputList.size() - 1) {
                    setButtonsEnabled(true);
                }
            }, delay * (i + 1));
        }
    }

    private void setButtonsEnabled(boolean enabled) {
        View view = getView();
        if (view != null) {
            view.findViewById(R.id.redButton).setEnabled(enabled);
            view.findViewById(R.id.yellowButton).setEnabled(enabled);
            view.findViewById(R.id.greenButton).setEnabled(enabled);
            view.findViewById(R.id.blueButton).setEnabled(enabled);
        }
    }
}
