package uit.edu.vn.lab5;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.telephony.SmsMessage;
import java.util.ArrayList;

/**
 * Task 3: Manifest-registered BroadcastReceiver that listens for incoming SMS.
 * Filters messages containing "are you ok?" and either:
 *   - forwards the sender list to Task3Activity (if it is currently running), or
 *   - starts Task3Activity with the sender list via Intent (if the app is closed).
 */
public class SmsReceiver extends BroadcastReceiver {

    public static final String SMS_FORWARD_BROADCAST_RECEIVER = "uit.edu.vn.lab5.SMS_FORWARD";
    public static final String SMS_MESSAGE_ADDRESS_KEY = "sms_address_key";

    private static final String KEYWORD = "are you ok?";

    @Override
    public void onReceive(Context context, Intent intent) {
        Bundle bundle = intent.getExtras();
        if (bundle == null) return;

        Object[] pdus = (Object[]) bundle.get("pdus");
        if (pdus == null) return;

        ArrayList<String> addresses = new ArrayList<>();
        for (Object pdu : pdus) {
            SmsMessage smsMessage;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                String format = bundle.getString("format");
                smsMessage = SmsMessage.createFromPdu((byte[]) pdu, format);
            } else {
                smsMessage = SmsMessage.createFromPdu((byte[]) pdu);
            }
            String body = smsMessage.getMessageBody();
            String sender = smsMessage.getOriginatingAddress();
            if (body != null && body.toLowerCase().contains(KEYWORD) && sender != null) {
                if (!addresses.contains(sender)) {
                    addresses.add(sender);
                }
            }
        }

        if (addresses.isEmpty()) return;

        if (Task3Activity.isRunning) {
            // App is open: forward via local broadcast so Task3Activity handles it
            Intent forwardIntent = new Intent(SMS_FORWARD_BROADCAST_RECEIVER);
            forwardIntent.putStringArrayListExtra(SMS_MESSAGE_ADDRESS_KEY, addresses);
            context.sendBroadcast(forwardIntent);
        } else {
            // App is closed: start Task3Activity and pass the sender list via Intent
            Intent iMain = new Intent(context, Task3Activity.class);
            iMain.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            iMain.putStringArrayListExtra(SMS_MESSAGE_ADDRESS_KEY, addresses);
            context.startActivity(iMain);
        }
    }
}
