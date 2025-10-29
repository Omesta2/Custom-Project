package com.aregbesolamuhammad.customproject;

import android.content.Context;
import android.media.MediaPlayer;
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
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import java.util.ArrayList;
import java.util.List;

public class PlayFragment extends Fragment {
    Vibrator vibrator;
    private List<String> playerInputList;
    private List<String> computerInputList;
    private GridLayout gameLayout;
    private LinearLayout mainLayout, lossLayout;
    private GameViewModel gameViewModel;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_play, container, false);
    }

    @Override
    public void onViewCreated(android.view.View view, Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);
        gameViewModel = new ViewModelProvider(requireActivity()).get(GameViewModel.class);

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

            flashButton((Button) v);
            String clickedColor = v.getTag().toString();
            if (checkColor(clickedColor)) {
                playerInputList.add(clickedColor);
                playMusicByColor(clickedColor);

                if (playerInputList.size() == computerInputList.size()) {
                    triggerVibration();
                    new Handler(Looper.getMainLooper()).postDelayed(() -> {
                        startNewRound();
                    }, 500);
                }
            } else {
                triggerVibration();
                int finalScore = computerInputList.size() - 1;
                TextView scoreTextView = getView().findViewById(R.id.textView);
                scoreTextView.setText("Score: " + finalScore);
                if (finalScore > gameViewModel.highScore.getValue()) {
                    gameViewModel.UpdateHighScore(finalScore);
                }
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
        long delay = 700;

        for (int i = 0; i < computerInputList.size(); i++) {
            final int index = i;
            handler.postDelayed(() -> {
                Button buttonToFlash = findButtonByColor(computerInputList.get(index));
                playMusicByColor(computerInputList.get(index));
                if (buttonToFlash != null) {
                    flashButton(buttonToFlash);
                }
                if (index == computerInputList.size() - 1) {
                    handler.postDelayed(() -> setButtonsEnabled(true), 400);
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

    private void flashButton(Button button) {
        Handler handler = new Handler(Looper.getMainLooper());
        button.setAlpha(0.3f);
        handler.postDelayed(() -> button.setAlpha(1.0f), 500);
    }

    private Button findButtonByColor(String colorTag) {
        View view = getView();
        if (view == null) return null;
        else if(colorTag.equals("red"))
                return view.findViewById(R.id.redButton);
        else if(colorTag.equals("yellow"))
                return view.findViewById(R.id.yellowButton);
        else if(colorTag.equals("green"))
                return view.findViewById(R.id.greenButton);
        else if(colorTag.equals("blue"))
                return view.findViewById(R.id.blueButton);
        else
                return null;
        }


    public void playMusicByColor(String color) {
        if (color == null) {
            return;
        }

        MediaPlayer mp = null;
        switch (color) {
            case "red":
                mp = MediaPlayer.create(getContext(), R.raw.door);
                break;
            case "yellow":
                mp = MediaPlayer.create(getContext(), R.raw.re);
                break;
            case "green":
                mp = MediaPlayer.create(getContext(), R.raw.mi);
                break;
            case "blue":
                mp = MediaPlayer.create(getContext(), R.raw.fa);
                break;
        }

        if (mp != null) {
            mp.start();
            mp.setOnCompletionListener(mediaPlayer -> mediaPlayer.release());
        }
    }



}
