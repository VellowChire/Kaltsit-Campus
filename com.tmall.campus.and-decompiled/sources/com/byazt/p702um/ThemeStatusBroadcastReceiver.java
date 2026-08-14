package com.byazt.p702um;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2487, 2488})
public class ThemeStatusBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: vf */
    public WeakReference<InterfaceC10234vf> f46231vf;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        int intExtra = intent.getIntExtra("theme_status_change", 0);
        WeakReference<InterfaceC10234vf> weakReference = this.f46231vf;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f46231vf.get().mo34347b_(intExtra);
    }

    /* JADX INFO: renamed from: vf */
    public void m49934vf(InterfaceC10234vf interfaceC10234vf) {
        this.f46231vf = new WeakReference<>(interfaceC10234vf);
    }
}
