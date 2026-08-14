package com.p1574uc.webview.base.klog;

import com.p1574uc.webview.base.IExtender;
import com.p1574uc.webview.base.annotations.Api;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public abstract class ILogger implements IExtender {
    /* JADX INFO: renamed from: d */
    public abstract void mo11d(String str, String str2, Throwable th);

    /* JADX INFO: renamed from: e */
    public abstract void mo12e(String str, String str2, Throwable th);

    /* JADX INFO: renamed from: i */
    public abstract void mo13i(String str, String str2, Throwable th);

    @Override // com.p1574uc.webview.base.IExtender
    public Object invoke(int i, Object[] objArr) {
        return null;
    }

    /* JADX INFO: renamed from: w */
    public abstract void mo14w(String str, String str2, Throwable th);

    /* JADX INFO: compiled from: U4Source */
    @Api
    public static final class Instance {
        private static volatile ILogger sInstance;

        public static void set(ILogger iLogger) {
            sInstance = iLogger;
        }

        public static ILogger get() {
            return sInstance;
        }
    }
}
