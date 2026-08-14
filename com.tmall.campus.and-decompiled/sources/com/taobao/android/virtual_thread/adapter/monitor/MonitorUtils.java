package com.taobao.android.virtual_thread.adapter.monitor;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes6.dex */
public class MonitorUtils {
    private static MonitorListener sListener = new MonitorListener() { // from class: com.taobao.android.virtual_thread.adapter.monitor.MonitorUtils$$ExternalSyntheticLambda0
        @Override // com.taobao.android.virtual_thread.adapter.monitor.MonitorUtils.MonitorListener
        public final void onMonitor(boolean z, String str, String str2) {
            MonitorUtils.lambda$static$0(z, str, str2);
        }
    };

    @Keep
    public interface MonitorListener {
        void onMonitor(boolean z, String str, String str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$0(boolean z, String str, String str2) {
    }

    public static void setListener(MonitorListener monitorListener) {
        if (monitorListener != null) {
            sListener = monitorListener;
        }
    }

    public static void monitor(boolean z, String str, String str2) {
        sListener.onMonitor(z, str, str2);
    }
}
