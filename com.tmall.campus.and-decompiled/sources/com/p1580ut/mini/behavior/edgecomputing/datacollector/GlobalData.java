package com.p1580ut.mini.behavior.edgecomputing.datacollector;

import com.alibaba.analytics.AnalyticsMgr;

/* JADX INFO: loaded from: classes8.dex */
class GlobalData {
    public static String cold_start_id;
    public static String session_id;

    public static String getUserid() {
        return AnalyticsMgr.getUid();
    }
}
