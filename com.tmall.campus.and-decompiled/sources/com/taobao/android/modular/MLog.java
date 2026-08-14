package com.taobao.android.modular;

import android.util.Log;

/* JADX INFO: loaded from: classes6.dex */
public class MLog {
    private static final LogProvider DEFAULT_LOGGER;
    private static volatile LogProvider mLogger;

    static {
        DefaultLogger defaultLogger = new DefaultLogger();
        DEFAULT_LOGGER = defaultLogger;
        mLogger = defaultLogger;
    }

    public static void set(LogProvider logProvider) {
        mLogger = logProvider;
    }

    /* JADX INFO: renamed from: e */
    public static void m78493e(String str, String str2) {
        mLogger.mo78488e(str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m78494e(String str, String str2, Throwable th) {
        mLogger.mo78489e(str, str2, th);
    }

    /* JADX INFO: renamed from: w */
    public static void m78496w(String str, String str2, Throwable th) {
        mLogger.mo78491w(str, str2, th);
    }

    /* JADX INFO: renamed from: w */
    public static void m78495w(String str, String str2) {
        mLogger.mo78490w(str, str2);
    }

    /* JADX INFO: renamed from: d */
    public static void m78492d(String str, String str2) {
        mLogger.mo78487d(str, str2);
    }

    public static final class DefaultLogger implements LogProvider {
        private DefaultLogger() {
        }

        @Override // com.taobao.android.modular.LogProvider
        /* JADX INFO: renamed from: e */
        public void mo78488e(String str, String str2) {
            Log.e(str, str2);
        }

        @Override // com.taobao.android.modular.LogProvider
        /* JADX INFO: renamed from: e */
        public void mo78489e(String str, String str2, Throwable th) {
            Log.e(str, str2, th);
        }

        @Override // com.taobao.android.modular.LogProvider
        /* JADX INFO: renamed from: w */
        public void mo78490w(String str, String str2) {
            Log.w(str, str2);
        }

        @Override // com.taobao.android.modular.LogProvider
        /* JADX INFO: renamed from: w */
        public void mo78491w(String str, String str2, Throwable th) {
            Log.w(str, str2, th);
        }

        @Override // com.taobao.android.modular.LogProvider
        /* JADX INFO: renamed from: d */
        public void mo78487d(String str, String str2) {
            Log.d(str, str2);
        }
    }
}
