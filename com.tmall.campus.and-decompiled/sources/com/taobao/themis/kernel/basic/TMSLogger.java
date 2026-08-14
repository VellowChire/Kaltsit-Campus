package com.taobao.themis.kernel.basic;

import android.util.Log;
import com.taobao.themis.kernel.manager.TMSAdapterManager;

/* JADX INFO: loaded from: classes7.dex */
public class TMSLogger {
    public static final Adapter sDefaultImpl = new Adapter() { // from class: com.taobao.themis.kernel.basic.TMSLogger.1
        @Override // com.taobao.themis.kernel.basic.TMSLogger.Adapter
        /* JADX INFO: renamed from: e */
        public void mo78609e(String str, String str2, Throwable th) {
            Log.e(str, str2, th);
        }

        @Override // com.taobao.themis.kernel.basic.TMSLogger.Adapter
        /* JADX INFO: renamed from: w */
        public void mo78611w(String str, String str2, Throwable th) {
            Log.w(str, str2, th);
        }

        @Override // com.taobao.themis.kernel.basic.TMSLogger.Adapter
        /* JADX INFO: renamed from: i */
        public void mo78610i(String str, String str2) {
            Log.i(str, str2);
        }

        @Override // com.taobao.themis.kernel.basic.TMSLogger.Adapter
        /* JADX INFO: renamed from: d */
        public void mo78608d(String str, String str2) {
            Log.d(str, str2);
        }
    };

    @DefaultAdapterImpl("com.taobao.themis.taobao.tlog.TLogAdapterImpl")
    public interface Adapter extends TMSAdapter {
        /* JADX INFO: renamed from: d */
        void mo78608d(String str, String str2);

        /* JADX INFO: renamed from: e */
        void mo78609e(String str, String str2, Throwable th);

        /* JADX INFO: renamed from: i */
        void mo78610i(String str, String str2);

        /* JADX INFO: renamed from: w */
        void mo78611w(String str, String str2, Throwable th);
    }

    public static Adapter get() {
        Adapter logAdapter = TMSAdapterManager.getLogAdapter();
        return logAdapter != null ? logAdapter : sDefaultImpl;
    }

    /* JADX INFO: renamed from: i */
    public static void m78606i(String str, String str2) {
        get().mo78610i(str, str2);
    }

    /* JADX INFO: renamed from: d */
    public static void m78602d(String str, String str2) {
        get().mo78608d(str, str2);
    }

    /* JADX INFO: renamed from: w */
    public static void m78607w(String str, String str2) {
        get().mo78611w(str, str2, null);
    }

    /* JADX INFO: renamed from: e */
    public static void m78603e(String str, String str2) {
        get().mo78609e(str, str2, null);
    }

    /* JADX INFO: renamed from: e */
    public static void m78605e(String str, Throwable th) {
        get().mo78609e(str, "", th);
    }

    /* JADX INFO: renamed from: e */
    public static void m78604e(String str, String str2, Throwable th) {
        get().mo78609e(str, str2, th);
    }
}
