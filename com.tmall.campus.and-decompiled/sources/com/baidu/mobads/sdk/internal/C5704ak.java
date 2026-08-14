package com.baidu.mobads.sdk.internal;

import com.baidu.mobads.sdk.api.NativeResponse;
import com.baidu.mobads.sdk.api.XAdNativeResponse;
import com.baidu.mobads.sdk.internal.C5796g;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.ak */
/* JADX INFO: loaded from: classes2.dex */
public class C5704ak implements C5796g.b {
    @Override // com.baidu.mobads.sdk.internal.C5796g.b
    /* JADX INFO: renamed from: a */
    public void mo17952a(NativeResponse nativeResponse) {
        if (nativeResponse instanceof XAdNativeResponse) {
            ((XAdNativeResponse) nativeResponse).onADStatusChanged();
        }
    }
}
