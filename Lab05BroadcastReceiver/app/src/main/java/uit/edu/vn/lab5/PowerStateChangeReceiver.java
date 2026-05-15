package uit.edu.vn.lab5;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

/**
 * Task 2: Receives power-connected / power-disconnected system broadcasts.
 * Registered in AndroidManifest so it fires even when the app is closed.
 */
public class PowerStateChangeReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (Intent.ACTION_POWER_CONNECTED.equals(action)) {
            Toast.makeText(context, context.getString(R.string.power_connected), Toast.LENGTH_SHORT).show();
        } else if (Intent.ACTION_POWER_DISCONNECTED.equals(action)) {
            Toast.makeText(context, context.getString(R.string.power_disconnected), Toast.LENGTH_SHORT).show();
        }
    }
}
