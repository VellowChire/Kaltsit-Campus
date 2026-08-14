package com.unionpay.p1578b;

import android.os.Bundle;
import android.os.Message;
import com.huawei.nfc.sdk.service.HwOpenPayTask;
import com.unionpay.utils.C23900j;

/* JADX INFO: renamed from: com.unionpay.b.d */
/* JADX INFO: loaded from: classes8.dex */
final class C23849d implements HwOpenPayTask.IHwResultCallBack {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C23847b f75390a;

    public C23849d(C23847b c23847b) {
        this.f75390a = c23847b;
    }

    @Override // com.huawei.nfc.sdk.service.HwOpenPayTask.IHwResultCallBack
    public final void onResult(int i, Bundle bundle) {
        C23900j.m83306c("uppay", "supportCapacity result:" + i);
        if (this.f75390a.f75387j != null) {
            Message messageObtainMessage = this.f75390a.f75387j.obtainMessage(4004);
            messageObtainMessage.obj = Integer.valueOf(i);
            this.f75390a.f75387j.sendMessage(messageObtainMessage);
        }
    }
}
