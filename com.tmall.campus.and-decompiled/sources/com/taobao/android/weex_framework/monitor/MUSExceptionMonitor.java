package com.taobao.android.weex_framework.monitor;

/* JADX INFO: loaded from: classes6.dex */
public class MUSExceptionMonitor {
    private static volatile MUSExceptionMonitor sInstance;

    public void record(String str, Throwable th) {
    }

    private MUSExceptionMonitor() {
    }

    public static MUSExceptionMonitor getInstance() {
        if (sInstance == null) {
            synchronized (MUSExceptionMonitor.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new MUSExceptionMonitor();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }
}
