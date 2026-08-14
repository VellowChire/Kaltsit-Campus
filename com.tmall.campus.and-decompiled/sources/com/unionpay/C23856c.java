package com.unionpay;

import android.os.Bundle;
import android.os.Handler;
import com.huawei.nfc.sdk.service.HwOpenPayTask;

/* JADX INFO: renamed from: com.unionpay.c */
/* JADX INFO: loaded from: classes8.dex */
final class C23856c implements HwOpenPayTask.IHwResultCallBack {
    @Override // com.huawei.nfc.sdk.service.HwOpenPayTask.IHwResultCallBack
    public final void onResult(int i, Bundle bundle) {
        if (UPPayAssistEx.f75314W == null) {
            Handler unused = UPPayAssistEx.f75314W = new Handler(UPPayAssistEx.f75321ac);
        }
        UPPayAssistEx.f75314W.sendMessage(UPPayAssistEx.f75314W.obtainMessage(1003, Integer.valueOf(i)));
    }
}
