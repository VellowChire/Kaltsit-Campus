package com.kwad.components.p890ad.reward.monitor;

import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.core.p1107d.C14994c;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.monitor.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13348b {
    private static String TAG = "LivePlayMonitor";

    /* JADX INFO: renamed from: a */
    public static void m61325a(int i, String str, String str2, Long l, int i2, String str3) {
        if (l == null) {
            l = -1L;
        }
        C14471c.m66790b("ad_sdk_live_video_error_monitor", new LivePlayMonitorInfo().setScene(2).setAppId(str).setAuthorId(str2).setUserId(l).setErrorCode(i2).setErrorMsg(str3));
        C14994c.m68247d(TAG, "reportAdLiveMonitorError, status:" + i2 + " scene:2 errMsg:" + str3 + " appId:" + str + " authorId" + str2 + " userId" + l);
    }
}
