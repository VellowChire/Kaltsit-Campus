package com.unionpay.p1578b;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.unionpay.UPSEInfoResp;
import com.unionpay.utils.C23900j;

/* JADX INFO: renamed from: com.unionpay.b.h */
/* JADX INFO: loaded from: classes8.dex */
final class C23853h implements Handler.Callback {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C23852g f75403a;

    public C23853h(C23852g c23852g) {
        this.f75403a = c23852g;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            this.f75403a.f75401i.removeMessages(4);
            C23900j.m83306c("uppay", "msg error");
            C23852g.m83209a(this.f75403a, message.arg1, (String) message.obj);
            return false;
        }
        if (i == 4) {
            C23900j.m83306c("uppay", "timeout");
            C23852g.m83209a(this.f75403a, message.arg1, UPSEInfoResp.ERROR_TIMEOUT);
            C23852g.m83214b(this.f75403a);
            return false;
        }
        if (i != 4000) {
            return false;
        }
        this.f75403a.f75401i.removeMessages(4);
        C23852g.m83210a(this.f75403a, (Bundle) message.obj);
        return false;
    }
}
