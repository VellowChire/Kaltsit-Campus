package com.p1574uc.webview.export.extension;

import android.os.Bundle;
import android.webkit.ValueCallback;
import com.p1574uc.webview.base.ErrorCode;
import com.p1574uc.webview.base.annotations.Api;
import com.p1574uc.webview.internal.C23763b;
import com.p1574uc.webview.internal.C23766e;
import com.p1574uc.webview.internal.interfaces.ISdk2Core;
import java.util.Map;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public final class Sdk2CoreHost {
    private static String TAG = "Sdk2CoreHost";
    private static Sdk2CoreHost sInstance;
    private ISdk2Core mSdk2CoreHostImpl;

    public static Sdk2CoreHost instance() {
        if (sInstance == null) {
            synchronized (Sdk2CoreHost.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new Sdk2CoreHost();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public static ISdk2Core impl() {
        return instance().mSdk2CoreHostImpl;
    }

    private Sdk2CoreHost() {
        C23766e.m81799b();
        if (!C23763b.m81781b()) {
            ErrorCode.U4_INIT_FAILED.report();
        }
        this.mSdk2CoreHostImpl = C23763b.m81783c();
    }

    public final void setThreadNotRespondingCallback(ValueCallback<Map<String, Object>> valueCallback) {
        this.mSdk2CoreHostImpl.setThreadNotRespondingCallback(valueCallback);
    }

    public final void setMultiProcessStatusCallback(IMultiProcessStatus iMultiProcessStatus) {
        this.mSdk2CoreHostImpl.setMultiProcessStatusCallback(iMultiProcessStatus);
    }

    public final void setGpuContextEventCallback(ValueCallback<Bundle> valueCallback) {
        this.mSdk2CoreHostImpl.setGpuContextEventCallback(valueCallback);
    }
}
