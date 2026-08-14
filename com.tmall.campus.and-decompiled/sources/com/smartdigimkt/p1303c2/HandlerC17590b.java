package com.smartdigimkt.p1303c2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: renamed from: com.smartdigimkt.c2.b */
/* JADX INFO: loaded from: classes6.dex */
public final class HandlerC17590b extends Handler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC17592d f65244a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC17590b(AbstractC17592d abstractC17592d, Looper looper) {
        super(looper);
        this.f65244a = abstractC17592d;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        AbstractC17592d abstractC17592d = this.f65244a;
        abstractC17592d.mo76569a(abstractC17592d.f65257l);
    }
}
