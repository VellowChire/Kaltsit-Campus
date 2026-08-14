package com.p1580ut.mini.extend;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVPluginManager;
import com.alibaba.analytics.utils.Logger;
import com.p1580ut.mini.core.WVUserTrack;
import com.p1580ut.mini.module.process.AbsMultiProcessAdapter;
import com.p1580ut.mini.module.process.MultiProcessManager;

/* JADX INFO: loaded from: classes8.dex */
public class WindvaneExtend {
    public static void registerWindvane(boolean z) {
        Class<? extends WVApiPlugin> subProcessWVApiPluginClass;
        if (!UTExtendSwitch.bWindvaneExtend) {
            Logger.m1873w("UTAnalytics", "user disable WVTBUserTrack ");
            return;
        }
        if (z) {
            Logger.m1873w("UTAnalytics", "Has registered WVTBUserTrack plugin,not need to register again! ");
            return;
        }
        try {
            AbsMultiProcessAdapter multiProcessAdapter = MultiProcessManager.getMultiProcessAdapter();
            Class<? extends WVApiPlugin> cls = WVUserTrack.class;
            if (multiProcessAdapter != null) {
                subProcessWVApiPluginClass = multiProcessAdapter.isUiSubProcess() ? multiProcessAdapter.getSubProcessWVApiPluginClass() : cls;
            } else {
                subProcessWVApiPluginClass = null;
            }
            if (subProcessWVApiPluginClass != null) {
                cls = subProcessWVApiPluginClass;
            }
            WVPluginManager.registerPlugin("WVTBUserTrack", cls, true);
            Logger.m1865d("UTAnalytics", "register WVTBUserTrack Success");
        } catch (Throwable th) {
            Logger.m1868e("UTAnalytics", "Exception", th.toString());
        }
    }
}
