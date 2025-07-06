package com.atmm.unichatbot;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

public class VerityEmailBottenSheet extends BottomSheetDialogFragment   {
    private Button verifyButten;
    private EditText pin1, pin2, pin3, pin4;

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState){

        View view = inflater.inflate(R.layout.acctive_menu, container, false);
        pin1 = view.findViewById(R.id.pin1);
        pin2 = view.findViewById(R.id.pin2);
        pin3 = view.findViewById(R.id.pin3);
        pin4 = view.findViewById(R.id.pin4);
        SetPins();
        verifyButten = view.findViewById(R.id.verify_send_button);
        verifyButten.setOnClickListener(v -> verifyButton());

return view;
    }

    private void SetPins() {
        pin1.addTextChangedListener(new PinTextWatcher(pin1, pin2));
        pin2.addTextChangedListener(new PinTextWatcher(pin2, pin3));
        pin3.addTextChangedListener(new PinTextWatcher(pin3, pin4));
        pin4.addTextChangedListener(new PinTextWatcher(pin4, null));
    }

    private void verifyButton() {
        String pin = pin1.getText().toString() + pin2.getText().toString() + pin3.getText().toString() + pin4.getText().toString();
        Intent intent = new Intent(getActivity(), ResetPass .class);
        startActivity(intent);
        dismiss();
        ;}

    }

