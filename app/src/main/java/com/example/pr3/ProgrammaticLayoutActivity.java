package com.example.pr3;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ProgrammaticLayoutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout container = new LinearLayout(this);
        container.setOrientation(LinearLayout.VERTICAL);
        container.setPadding(32, 32, 32, 32);
        setContentView(container);

        TextView title = new TextView(this);
        title.setText("Регистрация (программно)");
        title.setTextSize(28);
        title.setGravity(android.view.Gravity.CENTER);
        container.addView(title);

        addSpacer(container, 24);

        TextView labelName = new TextView(this);
        labelName.setText("Имя");
        labelName.setTextSize(18);
        container.addView(labelName);

        EditText editName = new EditText(this);
        editName.setHint("Введите имя");
        container.addView(editName);

        addSpacer(container, 16);

        TextView labelEmail = new TextView(this);
        labelEmail.setText("E-mail");
        labelEmail.setTextSize(18);
        container.addView(labelEmail);

        EditText editEmail = new EditText(this);
        editEmail.setHint("Введите email");
        editEmail.setInputType(android.text.InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
        container.addView(editEmail);

        addSpacer(container, 16);

        TextView labelPassword = new TextView(this);
        labelPassword.setText("Пароль");
        labelPassword.setTextSize(18);
        container.addView(labelPassword);

        EditText editPassword = new EditText(this);
        editPassword.setHint("Введите пароль");
        editPassword.setInputType(android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);
        container.addView(editPassword);

        addSpacer(container, 24);

        Button btnRegister = new Button(this);
        btnRegister.setText("Зарегистрироваться");
        container.addView(btnRegister);
    }

    private void addSpacer(LinearLayout container, int heightDp) {
        float density = getResources().getDisplayMetrics().density;
        int heightPx = (int) (heightDp * density);
        View spacer = new View(this);
        spacer.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, heightPx));
        container.addView(spacer);
    }
}