package com.xiaomi.push;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.xiaomi.push.C24176am;

/* JADX INFO: renamed from: com.xiaomi.push.an */
/* JADX INFO: loaded from: classes8.dex */
public class HandlerC24177an extends Handler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24176am f76070a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC24177an(C24176am c24176am, Looper looper) {
        super(looper);
        this.f76070a = c24176am;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        C24176am.b bVar = (C24176am.b) message.obj;
        int i = message.what;
        if (i == 0) {
            bVar.m84054a();
        } else if (i == 1) {
            bVar.mo84056c();
        }
        super.handleMessage(message);
    }
}
