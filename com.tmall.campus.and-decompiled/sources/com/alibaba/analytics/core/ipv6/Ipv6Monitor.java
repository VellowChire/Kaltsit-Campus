package com.alibaba.analytics.core.ipv6;

import com.alibaba.analytics.core.config.UTSampleConfBiz;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.analytics.core.store.LogStoreMgr;
import com.taobao.accs.utl.UTMini;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class Ipv6Monitor {
    public static boolean bSendIpv6Init = false;
    public static int mIpStack;

    public static void setIpStack(int i) {
        mIpStack = i;
    }

    public static void sendIpv6DetectEvent(long j) {
        if (UTSampleConfBiz.getInstance().isSampleSuccess(UTMini.EVENTID_AGOO, "IPV6_DETECT")) {
            HashMap map = new HashMap();
            map.put("type", "" + mIpStack);
            map.put("time", "" + j);
            LogStoreMgr.getInstance().add(new Log("UT_ANALYTICS", "19999", "IPV6_DETECT", "", "", map));
        }
    }

    public static void sendIpv6Init(boolean z, int i, long j) {
        if (bSendIpv6Init) {
            return;
        }
        bSendIpv6Init = true;
        if (UTSampleConfBiz.getInstance().isSampleSuccess(UTMini.EVENTID_AGOO, "IPV6_INIT")) {
            HashMap map = new HashMap();
            if (z) {
                map.put("success", "1");
            } else {
                map.put("success", "0");
                map.put("errorCode", "" + i);
            }
            map.put("time", "" + j);
            map.put("type", "" + mIpStack);
            LogStoreMgr.getInstance().add(new Log("UT_ANALYTICS", "19999", "IPV6_INIT", "", "", map));
        }
    }

    public static void sendIpv6Error(int i, long j) {
        if (UTSampleConfBiz.getInstance().isSampleSuccess(UTMini.EVENTID_AGOO, "IPV6_ERROR")) {
            HashMap map = new HashMap();
            map.put("errorCode", "" + i);
            map.put("time", "" + j);
            map.put("type", "" + mIpStack);
            LogStoreMgr.getInstance().add(new Log("UT_ANALYTICS", "19999", "IPV6_ERROR", "", "", map));
        }
    }
}
