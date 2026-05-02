package com.example.viewmodellivedatademoenrichi;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class CounterViewModel extends ViewModel {

    private final MutableLiveData<Integer> nia_countState = new MutableLiveData<>();

    public CounterViewModel() {
        nia_countState.setValue(0);
    }

    public void increment() {
        Integer nia_val = nia_countState.getValue();
        if (nia_val != null) {
            nia_countState.setValue(nia_val + 1);
        }
    }

    public void decrement() {
        Integer nia_val = nia_countState.getValue();
        if (nia_val != null) {
            nia_countState.setValue(nia_val - 1);
        }
    }

    public void reset() {
        nia_countState.setValue(0);
    }

    public LiveData<Integer> getCount() {
        return nia_countState;
    }
}