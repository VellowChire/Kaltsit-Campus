package org.android.agoo.vivo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.taobao.accs.utl.ALog;
import com.taobao.analysis.scene.SceneIdentifier;

/* JADX INFO: loaded from: classes8.dex */
public class VivoBadgeReceiver extends BroadcastReceiver {
    public static final String TAG = "VivoBadgeReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            String str = TAG;
            ALog.m78454d(str, "onReceive badge broadcast", new Object[0]);
            int intExtra = intent.getIntExtra("tipType", -1);
            int intExtra2 = intent.getIntExtra("tipNumber", 0);
            Intent intent2 = new Intent();
            intent2.setAction("launcher.action.CHANGE_APPLICATION_NOTIFICATION_NUM");
            intent2.putExtra("packageName", context.getPackageName());
            intent2.putExtra("className", SceneIdentifier.PAGE_WELCOME);
            if (intExtra2 > 0 && intExtra == 0) {
                ALog.m78454d(str, "onReceive badge tipNum ", Integer.valueOf(intExtra2));
                intent2.putExtra("notificationNum", intExtra2);
            } else {
                ALog.m78454d(str, "onReceive badge reset ", new Object[0]);
                intent2.putExtra("notificationNum", 0);
            }
            intent2.addFlags(16777216);
            context.sendBroadcast(intent2);
        } catch (Exception e) {
            ALog.m78455e(TAG, "onReceive badge error ", e, new Object[0]);
            e.printStackTrace();
        }
    }
}
