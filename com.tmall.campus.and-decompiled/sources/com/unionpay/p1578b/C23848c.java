package com.unionpay.p1578b;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.unionpay.UPSEInfoResp;
import com.unionpay.utils.C23900j;

/* JADX INFO: renamed from: com.unionpay.b.c */
/* JADX INFO: loaded from: classes8.dex */
final class C23848c implements Handler.Callback {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C23847b f75389a;

    public C23848c(C23847b c23847b) {
        this.f75389a = c23847b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        String str;
        int iIntValue;
        int i = message.what;
        if (i != 1) {
            if (i != 4) {
                switch (i) {
                    case 4000:
                        this.f75389a.f75387j.removeMessages(4);
                        C23847b.m83189a(this.f75389a, (Bundle) message.obj);
                        break;
                    case 4001:
                        this.f75389a.f75387j.removeMessages(4003);
                        Object obj = message.obj;
                        if (obj instanceof Bundle) {
                            C23847b.m83195b(this.f75389a, (Bundle) obj);
                        }
                        break;
                    case 4002:
                        this.f75389a.f75387j.removeMessages(4003);
                        Object obj2 = message.obj;
                        if (obj2 instanceof Bundle) {
                            C23847b.m83198c(this.f75389a, (Bundle) obj2);
                        }
                        break;
                    case 4003:
                        str = "queryHwPayStatus timeout";
                        break;
                    case 4004:
                        this.f75389a.f75387j.removeMessages(4005);
                        try {
                            iIntValue = ((Integer) message.obj).intValue();
                        } catch (Exception unused) {
                            iIntValue = 0;
                        }
                        if (!this.f75389a.f75384g) {
                            if (iIntValue != 1) {
                                this.f75389a.m83197c();
                            } else {
                                C23847b.m83201e(this.f75389a);
                            }
                        }
                        break;
                    case 4005:
                        C23900j.m83306c("uppay", "QUERY_VENDOR_CAPACITY_TIMEOUT");
                        C23847b.m83203g(this.f75389a);
                        this.f75389a.m83197c();
                        break;
                }
            } else {
                str = "timeout";
            }
            C23900j.m83306c("uppay", str);
            C23847b c23847b = this.f75389a;
            c23847b.m83192a(c23847b.f75381d, c23847b.f75382e, UPSEInfoResp.ERROR_TIMEOUT, "timeout");
            C23847b.m83196c(this.f75389a);
        } else {
            this.f75389a.f75387j.removeMessages(4);
            C23900j.m83306c("uppay", "msg error");
            C23847b.m83188a(this.f75389a, message.arg1, (String) message.obj);
        }
        return false;
    }
}
