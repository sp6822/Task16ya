package com.example.task16ya;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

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
        costumeList.add(new Costume(R.drawable.catwoman, "חתולה שחורה", "חיות", 2, "מסכה, חליפה שחורה"));
        costumeList.add(new Costume(R.drawable.batman, "בטמן", "גיבורי על", 3, "גלימה, חליפה שחורה, מסכה, חגורת כלים"));
        costumeList.add(new Costume(R.drawable.spiderman, "ספיידרמן", "גיבורי על", 1, "חליפת ספיידרמן, מסכה "));
        costumeList.add(new Costume(R.drawable.constructor, "בנאי", "בעלי מקצוע", 4, "ווסט כתום, קסדה צהובה, כלי עבודה, משקפי עבודה "));
        costumeList.add(new Costume(R.drawable.lion, "אריה", "חיות", 1, "חליפה חומה, רעמה"));
        costumeList.add(new Costume(R.drawable.shilgia, "שלגייה", "נסיכות דיסני", 5, "שמלה, גלימה, תפוח, סרט לשיער "));
        costumeList.add(new Costume(R.drawable.sinderela, "סינדרלה", "נסיכות דיסני", 2, "שמלה תכלת, כתר לשיער "));

        CostumeAdapter adapter = new CostumeAdapter(this, costumeList);
        mySpinner.setAdapter(adapter);

        mySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                tvDescription.setText("אביזרים דרושים: " + costumeList.get(i).accessories);
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {}
        });
    }
}