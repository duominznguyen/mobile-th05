package com.duominz.ex04;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.duominz.ex04.R;

public class CalculatorFragment extends Fragment {

    private EditText editA, editB;
    private TextView txtResult;
    private Button btnPlus, btnMinus, btnMultiply, btnDivide;

    public interface OnCalculationListener {
        void onCalculationPerformed(String result);
    }

    private OnCalculationListener listener;

    public void setOnCalculationListener(OnCalculationListener listener) {
        this.listener = listener;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_calculator, container, false);

        editA = view.findViewById(R.id.editA);
        editB = view.findViewById(R.id.editB);
        txtResult = view.findViewById(R.id.txtResult);
        btnPlus = view.findViewById(R.id.btnPlus);
        btnMinus = view.findViewById(R.id.btnMinus);
        btnMultiply = view.findViewById(R.id.btnMultiply);
        btnDivide = view.findViewById(R.id.btnDivide);

        btnPlus.setOnClickListener(v -> calculate('+'));
        btnMinus.setOnClickListener(v -> calculate('-'));
        btnMultiply.setOnClickListener(v -> calculate('*'));
        btnDivide.setOnClickListener(v -> calculate('/'));

        return view;
    }

    private void calculate(char operator) {
        String strA = editA.getText().toString();
        String strB = editB.getText().toString();

        if (strA.isEmpty() || strB.isEmpty()) {
            Toast.makeText(getContext(), "Vui lòng nhập đầy đủ A và B", Toast.LENGTH_SHORT).show();
            return;
        }

        double a = Double.parseDouble(strA);
        double b = Double.parseDouble(strB);
        double res = 0;
        String resultString = "";

        switch (operator) {
            case '+':
                res = a + b;
                resultString = formatResult(a) + " + " + formatResult(b) + " = " + formatResult(res);
                break;
            case '-':
                res = a - b;
                resultString = formatResult(a) + " - " + formatResult(b) + " = " + formatResult(res);
                break;
            case '*':
                res = a * b;
                resultString = formatResult(a) + " * " + formatResult(b) + " = " + formatResult(res);
                break;
            case '/':
                if (b == 0) {
                    Toast.makeText(getContext(), "Không thể chia cho 0", Toast.LENGTH_SHORT).show();
                    return;
                }
                res = a / b;
                resultString = formatResult(a) + " / " + formatResult(b) + " = " + formatResult(res);
                break;
        }

        txtResult.setText(resultString);
        if (listener != null) {
            listener.onCalculationPerformed(resultString);
        }
    }

    private String formatResult(double d) {
        if (d == (long) d)
            return String.format("%d", (long) d);
        else
            return String.format("%s", d);
    }
}