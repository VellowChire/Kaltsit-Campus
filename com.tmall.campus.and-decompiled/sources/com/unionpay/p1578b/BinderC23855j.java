package com.unionpay.p1578b;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.unionpay.tsmservice.p1579mi.mini.ITsmCallback;
import com.unionpay.tsmservice.p1579mi.mini.result.QueryVendorPayStatusResult;
import com.unionpay.utils.C23900j;

/* JADX INFO: renamed from: com.unionpay.b.j */
/* JADX INFO: loaded from: classes8.dex */
public final class BinderC23855j extends ITsmCallback.Stub {

    /* JADX INFO: renamed from: a */
    private int f75405a = 4000;

    /* JADX INFO: renamed from: b */
    private Handler f75406b;

    public BinderC23855j(Handler handler) {
        this.f75406b = handler;
    }

    @Override // com.unionpay.tsmservice.p1579mi.mini.ITsmCallback
    public final void onError(String str, String str2) {
        C23900j.m83306c("uppay", "errorCode:" + str + ", errorDesc:" + str2);
        Handler handler = this.f75406b;
        handler.sendMessage(Message.obtain(handler, 1, this.f75405a, 0, str + str2));
    }

    @Override // com.unionpay.tsmservice.p1579mi.mini.ITsmCallback
    public final void onResult(Bundle bundle) {
        if (this.f75405a != 4000) {
            return;
        }
        C23900j.m83306c("uppay-spay", "query vendor pay status callback");
        bundle.setClassLoader(QueryVendorPayStatusResult.class.getClassLoader());
        Bundle queryVendorPayStatusResult = ((QueryVendorPayStatusResult) bundle.get("result")).getQueryVendorPayStatusResult();
        Handler handler = this.f75406b;
        handler.sendMessage(Message.obtain(handler, 4000, queryVendorPayStatusResult));
    }
}
