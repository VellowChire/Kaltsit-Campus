package com.unionpay;

import android.os.Handler;
import android.os.Message;
import com.ubixnow.ooooo.o0OO000;

/* JADX INFO: renamed from: com.unionpay.h */
/* JADX INFO: loaded from: classes8.dex */
final class C23861h implements Handler.Callback {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C23860g f75416a;

    public C23861h(C23860g c23860g) {
        this.f75416a = c23860g;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        IUnionCallback iUnionCallback;
        String str;
        String str2;
        int i = message.what;
        if (i != 1006) {
            if (i != 1007 || this.f75416a.f75413b || this.f75416a.f75414c == null) {
                return true;
            }
            C23860g.m83224c(this.f75416a);
            if (message.getData() != null) {
                UPPayAssistEx.m83136a(message.getData(), this.f75416a.f75414c);
                return true;
            }
            iUnionCallback = this.f75416a.f75414c;
            str = o0OO000.OooO0OO.OooO0oo;
            str2 = "unknown error";
        } else {
            if (this.f75416a.f75413b || this.f75416a.f75414c == null) {
                return true;
            }
            C23860g.m83224c(this.f75416a);
            iUnionCallback = this.f75416a.f75414c;
            str = UPPayAssistEx.SDK_TYPE;
            str2 = "network error";
        }
        iUnionCallback.onError(str, str2);
        return true;
    }
}
