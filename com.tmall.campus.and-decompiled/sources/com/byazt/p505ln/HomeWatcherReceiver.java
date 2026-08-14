package com.byazt.p505ln;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 236, 2204})
public class HomeWatcherReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: vf */
    public InterfaceC8804vf f39064vf;

    /* JADX INFO: renamed from: com.byazt.ln.HomeWatcherReceiver$vf */
    public interface InterfaceC8804vf {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            String action = intent.getAction();
            C8826qa.m41136vf("HomeReceiver", "onReceive: action: ".concat(String.valueOf(action)));
            if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(action)) {
                String stringExtra = intent.getStringExtra("reason");
                C8826qa.m41136vf("HomeReceiver", "reason: ".concat(String.valueOf(stringExtra)));
                if ("homekey".equals(stringExtra)) {
                    C8826qa.m41136vf("HomeReceiver", "homekey");
                } else if ("recentapps".equals(stringExtra)) {
                    C8826qa.m41136vf("HomeReceiver", "long press home key or activity switch");
                } else if ("assist".equals(stringExtra)) {
                    C8826qa.m41136vf("HomeReceiver", "assist");
                }
            }
        } catch (Throwable unused) {
            C8826qa.m41125dt("HomeReceiver", "ACTION_CLOSE_SYSTEM_DIALOGS throw");
        }
    }
}
