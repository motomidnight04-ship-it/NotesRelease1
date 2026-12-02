package kz.lab.notesrelease;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

/**
 * Қарапайым «Жазбалар» қосымшасы.
 * Жазба енгізіп, "Қосу" батырмасын басасыз - жазба тізімге түседі.
 * Тізімдегі жазбаны басып тұрсаңыз - жойылады.
 * Деректер телефонда (SharedPreferences) сақталады, интернет керек емес.
 */
public class MainActivity extends AppCompatActivity {

    private static final String PREFS = "notes_prefs";
    private static final String KEY_NOTES = "notes";
    private static final String SEPARATOR = "\u0001";

    private final List<String> notes = new ArrayList<>();
    private ArrayAdapter<String> adapter;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        prefs = getSharedPreferences(PREFS, MODE_PRIVATE);

        EditText input = findViewById(R.id.editNote);
        Button add = findViewById(R.id.btnAdd);
        ListView list = findViewById(R.id.listNotes);
        TextView version = findViewById(R.id.textVersion);

        // Нұсқа нөмірін көрсетеміз (2-тапсырма үшін скриншот жасауға ыңғайлы)
        version.setText(getString(R.string.version_label,
                BuildConfig.VERSION_NAME, BuildConfig.VERSION_CODE));

        loadNotes();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, notes);
        list.setAdapter(adapter);

        add.setOnClickListener(v -> {
            String text = input.getText().toString().trim();
            if (text.isEmpty()) {
                Toast.makeText(this, R.string.empty_note, Toast.LENGTH_SHORT).show();
                return;
            }
            notes.add(text);
            adapter.notifyDataSetChanged();
            saveNotes();
            input.setText("");
        });

        list.setOnItemLongClickListener((parent, view, position, id) -> {
            notes.remove(position);
            adapter.notifyDataSetChanged();
            saveNotes();
            Toast.makeText(this, R.string.note_deleted, Toast.LENGTH_SHORT).show();
            return true;
        });
    }

    private void loadNotes() {
        String raw = prefs.getString(KEY_NOTES, "");
        notes.clear();
        if (!raw.isEmpty()) {
            for (String s : raw.split(SEPARATOR)) {
                notes.add(s);
            }
        }
    }

    private void saveNotes() {
        prefs.edit().putString(KEY_NOTES, String.join(SEPARATOR, notes)).apply();
    }
}
