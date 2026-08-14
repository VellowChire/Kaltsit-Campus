package com.hihonor.push.sdk;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: renamed from: com.hihonor.push.sdk.e0 */
/* JADX INFO: loaded from: classes4.dex */
public class C12387e0 implements Handler.Callback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ServiceConnectionC12390f0 f52664a;

    public C12387e0(ServiceConnectionC12390f0 serviceConnectionC12390f0) {
        this.f52664a = serviceConnectionC12390f0;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message == null || message.what != 1001) {
            return false;
        }
        this.f52664a.m56055a(8002003);
        return true;
    }
}
