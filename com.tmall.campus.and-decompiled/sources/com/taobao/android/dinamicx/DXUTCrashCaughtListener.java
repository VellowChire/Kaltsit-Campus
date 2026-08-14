package com.taobao.android.dinamicx;

import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.monitor.DXLifeCycleMonitor;
import com.taobao.android.dinamicx.util.DXCrashUtil;
import com.taobao.android.tcrash.JvmUncaughtCrashListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXUTCrashCaughtListener implements JvmUncaughtCrashListener {
    @Nullable
    @org.jetbrains.annotations.Nullable
    public Map<String, Object> onJvmUncaughtCrash(Thread thread, Throwable th) {
        HashMap map = new HashMap();
        map.put("dxTplName", DXCrashUtil.templateName);
        map.put("dxTplV", Long.valueOf(DXCrashUtil.templateVersion));
        map.put("dxBiz", DXCrashUtil.bizType);
        map.put("dxThreadName", DXCrashUtil.threadName);
        map.put("dxPipeName", DXCrashUtil.pipelineName);
        Map<String, String> crashInfo = DXLifeCycleMonitor.toCrashInfo();
        if (crashInfo != null) {
            map.putAll(crashInfo);
        }
        return map;
    }
}
