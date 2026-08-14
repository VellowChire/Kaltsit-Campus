package com.unionpay.p1578b;

import android.os.Bundle;
import android.os.Message;
import com.huawei.nfc.sdk.service.HwOpenPayTask;
import com.unionpay.utils.C23900j;

/* JADX INFO: renamed from: com.unionpay.b.f */
/* JADX INFO: loaded from: classes8.dex */
final class C23851f implements HwOpenPayTask.IHwPayResultCallBack {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C23847b f75392a;

    public C23851f(C23847b c23847b) {
        this.f75392a = c23847b;
    }

    @Override // com.huawei.nfc.sdk.service.HwOpenPayTask.IHwPayResultCallBack
    public final void onError(String str, String str2) {
        C23900j.m83306c("uppay", "queryHwPayStatus onError, errorCode:" + str + " errorMsg:" + str2);
        if (this.f75392a.f75387j != null) {
            Message messageObtainMessage = this.f75392a.f75387j.obtainMessage(4002);
            Bundle bundle = new Bundle();
            bundle.putString("errorCode", str);
            bundle.putString("errorDesc", str2);
            messageObtainMessage.obj = bundle;
            this.f75392a.f75387j.sendMessage(messageObtainMessage);
        }
    }

    @Override // com.huawei.nfc.sdk.service.HwOpenPayTask.IHwPayResultCallBack
    public final void onResult(Bundle bundle) {
        C23900j.m83306c("uppay", "queryHwPayStatus onResult");
        if (this.f75392a.f75387j != null) {
            Message messageObtainMessage = this.f75392a.f75387j.obtainMessage(4001);
            messageObtainMessage.obj = bundle;
            this.f75392a.f75387j.sendMessage(messageObtainMessage);
        }
    }
}
