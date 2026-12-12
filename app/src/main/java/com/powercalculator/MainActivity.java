package com.powercalculator;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.WindowInsets;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;
import android.widget.*;
import android.text.InputType;
import java.util.Locale;

public class MainActivity extends Activity {

    private final int BG = Color.rgb(24, 28, 38);
    private final int PANEL = Color.rgb(39, 46, 60);
    private final int FIELD_BG = Color.rgb(25, 31, 43);
    private final int BORDER = Color.rgb(91, 108, 132);
    private final int GREEN = Color.rgb(65, 220, 145);
    private final int WHITE = Color.WHITE;
    private final int MUTED = Color.rgb(170, 180, 195);

    private LinearLayout content;

    private int dp(float value) {
        return (int) (value * getResources()
                .getDisplayMetrics().density + 0.5f);
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);
        getWindow().setSoftInputMode(
                android.view.WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);

        showPage(0);
    }

    private GradientDrawable shape(int color, int stroke) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(12));
        if (stroke != 0) {
            d.setStroke(dp(1), stroke);
        }
        return d;
    }

    private GradientDrawable shape(int color) {
        return shape(color, 0);
    }

    private TextView text(String value, int size,
                          int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setTypeface(null, bold ? Typeface.BOLD : Typeface.NORMAL);
        return t;
    }

    private void gap(LinearLayout parent, int height) {
        View v = new View(this);
        parent.addView(v, new LinearLayout.LayoutParams(
                1, dp(height)));
    }

    private EditText field(String hint) {
        EditText e = new EditText(this);

        e.setSingleLine(true);
        e.setHint(hint);
        e.setTextColor(WHITE);
        e.setHintTextColor(MUTED);
        e.setTextSize(17);
        e.setInputType(InputType.TYPE_CLASS_NUMBER |
                InputType.TYPE_NUMBER_FLAG_DECIMAL |
                InputType.TYPE_NUMBER_FLAG_SIGNED);
        e.setImeOptions(EditorInfo.IME_ACTION_NEXT);
        e.setPadding(dp(14), 0, dp(14), 0);
        e.setBackground(shape(FIELD_BG, BORDER));
        e.setMinHeight(dp(54));

        LinearLayout.LayoutParams lp =
                new LinearLayout.LayoutParams(
                        -1, dp(54));

        lp.bottomMargin = dp(12);
        e.setLayoutParams(lp);

        return e;
    }

    private Button button(String value) {
        Button b = new Button(this);

        b.setText(value);
        b.setAllCaps(false);
        b.setTextSize(16);
        b.setTextColor(Color.rgb(10, 30, 20));
        b.setTypeface(null, Typeface.BOLD);
        b.setBackground(shape(GREEN));
        b.setMinHeight(dp(54));
        b.setPadding(dp(10), 0, dp(10), 0);

        LinearLayout.LayoutParams lp =
                new LinearLayout.LayoutParams(
                        -1, dp(56));

        lp.topMargin = dp(4);
        lp.bottomMargin = dp(8);
        b.setLayoutParams(lp);

        return b;
    }

    private double number(EditText e) {
        return Double.parseDouble(
                e.getText().toString()
                        .trim().replace(',', '.'));
    }

    private String format(double value) {
        return String.format(Locale.US, "%.2f", value);
    }

    private void subheading(LinearLayout box, String value) {
        TextView t = text(value, 17, WHITE, true);

        LinearLayout.LayoutParams lp =
                new LinearLayout.LayoutParams(-1, -2);

        lp.topMargin = dp(8);
        lp.bottomMargin = dp(12);

        box.addView(t, lp);
    }

    private LinearLayout section(String title) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(15), dp(14), dp(15), dp(14));
        card.setBackground(shape(PANEL));

        LinearLayout.LayoutParams lp =
                new LinearLayout.LayoutParams(-1, -2);

        lp.bottomMargin = dp(18);

        content.addView(card, lp);

        TextView heading = text(title, 19, WHITE, true);
        heading.setPadding(0, 0, 0, dp(12));

        card.addView(heading);

        return card;
    }

    private TextView result() {
        TextView r = text("Результат появится здесь",
                19, GREEN, true);

        r.setGravity(Gravity.CENTER);
        r.setPadding(dp(8), dp(12), dp(8), dp(12));
        r.setBackground(shape(FIELD_BG, GREEN));
        r.setMinHeight(dp(58));

        LinearLayout.LayoutParams lp =
                new LinearLayout.LayoutParams(-1, -2);

        lp.topMargin = dp(8);

        r.setLayoutParams(lp);

        return r;
    }

    private Button tabButton(String value, boolean selected) {
        Button b = new Button(this);

        b.setText(value);
        b.setAllCaps(false);
        b.setTextSize(16);
        b.setTypeface(null, Typeface.BOLD);
        b.setTextColor(selected ? BG : WHITE);
        b.setBackground(shape(selected ? GREEN : PANEL));

        return b;
    }

    private void showPage(int page) {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(BG);
        root.setPadding(dp(10), dp(8), dp(10), 0);

        TextView title = text(
                "⚡ POWER CALCULATOR", 23, WHITE, true);

        title.setGravity(Gravity.CENTER);
        title.setPadding(0, dp(10), 0, dp(14));

        root.addView(title);

        LinearLayout tabs = new LinearLayout(this);
        tabs.setOrientation(LinearLayout.HORIZONTAL);

        Button dc = tabButton("DC", page == 0);
        Button ac = tabButton("AC", page == 1);

        LinearLayout.LayoutParams tabLP =
                new LinearLayout.LayoutParams(0, dp(48), 1);

        tabLP.setMargins(dp(3), 0, dp(3), dp(10));

        tabs.addView(dc, tabLP);
        tabs.addView(ac, new LinearLayout.LayoutParams(
                0, dp(48), 1));

        root.addView(tabs);

        dc.setOnClickListener(v -> showPage(0));
        ac.setOnClickListener(v -> showPage(1));

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(false);

        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(5), dp(8), dp(5), dp(15));

        if (page == 0) {
            addDC();
        } else {
            addAC();
        }

        scroll.addView(content);

        root.addView(scroll,
                new LinearLayout.LayoutParams(-1, 0, 1));

        TextView footer = text(
                "Версия 1.6  |  Автор: remzonakrd",
                13, MUTED, false);

        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, dp(10), 0, dp(12));

        root.addView(footer);

        setContentView(root);

        // Учитываем системные отступы Android
        root.setOnApplyWindowInsetsListener((v, insets) -> {
            v.setPadding(
                    dp(10),
                    dp(8) + insets.getSystemWindowInsetTop(),
                    dp(10),
                    insets.getSystemWindowInsetBottom()
            );
            return insets;
        });
    }

    private void addDC() {

        // Первый расчёт: ток
        LinearLayout card1 = section("ПОСТОЯННЫЙ ТОК (DC)");

        subheading(card1, "Напряжение + мощность = ток");

        EditText voltage = field("Напряжение (В)");
        EditText power = field("Мощность (Вт)");

        TextView answer = result();
        Button calculate = button("РАССЧИТАТЬ АМПЕРЫ");

        card1.addView(voltage);
        card1.addView(power);
        card1.addView(calculate);
        card1.addView(answer);

        calculate.setOnClickListener(v -> {
            try {
                double u = number(voltage);
                double p = number(power);

                if (u <= 0 || p < 0 ||
                        Double.isNaN(u) || Double.isNaN(p) ||
                        Double.isInfinite(u) || Double.isInfinite(p)) {
                    throw new Exception();
                }

                answer.setText(format(p / u) + " А");

            } catch (Exception e) {
                answer.setText("Проверьте введённые значения");
            }
        });

        // Второй расчёт: мощность
        LinearLayout card2 = section("РАСЧЁТ МОЩНОСТИ");

        subheading(card2, "Напряжение + ток = мощность");

        EditText voltage2 = field("Напряжение (В)");
        EditText current = field("Ток (А)");

        TextView answer2 = result();
        Button calculate2 = button("РАССЧИТАТЬ ВАТТЫ");

        card2.addView(voltage2);
        card2.addView(current);
        card2.addView(calculate2);
        card2.addView(answer2);

        calculate2.setOnClickListener(v -> {
            try {
                double u = number(voltage2);
                double i = number(current);

                if (u <= 0 || i < 0 ||
                        Double.isNaN(u) || Double.isNaN(i) ||
                        Double.isInfinite(u) || Double.isInfinite(i)) {
                    throw new Exception();
                }

                answer2.setText(format(u * i) + " Вт");

            } catch (Exception e) {
                answer2.setText("Проверьте введённые значения");
            }
        });
    }

    private void addAC() {

        LinearLayout card1 = section("ПЕРЕМЕННЫЙ ТОК (AC)");

        subheading(card1, "Тип электрической сети");

        Spinner network = new Spinner(this);

        String[] types = {
                "Однофазная сеть",
                "Трёхфазная сеть"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                types);

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        network.setAdapter(adapter);
        network.setBackground(shape(FIELD_BG, BORDER));

        LinearLayout.LayoutParams spinnerLP =
                new LinearLayout.LayoutParams(-1, dp(52));

        spinnerLP.bottomMargin = dp(15);

        card1.addView(network, spinnerLP);

        subheading(card1, "Напряжение + мощность = ток");

        EditText voltage = field("Напряжение (В)");
        EditText power = field("Активная мощность (Вт)");
        EditText cos = field("Коэффициент мощности cos φ");
        cos.setText("0.90");

        TextView answer = result();
        Button calculate = button("РАССЧИТАТЬ АМПЕРЫ");

        card1.addView(voltage);
        card1.addView(power);
        card1.addView(cos);
        TextView cosHint1 = text("Если cos φ неизвестен, можно оставить 0,90.", 12, MUTED, false);
        cosHint1.setPadding(dp(2), 0, dp(2), dp(8));
        card1.addView(cosHint1);
        card1.addView(calculate);
        card1.addView(answer);

        calculate.setOnClickListener(v -> {
            try {
                double u = number(voltage);
                double p = number(power);
                double c = number(cos);

                if (u <= 0 || p < 0 || c <= 0 || c > 1 ||
                        Double.isNaN(u) || Double.isNaN(p) ||
                        Double.isNaN(c) ||
                        Double.isInfinite(u) ||
                        Double.isInfinite(p) ||
                        Double.isInfinite(c)) {
                    throw new Exception();
                }

                double factor =
                        network.getSelectedItemPosition() == 0
                        ? u : Math.sqrt(3) * u;

                answer.setText(
                        format(p / (factor * c)) + " А");

            } catch (Exception e) {
                answer.setText("Проверьте значения и cos φ");
            }
        });

        // Расчёт мощности
        LinearLayout card2 = section("РАСЧЁТ МОЩНОСТИ AC");

        subheading(card2, "Напряжение + ток = мощность");

        EditText voltage2 = field("Напряжение (В)");
        EditText current = field("Ток (А)");
        EditText cos2 = field("Коэффициент мощности cos φ");
        cos2.setText("0.90");

        TextView answer2 = result();
        Button calculate2 = button("РАССЧИТАТЬ ВАТТЫ");

        card2.addView(voltage2);
        card2.addView(current);
        card2.addView(cos2);
        TextView cosHint2 = text("Если cos φ неизвестен, можно оставить 0,90.", 12, MUTED, false);
        cosHint2.setPadding(dp(2), 0, dp(2), dp(8));
        card2.addView(cosHint2);
        card2.addView(calculate2);
        card2.addView(answer2);

        calculate2.setOnClickListener(v -> {
            try {
                double u = number(voltage2);
                double i = number(current);
                double c = number(cos2);

                if (u <= 0 || i < 0 || c <= 0 || c > 1 ||
                        Double.isNaN(u) || Double.isNaN(i) ||
                        Double.isNaN(c) ||
                        Double.isInfinite(u) ||
                        Double.isInfinite(i) ||
                        Double.isInfinite(c)) {
                    throw new Exception();
                }

                double factor =
                        network.getSelectedItemPosition() == 0
                        ? u : Math.sqrt(3) * u;

                answer2.setText(
                        format(factor * i * c) + " Вт");

            } catch (Exception e) {
                answer2.setText("Проверьте значения и cos φ");
            }
        });
    }
}
