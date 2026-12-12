
package com.powercalculator;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;
import android.text.InputType;
import java.util.Locale;

public class MainActivity extends Activity {

    private final int BG = Color.rgb(24, 28, 38);
    private final int PANEL = Color.rgb(39, 46, 60);
    private final int GREEN = Color.rgb(65, 220, 145);
    private final int WHITE = Color.WHITE;
    private final int MUTED = Color.rgb(170, 180, 195);
    private LinearLayout content;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);
        showPage(0);
    }

    private GradientDrawable shape(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(12);
        return d;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setTypeface(null, bold ? Typeface.BOLD : Typeface.NORMAL);
        t.setPadding(0, 8, 0, 8);
        return t;
    }

    private EditText field(String hint) {
        EditText e = new EditText(this);
        e.setSingleLine(true);
        e.setHint(hint);
        e.setTextColor(WHITE);
        e.setHintTextColor(MUTED);
        e.setTextSize(17);
        e.setInputType(InputType.TYPE_CLASS_NUMBER |
                InputType.TYPE_NUMBER_FLAG_DECIMAL);
        e.setPadding(14, 0, 14, 0);
        e.setBackground(shape(PANEL));

        LinearLayout.LayoutParams lp =
                new LinearLayout.LayoutParams(-1, 52);
        lp.bottomMargin = 8;
        e.setLayoutParams(lp);
        return e;
    }

    private Button button(String value) {
        Button b = new Button(this);
        b.setText(value);
        b.setAllCaps(false);
        b.setTextColor(Color.rgb(10, 30, 20));
        b.setTypeface(null, Typeface.BOLD);
        b.setBackground(shape(GREEN));
        return b;
    }

    private double number(EditText e) {
        return Double.parseDouble(
                e.getText().toString().trim().replace(',', '.'));
    }

    private String format(double value) {
        return String.format(Locale.US, "%.2f", value);
    }

    private void heading(String value) {
        content.addView(text(value, 18, WHITE, true));
    }

    private TextView result() {
        TextView r = text("Результат появится здесь", 21, GREEN, true);
        r.setGravity(Gravity.CENTER);
        return r;
    }

    private void showPage(int page) {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(BG);

        TextView title = text("⚡ POWER CALCULATOR", 23, WHITE, true);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        LinearLayout tabs = new LinearLayout(this);
        Button dc = button("DC");
        Button ac = button("AC");
        tabs.addView(dc, new LinearLayout.LayoutParams(0, 48, 1));
        tabs.addView(ac, new LinearLayout.LayoutParams(0, 48, 1));
        root.addView(tabs);

        dc.setOnClickListener(v -> showPage(0));
        ac.setOnClickListener(v -> showPage(1));

        ScrollView scroll = new ScrollView(this);
        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(16, 5, 16, 5);

        if (page == 0) addDC();
        else addAC();

        scroll.addView(content);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));

        TextView footer = text(
                "Версия 1.4  |  Автор: remzonakrd", 13, MUTED, false);
        footer.setGravity(Gravity.CENTER);
        root.addView(footer);

        setContentView(root);
    }

    private void addDC() {
        heading("ПОСТОЯННЫЙ ТОК (DC)");
        heading("Напряжение + мощность = ток");

        EditText voltage = field("Напряжение (В)");
        EditText power = field("Мощность (Вт)");
        TextView answer = result();
        Button calculate = button("РАССЧИТАТЬ АМПЕРЫ");

        content.addView(voltage);
        content.addView(power);
        content.addView(calculate);
        content.addView(answer);

        calculate.setOnClickListener(v -> {
            try {
                double u = number(voltage);
                double p = number(power);
                if (u <= 0 || p < 0) throw new Exception();
                answer.setText(format(p / u) + " А");
            } catch (Exception e) {
                answer.setText("Проверьте введённые значения");
            }
        });

        heading("Напряжение + ток = мощность");

        EditText voltage2 = field("Напряжение (В)");
        EditText current = field("Ток (А)");
        TextView answer2 = result();
        Button calculate2 = button("РАССЧИТАТЬ ВАТТЫ");

        content.addView(voltage2);
        content.addView(current);
        content.addView(calculate2);
        content.addView(answer2);

        calculate2.setOnClickListener(v -> {
            try {
                double u = number(voltage2);
                double i = number(current);
                if (u <= 0 || i < 0) throw new Exception();
                answer2.setText(format(u * i) + " Вт");
            } catch (Exception e) {
                answer2.setText("Проверьте введённые значения");
            }
        });
    }

    private void addAC() {
        heading("ПЕРЕМЕННЫЙ ТОК (AC)");
        heading("Тип электрической сети");

        Spinner network = new Spinner(this);
        String[] types = {"Однофазная сеть", "Трёхфазная сеть"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, types);
        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);
        network.setAdapter(adapter);
        content.addView(network);

        heading("Напряжение + мощность = ток");

        EditText voltage = field("Напряжение (В)");
        EditText power = field("Активная мощность (Вт)");
        EditText cos = field("Коэффициент мощности cos φ");
        TextView answer = result();
        Button calculate = button("РАССЧИТАТЬ АМПЕРЫ");

        content.addView(voltage);
        content.addView(power);
        content.addView(cos);
        content.addView(calculate);
        content.addView(answer);

        calculate.setOnClickListener(v -> {
            try {
                double u = number(voltage);
                double p = number(power);
                double c = number(cos);
                if (u <= 0 || p < 0 || c <= 0 || c > 1)
                    throw new Exception();

                double factor = network.getSelectedItemPosition() == 0
                        ? u : Math.sqrt(3) * u;

                answer.setText(format(p / (factor * c)) + " А");
            } catch (Exception e) {
                answer.setText("Проверьте значения и cos φ");
            }
        });

        heading("Напряжение + ток = мощность");

        EditText voltage2 = field("Напряжение (В)");
        EditText current = field("Ток (А)");
        EditText cos2 = field("Коэффициент мощности cos φ");
        TextView answer2 = result();
        Button calculate2 = button("РАССЧИТАТЬ ВАТТЫ");

        content.addView(voltage2);
        content.addView(current);
        content.addView(cos2);
        content.addView(calculate2);
        content.addView(answer2);

        calculate2.setOnClickListener(v -> {
            try {
                double u = number(voltage2);
                double i = number(current);
                double c = number(cos2);
                if (u <= 0 || i < 0 || c <= 0 || c > 1)
                    throw new Exception();

                double factor = network.getSelectedItemPosition() == 0
                        ? u : Math.sqrt(3) * u;

                answer2.setText(format(factor * i * c) + " Вт");
            } catch (Exception e) {
                answer2.setText("Проверьте значения и cos φ");
            }
        });
    }
}
