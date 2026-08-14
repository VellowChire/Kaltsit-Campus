package com.smartdigimkt.p1321f;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.smartdigimkt.p1435x3.C19202e;

/* JADX INFO: renamed from: com.smartdigimkt.f.m */
/* JADX INFO: loaded from: classes6.dex */
public final class C17831m extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17839u f65961a;

    public C17831m(C17839u c17839u) {
        this.f65961a = c17839u;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C19202e.m78157a().m78164b(new RunnableC17830l(this, context));
    }
}
