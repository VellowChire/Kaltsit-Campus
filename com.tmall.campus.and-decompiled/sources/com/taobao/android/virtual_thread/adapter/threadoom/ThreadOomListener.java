package com.taobao.android.virtual_thread.adapter.threadoom;

import androidx.annotation.Nullable;
import com.taobao.android.tcrash.JvmUncaughtCrashListener;
import com.taobao.android.virtual_thread.adapter.monitor.StubThreadInfoManager;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ThreadOomListener implements JvmUncaughtCrashListener {
    @Nullable
    public Map<String, Object> onJvmUncaughtCrash(Thread thread, Throwable th) {
        if (!(th instanceof OutOfMemoryError)) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("virtual_thread_info", StubThreadInfoManager.factoryNameToString());
        return map;
    }
}
