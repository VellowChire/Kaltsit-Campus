package com.p1580ut.mini.mtop;

import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.StringUtils;
import com.p1580ut.mini.UTAnalytics;
import com.p1580ut.mini.extend.UTExtendSwitch;
import com.p1580ut.mini.module.plugin.UTPlugin;
import com.p1580ut.mini.module.plugin.UTPluginMgr;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.mtop.stat.MtopMonitor;

/* JADX INFO: loaded from: classes8.dex */
public class UTMtopConfigExtend {
    private static final String UT_MODULE = "UTMtopConfig";
    private static final String UT_PARAM_CNT = "utparam-cnt";
    private static final int[] attentionEventIds = {2001};
    private static boolean mInit = false;

    public static synchronized void init() {
        if (!UTExtendSwitch.bUTMtopConfig) {
            Logger.m1873w("UTMtopConfigExtend", "disable UTMtopConfig");
            return;
        }
        if (mInit) {
            return;
        }
        mInit = true;
        try {
            MtopMonitor.addResponseHeaderMonitor("mtop-x-ut-config", new UTMtopMonitor());
            Logger.m1873w("UTMtopConfigExtend", "addResponseHeaderMonitor");
            UTPluginMgr.getInstance().registerPlugin(new UTPlugin() { // from class: com.ut.mini.mtop.UTMtopConfigExtend.1
                @Override // com.p1580ut.mini.module.plugin.UTPlugin
                public int[] getAttentionEventIds() {
                    return UTMtopConfigExtend.attentionEventIds;
                }

                @Override // com.p1580ut.mini.module.plugin.UTPlugin
                public String getPluginName() {
                    return UTMtopConfigExtend.UT_MODULE;
                }

                @Override // com.p1580ut.mini.module.plugin.UTPlugin
                public Map<String, String> onEventDispatch(String str, int i, String str2, String str3, String str4, Map<String, String> map) {
                    try {
                        String utparamCnt = UTMtopConfigMgr.getUtparamCnt(str);
                        if (StringUtils.isEmpty(utparamCnt)) {
                            return null;
                        }
                        HashMap map2 = new HashMap();
                        map2.put(UTMtopConfigExtend.UT_PARAM_CNT, utparamCnt);
                        UTAnalytics.getInstance().getDefaultTracker().updateNextPageUtparam(utparamCnt);
                        return map2;
                    } catch (Exception unused) {
                        return null;
                    }
                }
            });
        } catch (Throwable th) {
            Logger.m1872w("UTMtopConfigExtend", th, "初始化UTMtopMonitor监听失败");
        }
    }
}
