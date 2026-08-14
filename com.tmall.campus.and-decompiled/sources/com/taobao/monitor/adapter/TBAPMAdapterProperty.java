package com.taobao.monitor.adapter;

import com.taobao.monitor.procedure.ProcedureManagerProxy;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class TBAPMAdapterProperty {
    public static final Map<String, Object> mPendingProperties = new HashMap();
    public static boolean isPendingState = true;

    public static synchronized void onProperty(String str, Object obj) {
        try {
            if (isPendingState) {
                mPendingProperties.put(str, obj);
            } else {
                ProcedureManagerProxy.PROXY.getLauncherProcedure().addProperty(str, obj);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void transferPendingTasks() {
        try {
            if (isPendingState) {
                isPendingState = false;
                for (Map.Entry<String, Object> entry : mPendingProperties.entrySet()) {
                    ProcedureManagerProxy.PROXY.getLauncherProcedure().addProperty(entry.getKey(), entry.getValue());
                }
                mPendingProperties.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
