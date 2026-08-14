package com.byazt.svj;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.byazt.hwu.C8184i;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 448, 1542})
public class BroadcastReceiverProxy extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, final Intent intent) {
        if (C10064a.m49027vf().m49030vf(hashCode())) {
            C10064a.m49027vf().m49029vf(context, intent);
        } else {
            C8184i.m37070t(new Runnable() { // from class: com.byazt.svj.BroadcastReceiverProxy.1
                @Override // java.lang.Runnable
                public void run() {
                    C10064a.m49027vf().m49029vf(context, intent);
                }
            });
        }
    }
}
