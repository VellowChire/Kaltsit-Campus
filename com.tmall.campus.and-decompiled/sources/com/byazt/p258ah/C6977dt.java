package com.byazt.p258ah;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.byazt.p675tg.InterfaceC10114vf;
import com.nirvana.tools.logger.cache.p1216db.DBHelpTool;

/* JADX INFO: renamed from: com.byazt.ah.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 110, 71})
public class C6977dt {

    /* JADX INFO: renamed from: vf */
    public int f28229vf;

    public C6977dt(Context context) {
        try {
            m26729vf(context);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m26729vf(Context context) {
        context.registerReceiver(new vf(), new IntentFilter("android.intent.action.BATTERY_CHANGED"));
    }

    /* JADX INFO: renamed from: vf */
    public int m26730vf() {
        return this.f28229vf;
    }

    /* JADX INFO: renamed from: com.byazt.ah.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 110, 111})
    public class vf extends BroadcastReceiver {
        private vf() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                    C6977dt.this.f28229vf = (int) ((intent.getIntExtra(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, 0) * 100.0f) / intent.getIntExtra("scale", 100));
                }
            } catch (Throwable unused) {
            }
        }
    }
}
