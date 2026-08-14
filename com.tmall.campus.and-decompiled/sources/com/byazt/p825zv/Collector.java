package com.byazt.p825zv;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.byazt.p536na.C9080dt;
import com.byazt.p600qa.C9549fo;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1139, 1529})
public class Collector extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String[] stringArrayExtra = intent.getStringArrayExtra("EMBED_K_DATA");
        if (stringArrayExtra != null && stringArrayExtra.length > 0) {
            C9080dt.m42574vf(stringArrayExtra);
        } else {
            C9549fo.m45783a((Throwable) null);
        }
    }
}
