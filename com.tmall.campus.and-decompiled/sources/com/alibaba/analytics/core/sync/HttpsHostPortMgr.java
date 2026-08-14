package com.alibaba.analytics.core.sync;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.config.SystemConfigMgr;
import com.alibaba.analytics.utils.AppInfoUtil;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.SpSetting;

/* JADX INFO: loaded from: classes2.dex */
public class HttpsHostPortMgr implements SystemConfigMgr.IKVChangeListener {
    public static HttpsHostPortMgr instance;
    public String mHttpsUrl = "https://h-adashx.ut.taobao.com/upload";

    public static synchronized HttpsHostPortMgr getInstance() {
        try {
            if (instance == null) {
                instance = new HttpsHostPortMgr();
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public HttpsHostPortMgr() {
        try {
            Context context = Variables.getInstance().getContext();
            if (context != null) {
                parseConifg(AppInfoUtil.getString(context, "utanalytics_https_host"));
                parseConifg(SpSetting.get(context, "utanalytics_https_host"));
            }
            parseConifg(SystemConfigMgr.getInstance().get("utanalytics_https_host"));
            SystemConfigMgr.getInstance().register("utanalytics_https_host", this);
        } catch (Throwable unused) {
        }
    }

    @Override // com.alibaba.analytics.core.config.SystemConfigMgr.IKVChangeListener
    public void onChange(String str, String str2) {
        parseConifg(str2);
    }

    public final void parseConifg(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mHttpsUrl = "https://" + str + "/upload";
    }

    public String getHttpsUrl() {
        Logger.m1865d("", "mHttpsUrl", this.mHttpsUrl);
        return this.mHttpsUrl;
    }
}
