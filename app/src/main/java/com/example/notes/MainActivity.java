package com.example.notes;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.EditText;

public class MainActivity extends Activity {
    private EditText editor;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        editor = new EditText(this);
        editor.setGravity(Gravity.TOP);
        editor.setHint("Yahan type karein...");
        editor.setText(getPreferences(MODE_PRIVATE).getString("note", ""));
        setContentView(editor);
    }

    @Override
    protected void onPause() {
        super.onPause();
        getPreferences(MODE_PRIVATE).edit()
            .putString("note", editor.getText().toString()).apply();
    }
}
