package com.unionpay.p1578b;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.unionpay.tsmservice.mini.ITsmCallback;
import com.unionpay.tsmservice.mini.result.QueryVendorPayStatusResult;
import com.unionpay.utils.C23900j;

/* JADX INFO: renamed from: com.unionpay.b.a */
/* JADX INFO: loaded from: classes8.dex */
public final class BinderC23846a extends ITsmCallback.Stub {

    /* JADX INFO: renamed from: a */
    private int f75376a = 4000;

    /* JADX INFO: renamed from: b */
    private Handler f75377b;

    public BinderC23846a(Handler handler) {
        this.f75377b = handler;
    }

    @Override // com.unionpay.tsmservice.mini.ITsmCallback
    public final void onError(String str, String str2) {
        C23900j.m83306c("uppay", "errorCode:" + str + ", errorDesc:" + str2);
        Handler handler = this.f75377b;
        handler.sendMessage(Message.obtain(handler, 1, this.f75376a, 0, str + str2));
    }

    @Override // com.unionpay.tsmservice.mini.ITsmCallback
    public final void onResult(Bundle bundle) {
        if (this.f75376a != 4000) {
            return;
        }
        C23900j.m83306c("uppay-spay", "query vendor pay status callback");
        bundle.setClassLoader(QueryVendorPayStatusResult.class.getClassLoader());
        Bundle queryVendorPayStatusResult = ((QueryVendorPayStatusResult) bundle.get("result")).getQueryVendorPayStatusResult();
        Handler handler = this.f75377b;
        handler.sendMessage(Message.obtain(handler, 4000, queryVendorPayStatusResult));
    }
}
