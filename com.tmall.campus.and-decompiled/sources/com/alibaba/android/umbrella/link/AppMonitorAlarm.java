package com.alibaba.android.umbrella.link;

import com.alibaba.android.umbrella.trace.UmbrellaInfo;
import com.alibaba.android.umbrella.trace.UmbrellaTracker;
import com.alibaba.mtl.appmonitor.AppMonitor;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class AppMonitorAlarm {
    public static void commitSuccessStability(String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        UmbrellaInfo.UmbrellaBuilder umbrellaBuilder = new UmbrellaInfo.UmbrellaBuilder(str2, str3, str, str4, str5);
        umbrellaBuilder.setVersion(str3).setParams(map);
        UmbrellaInfo umbrellaInfoBuild = umbrellaBuilder.build();
        AppMonitor.Alarm.commitSuccess(UmbrellaTracker.PURCHASE_MODULE, UmbrellaTracker.PURCHASE_POINT_PRE + umbrellaInfoBuild.mainBizName + UmbrellaTracker.PURCHASE_POINT_POST, umbrellaInfoBuild.toJsonString());
    }

    public static void commitFailureStability(String str, String str2, String str3, String str4, String str5, Map<String, String> map, String str6, String str7) {
        UmbrellaInfo.UmbrellaBuilder umbrellaBuilder = new UmbrellaInfo.UmbrellaBuilder(str2, str3, str, str4, str5);
        umbrellaBuilder.setVersion(str3).setParams(map);
        UmbrellaInfo umbrellaInfoBuild = umbrellaBuilder.build();
        if (umbrellaInfoBuild == null) {
            return;
        }
        AppMonitor.Alarm.commitFail(UmbrellaTracker.PURCHASE_MODULE, UmbrellaTracker.PURCHASE_POINT_PRE + umbrellaInfoBuild.mainBizName + UmbrellaTracker.PURCHASE_POINT_POST, umbrellaInfoBuild.toJsonString(), str6, str7);
    }
}
