package com.hollyh4rt.r4und51nk.BroadcastReceivers;

import static com.hollyh4rt.r4und51nk.workmanager.SyncWorker.EXTRA_TASK_ID;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import com.hollyh4rt.r4und51nk.workmanager.SyncManager;

/**
 * This class requires a receiver declaration in the manifest
 */
public class SyncRestartAction extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        long taskId = intent.getLongExtra(EXTRA_TASK_ID, -1);
        if (taskId < 0) {
            return;
        }
        new SyncManager(context).queue(taskId);
    }
}
