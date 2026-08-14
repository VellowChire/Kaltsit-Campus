package com.huawei.hms.push;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.aaid.plugin.ProxyCenter;
import com.huawei.hms.aaid.plugin.PushProxy;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.push.utils.p857ha.PushAnalyticsCenter;
import com.huawei.hms.push.utils.p857ha.PushBaseAnalytics;
import com.huawei.hms.support.log.HMSLog;
import com.vivo.push.PushClientConstants;

/* JADX INFO: renamed from: com.huawei.hms.push.e */
/* JADX INFO: compiled from: PushAnalyticsUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12703e {

    /* JADX INFO: renamed from: a */
    public static final String f53547a = "e";

    /* JADX INFO: renamed from: a */
    public static void m57184a(Context context, String str, String str2, String str3) {
        PushBaseAnalytics pushAnalytics = PushAnalyticsCenter.getInstance().getPushAnalytics();
        if (pushAnalytics == null) {
            return;
        }
        Bundle bundleM57183a = m57183a(context, str, str2);
        HMSLog.m57339i(f53547a, "eventId:" + str3 + ",UserProfiles:" + bundleM57183a.toString());
        pushAnalytics.report(context, str3, bundleM57183a);
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m57183a(Context context, String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("sdkVer", String.valueOf(50101300));
        bundle.putString(PushClientConstants.TAG_PKG_NAME, context.getPackageName());
        bundle.putString("aaid", HmsInstanceId.getInstance(context).getId());
        PushProxy proxy = ProxyCenter.getProxy();
        if (proxy != null) {
            bundle.putString("proxyType", proxy.getProxyType());
        }
        bundle.putString(RemoteMessageConst.MSGID, str);
        if (!TextUtils.isEmpty(str2)) {
            bundle.putString("analyticInfo", str2);
        }
        return bundle;
    }
}
