package com.aregbesolamuhammad.customproject;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel; // 1. Import AndroidViewModel
import androidx.lifecycle.MutableLiveData;

public class GameViewModel extends AndroidViewModel { // 2. Extend AndroidViewModel

    public final MutableLiveData<Integer> highScore;
    private final SharedPreferences sharedPreferences;
    private static final String PREF_FILE_NAME = "com.aregbesolamuhammad.customproject.game_prefs";
    private static final String KEY_HIGH_SCORE = "high_score_key";

    public GameViewModel(@NonNull Application application) {
        super(application);

        sharedPreferences = application.getSharedPreferences(PREF_FILE_NAME, Context.MODE_PRIVATE);
        int savedHighScore = sharedPreferences.getInt(KEY_HIGH_SCORE, 0);
        highScore = new MutableLiveData<>(savedHighScore);
    }

    public void UpdateHighScore(int newScore) {
        if (newScore > highScore.getValue()) {
            highScore.setValue(newScore);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putInt(KEY_HIGH_SCORE, newScore);
            editor.apply();
        }
    }
}
