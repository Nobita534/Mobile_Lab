package uit.edu.vn.lab5;

import android.Manifest;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Switch;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Task 3: Emergency SMS auto-reply.
 * Displays senders of "are you ok?" messages and lets the user reply — or enable auto-reply.
 */
public class Task3Activity extends AppCompatActivity {

    private ReentrantLock reentrantLock;
    private Switch swAutoResponse;
    private LinearLayout llButtons;
    private Button btnSafe, btnMayday;
    private ArrayList<String> requesters;
    private ArrayAdapter<String> adapter;
    private ListView lvMessages;
    private BroadcastReceiver broadcastReceiver;

    /** True while this Activity is between onResume() and onStop(). */
    public static boolean isRunning;

    private SharedPreferences.Editor editor;
    private SharedPreferences sharedPreferences;
    private static final String AUTO_RESPONSE = "auto_response";
    private static final int REQUEST_PERMISSIONS = 200;

    // -----------------------------------------------------------------------------------------
    // Lifecycle
    // -----------------------------------------------------------------------------------------

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task3);

        findViewsByIds();
        initVariables();
        handleOnClickListener();
        requestPermissions();
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        ArrayList<String> addresses = intent.getStringArrayListExtra(SmsReceiver.SMS_MESSAGE_ADDRESS_KEY);
        processReceiveAddresses(addresses);
    }

    @Override
    protected void onResume() {
        super.onResume();
        isRunning = true;
        if (broadcastReceiver == null) initBroadcastReceiver();
        IntentFilter intentFilter = new IntentFilter(SmsReceiver.SMS_FORWARD_BROADCAST_RECEIVER);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(broadcastReceiver, intentFilter, Context.RECEIVER_NOT_EXPORTED);
        } else {
            registerReceiver(broadcastReceiver, intentFilter);
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        isRunning = false;
        unregisterReceiver(broadcastReceiver);
    }

    // -----------------------------------------------------------------------------------------
    // Initialization helpers
    // -----------------------------------------------------------------------------------------

    private void findViewsByIds() {
        swAutoResponse = findViewById(R.id.sw_auto_response);
        llButtons      = findViewById(R.id.ll_buttons);
        lvMessages     = findViewById(R.id.lv_messages);
        btnSafe        = findViewById(R.id.btn_safe);
        btnMayday      = findViewById(R.id.btn_mayday);
    }

    private void initVariables() {
        reentrantLock = new ReentrantLock();
        requesters    = new ArrayList<>();
        adapter       = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, requesters);
        lvMessages.setAdapter(adapter);

        sharedPreferences = getSharedPreferences("lab5_prefs", MODE_PRIVATE);
        editor            = sharedPreferences.edit();

        boolean autoResponse = sharedPreferences.getBoolean(AUTO_RESPONSE, false);
        swAutoResponse.setChecked(autoResponse);
        if (autoResponse) llButtons.setVisibility(View.GONE);

        initBroadcastReceiver();

        // Case: Activity was started by SmsReceiver while the app was closed
        Intent intent = getIntent();
        if (intent != null) {
            ArrayList<String> addresses = intent.getStringArrayListExtra(SmsReceiver.SMS_MESSAGE_ADDRESS_KEY);
            processReceiveAddresses(addresses);
        }
    }

    private void initBroadcastReceiver() {
        broadcastReceiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {
                ArrayList<String> addresses =
                        intent.getStringArrayListExtra(SmsReceiver.SMS_MESSAGE_ADDRESS_KEY);
                processReceiveAddresses(addresses);
            }
        };
    }

    private void requestPermissions() {
        String[] permissions = {Manifest.permission.RECEIVE_SMS, Manifest.permission.SEND_SMS};
        boolean needRequest = false;
        for (String perm : permissions) {
            if (ContextCompat.checkSelfPermission(this, perm) != PackageManager.PERMISSION_GRANTED) {
                needRequest = true;
                break;
            }
        }
        if (needRequest) {
            ActivityCompat.requestPermissions(this, permissions, REQUEST_PERMISSIONS);
        }
    }

    // -----------------------------------------------------------------------------------------
    // Business logic
    // -----------------------------------------------------------------------------------------

    /** Adds new senders to the list; auto-replies if the switch is on. */
    private void processReceiveAddresses(ArrayList<String> addresses) {
        if (addresses == null || addresses.isEmpty()) return;
        reentrantLock.lock();
        try {
            for (String address : addresses) {
                if (!requesters.contains(address)) {
                    requesters.add(address);
                }
            }
            adapter.notifyDataSetChanged();
        } finally {
            reentrantLock.unlock();
        }
        if (swAutoResponse.isChecked()) {
            respond(true);
        }
    }

    /** Sends a reply to every requester and clears them from the list. */
    private void respond(boolean isSafe) {
        String message = isSafe
                ? getString(R.string.i_am_safe_and_well_worry_not)
                : getString(R.string.tell_my_mother_i_love_her);

        reentrantLock.lock();
        try {
            ArrayList<String> toReply = new ArrayList<>(requesters);
            for (String address : toReply) {
                sendSms(address, message);
            }
            requesters.removeAll(toReply);
            adapter.notifyDataSetChanged();
        } finally {
            reentrantLock.unlock();
        }
    }

    @SuppressWarnings("deprecation")
    private void sendSms(String address, String message) {
        try {
            SmsManager smsManager;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                smsManager = getSystemService(SmsManager.class);
            } else {
                smsManager = SmsManager.getDefault();
            }
            if (smsManager != null) {
                smsManager.sendTextMessage(address, null, message, null, null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // -----------------------------------------------------------------------------------------
    // UI event handlers
    // -----------------------------------------------------------------------------------------

    private void handleOnClickListener() {
        btnSafe.setOnClickListener(view -> respond(true));

        btnMayday.setOnClickListener(view -> respond(false));

        swAutoResponse.setOnCheckedChangeListener((buttonView, isChecked) -> {
            llButtons.setVisibility(isChecked ? View.GONE : View.VISIBLE);
            editor.putBoolean(AUTO_RESPONSE, isChecked);
            editor.apply();
        });
    }
}
