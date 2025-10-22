package com.aregbesolamuhammad.customproject;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class GameViewModel extends ViewModel {
    public final MutableLiveData<Integer> highScore = new MutableLiveData<>(0);
}
    