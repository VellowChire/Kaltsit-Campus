package com.smartdigimkt.p1325f3;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.smartdigimkt.p1419v.C19052c0;

/* JADX INFO: renamed from: com.smartdigimkt.f3.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C17867c {

    /* JADX INFO: renamed from: a */
    public final IntentFilter f66066a;

    /* JADX INFO: renamed from: b */
    public final BroadcastReceiver f66067b;

    /* JADX INFO: renamed from: c */
    public boolean f66068c;

    /* JADX INFO: renamed from: d */
    public boolean f66069d;

    public C17867c(IntentFilter intentFilter, C19052c0 c19052c0) {
        this.f66066a = intentFilter;
        this.f66067b = c19052c0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("Receiver{");
        sb.append(this.f66067b);
        sb.append(" filter=");
        sb.append(this.f66066a);
        if (this.f66069d) {
            sb.append(" DEAD");
        }
        sb.append(C3781i.f5608d);
        return sb.toString();
    }
}
