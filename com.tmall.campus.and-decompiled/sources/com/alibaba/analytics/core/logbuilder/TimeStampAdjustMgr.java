package com.alibaba.analytics.core.logbuilder;

import android.text.TextUtils;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.utils.HttpUtils;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.SpSetting;
import com.alibaba.analytics.utils.TaskExecutor;
import com.p1580ut.mini.extend.UTExtendSwitch;
import com.taobao.android.weex_framework.util.AtomString;
import mtopsdk.mtop.intf.MtopUnitStrategy;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class TimeStampAdjustMgr {
    public static TimeStampAdjustMgr instance = new TimeStampAdjustMgr();
    public long diff = 0;
    public String scheme = "https://";
    public String defaultHost = MtopUnitStrategy.CENTER_ONLINE_DOMAIN;
    public String urlFile = "/gw/mtop.common.getTimestamp/*";
    public boolean flag = false;

    public static TimeStampAdjustMgr getInstance() {
        return instance;
    }

    public void startSync() {
        Logger.m1865d("TimeStampAdjustMgr", "bTimeStampAdjust", Boolean.valueOf(UTExtendSwitch.bTimeStampAdjust));
        if (UTExtendSwitch.bTimeStampAdjust) {
            TaskExecutor.getInstance().schedule(null, new Runnable() { // from class: com.alibaba.analytics.core.logbuilder.TimeStampAdjustMgr.1
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String str = TimeStampAdjustMgr.this.defaultHost;
                    String str2 = SpSetting.get(Variables.getInstance().getContext(), "time_adjust_host");
                    if (!TextUtils.isEmpty(str2)) {
                        str = str2;
                    }
                    String str3 = TimeStampAdjustMgr.this.scheme + str + TimeStampAdjustMgr.this.urlFile;
                    HttpUtils.HttpResponse httpResponseSendRequest = HttpUtils.sendRequest(1, str3, null, false);
                    Logger.m1865d("TimeStampAdjustMgr", "url", str3, "response", httpResponseSendRequest);
                    if (httpResponseSendRequest == null || httpResponseSendRequest.data == null) {
                        return;
                    }
                    try {
                        byte[] bArr = httpResponseSendRequest.data;
                        JSONObject jSONObjectOptJSONObject = new JSONObject(new String(bArr, 0, bArr.length)).optJSONObject("data");
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString = jSONObjectOptJSONObject.optString("t");
                            if (TextUtils.isEmpty(strOptString)) {
                                return;
                            }
                            try {
                                long j = Long.parseLong(strOptString);
                                long j2 = j - jCurrentTimeMillis;
                                if (j2 > 180000 || jCurrentTimeMillis - j > 180000) {
                                    TimeStampAdjustMgr.this.diff = j2;
                                    TimeStampAdjustMgr.this.flag = true;
                                }
                                Logger.m1865d("TimeStampAdjustMgr", "t", strOptString, AtomString.ATOM_EXT_now, Long.valueOf(jCurrentTimeMillis), "diff", Long.valueOf(TimeStampAdjustMgr.this.diff), AgooConstants.MESSAGE_FLAG, Boolean.valueOf(TimeStampAdjustMgr.this.flag));
                            } catch (Throwable unused) {
                            }
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }, 0L);
        }
    }

    public long getCurrentMils() {
        return System.currentTimeMillis() + this.diff;
    }

    public long getCurrentMils(String str) {
        long jCurrentTimeMillis;
        try {
            jCurrentTimeMillis = Long.parseLong(str);
        } catch (Exception e) {
            Logger.m1865d("TimeStampAdjustMgr", e);
            jCurrentTimeMillis = 0;
        }
        if (jCurrentTimeMillis == 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        return jCurrentTimeMillis + this.diff;
    }

    public boolean getAdjustFlag() {
        return this.flag;
    }
}
