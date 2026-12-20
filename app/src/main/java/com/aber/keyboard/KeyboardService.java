package com.aber.keyboard;

import android.inputmethodservice.InputMethodService;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.Gravity;
import android.view.inputmethod.InputConnection;
import android.widget.LinearLayout;
import android.widget.TextView;

public class KeyboardService extends InputMethodService {

    private String language = "ar";

    @Override
    public View onCreateInputView() {
        return createKeyboard();
    }

    private View createKeyboard() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(5, 8, 5, 8);
        root.setBackgroundColor(Color.rgb(12, 12, 25));

        String[][] rows = getKeys();

        TextView title = new TextView(this);
        title.setText("3aber Keyboard  ✦");
        title.setTextColor(Color.CYAN);
        title.setTextSize(18);
        title.setGravity(Gravity.CENTER);
        title.setPadding(5, 8, 5, 12);
        root.addView(title);

        for (String[] row : rows) {
            LinearLayout line = new LinearLayout(this);
            line.setGravity(Gravity.CENTER);
            line.setOrientation(LinearLayout.HORIZONTAL);

            for (String key : row) {
                TextView button = new TextView(this);
                button.setText(key);
                button.setTextColor(Color.WHITE);
                button.setTextSize(20);
                button.setGravity(Gravity.CENTER);

                GradientDrawable bg = new GradientDrawable();
                bg.setColor(Color.rgb(35, 30, 60));
                bg.setCornerRadius(12);
                bg.setStroke(1, Color.CYAN);
                button.setBackground(bg);

                LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(0, 52, 1);
                params.setMargins(2, 3, 2, 3);

                line.addView(button, params);

                button.setOnClickListener(v -> pressKey(key));
            }

            root.addView(line);
        }

        return root;
    }

    private String[][] getKeys() {
        if (language.equals("en")) {
            return new String[][] {
                {"q","w","e","r","t","y","u","i","o","p"},
                {"a","s","d","f","g","h","j","k","l"},
                {"⇧","z","x","c","v","b","n","m","⌫"},
                {"🌐","123","☻","space","↵"}
            };
        }

        if (language.equals("fa")) {
            return new String[][] {
                {"ض","ص","ث","ق","ف","غ","ع","ه","خ","ح","ج"},
                {"ش","س","ی","ب","ل","ا","ت","ن","م"},
                {"ک","گ","پ","چ","ژ","و","د","ر","⌫"},
                {"🌐","123","☻","space","↵"}
            };
        }

        return new String[][] {
            {"ض","ص","ث","ق","ف","غ","ع","ه","خ","ح","ج"},
            {"ش","س","ي","ب","ل","ا","ت","ن","م","ك"},
            {"ئ","ء","ؤ","ر","لا","ى","ة","و","ز","ظ"},
            {"🌐","123","☻","space","⌫","↵"}
        };
    }

    private void pressKey(String key) {
        InputConnection ic = getCurrentInputConnection();
        if (ic == null) return;

        switch (key) {
            case "space":
                ic.commitText(" ", 1);
                break;
            case "⌫":
                ic.deleteSurroundingText(1, 0);
                break;
            case "↵":
                ic.commitText("\n", 1);
                break;
            case "🌐":
                language = language.equals("ar") ? "en" :
                           language.equals("en") ? "fa" : "ar";
                setInputView(createKeyboard());
                break;
            case "☻":
                ic.commitText("☻", 1);
                break;
            case "123":
                ic.commitText("123", 1);
                break;
            default:
                ic.commitText(key, 1);
        }
    }
}
