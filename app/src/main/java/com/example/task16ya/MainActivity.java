package com.example.task16ya;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {
    Spinner mySpinner;
    TextView tvDescription;
    ArrayList<Costume> costumeList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mySpinner = findViewById(R.id.mySpinner);
        tvDescription = findViewById(R.id.tvDescription);

        costumeList = new ArrayList<>();

        costumeList.add(new Costume(R.drawable.catwoman, "חתולה שחורה", "חיות", 2, new ArrayList<>(Arrays.asList("מסכה", "חליפה שחורה"))));
        costumeList.add(new Costume(R.drawable.batman, "בטמן", "גיבורי על", 3, new ArrayList<>(Arrays.asList("גלימה", "מסכה", "חגורת כלים"))));
        costumeList.add(new Costume(R.drawable.spiderman, "ספיידרמן", "גיבורי על", 1, new ArrayList<>(Arrays.asList("חליפה", "מסכה"))));
        costumeList.add(new Costume(R.drawable.constructor, "בנאי", "בעלי מקצוע", 4, new ArrayList<>(Arrays.asList("ווסט כתום", "קסדה צהובה", "כלי עבודה"))));
        costumeList.add(new Costume(R.drawable.lion, "אריה", "חיות", 1, new ArrayList<>(Arrays.asList("חליפה חומה", "רעמה"))));
        costumeList.add(new Costume(R.drawable.shilgia, "שלגייה", "נסיכות", 5, new ArrayList<>(Arrays.asList("שמלה", "גלימה", "תפוח"))));
        costumeList.add(new Costume(R.drawable.sinderela, "סינדרלה", "נסיכות", 2, new ArrayList<>(Arrays.asList("שמלה תכלת", "כתר"))));

        CostumeAdapter adapter = new CostumeAdapter(this, costumeList);
        mySpinner.setAdapter(adapter);

        mySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Costume selected = costumeList.get(position);
                tvDescription.setText("אביזרים דרושים: " + selected.accessories.toString());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }
}