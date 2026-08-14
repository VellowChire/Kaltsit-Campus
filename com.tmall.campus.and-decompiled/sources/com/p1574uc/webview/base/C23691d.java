package com.p1574uc.webview.base;

import com.p1574uc.webview.base.SdkGlobalSettings;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.uc.webview.base.d */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
class C23691d {
    protected static final String TAG = "GlobalSettings";
    protected static final AtomicReference<SdkGlobalSettings.Interface> sImpl;
    private static final SdkGlobalSettings.Interface sSdkImpl;

    static {
        C23692e c23692e = new C23692e();
        sSdkImpl = c23692e;
        sImpl = new AtomicReference<>(c23692e);
    }

    public static SdkGlobalSettings.Interface switchToCore(SdkGlobalSettings.Interface r4) {
        AtomicReference<SdkGlobalSettings.Interface> atomicReference = sImpl;
        if (atomicReference.get() != sSdkImpl) {
            Log.m81519i(TAG, "sdk switch to core(U4Patch warmup mode)");
            return atomicReference.get();
        }
        Log.m81515d(TAG, "sdk switch to core");
        return atomicReference.getAndSet(r4);
    }
}
