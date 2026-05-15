package uit.edu.vn.lab5;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        CardView cardTask1 = findViewById(R.id.card_task1);
        CardView cardTask2 = findViewById(R.id.card_task2);
        CardView cardTask3 = findViewById(R.id.card_task3);

        cardTask1.setOnClickListener(v ->
                startActivity(new Intent(this, Task1Activity.class)));
        cardTask2.setOnClickListener(v ->
                startActivity(new Intent(this, Task2Activity.class)));
        cardTask3.setOnClickListener(v ->
                startActivity(new Intent(this, Task3Activity.class)));
    }
}
