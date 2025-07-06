package com.atmm.unichatbot;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

public  class PinTextWatcher implements TextWatcher {
    private EditText currentPin, nextPin;

    public PinTextWatcher(EditText currentPin, EditText nextPin) {
        this.currentPin = currentPin;
        this.nextPin = nextPin;
    }

    @Override
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {


    }

    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {

    }

    @Override
    public void afterTextChanged(Editable s) {
        if (!s.toString().isEmpty()) {
            if (nextPin != null) {
                nextPin.requestFocus();
            }
        }
        else {
            if (currentPin != null) {
                currentPin.requestFocus();
            }
        }

    }
}
// fo to PinText ducont