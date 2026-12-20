package com.aber.keyboard;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import android.widget.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;

public class MainActivity extends Activity {
    LinearLayout root;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(25, 25, 25, 25);
        root.setBackgroundColor(Color.rgb(10, 10, 25));

        TextView title = new TextView(this);
        title.setText("3aber Keyboard");
        title.setTextSize(30);
        title.setTextColor(Color.CYAN);
        title.setGravity(Gravity.CENTER);
        title.setTypeface(null, Typeface.BOLD);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Your Smart Neon Keyboard");
        subtitle.setTextColor(Color.WHITE);
        subtitle.setTextSize(16);
        subtitle.setPadding(0, 10, 0, 35);
        root.addView(subtitle);

        addButton("تفعيل لوحة المفاتيح", () ->
            startActivity(new Intent("android.settings.INPUT_METHOD_SETTINGS"))
        );

        addButton("اختيار 3aber Keyboard", () -> {
            InputMethodManager imm =
                (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.showInputMethodPicker();
        });

        addButton("اختبار الكيبورد", () -> {
            EditText edit = new EditText(this);
            edit.setHint("اكتب هنا...");
            edit.setTextColor(Color.WHITE);
            edit.setHintTextColor(Color.GRAY);
            edit.setTextSize(18);
            root.addView(edit);

            edit.requestFocus();

            InputMethodManager imm =
                (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.showSoftInput(edit, InputMethodManager.SHOW_IMPLICIT);
        });

        setContentView(root);
    }

    private void addButton(String text, Runnable action) {
        Button button = new Button(this);
        button.setText(text);
        button.setTextColor(Color.WHITE);
        button.setTextSize(16);

        GradientDrawable bg = new GradientDrawable();
        bg.setColor(Color.rgb(35, 30, 65));
        bg.setCornerRadius(20);
        bg.setStroke(2, Color.CYAN);
        button.setBackground(bg);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, 58);
        params.setMargins(0, 12, 0, 12);

        root.addView(button, params);
        button.setOnClickListener(v -> action.run());
    }
}
