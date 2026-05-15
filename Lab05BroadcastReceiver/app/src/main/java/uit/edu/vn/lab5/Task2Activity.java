package uit.edu.vn.lab5;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Task 2: Power state monitor.
 * The actual BroadcastReceiver (PowerStateChangeReceiver) is registered in AndroidManifest,
 * so it works even when this Activity — or the entire app — is closed.
 */
public class Task2Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task2);
    }
}
