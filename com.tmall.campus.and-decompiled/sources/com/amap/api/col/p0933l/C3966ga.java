package com.amap.api.col.p0933l;

import android.content.Context;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.xstate.util.XStateConstants;

/* JADX INFO: renamed from: com.amap.api.col.3l.ga */
/* JADX INFO: compiled from: BaseAAIDRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public class C3966ga extends AbstractC3951fm {

    /* JADX INFO: renamed from: k */
    public Context f6983k;

    public C3966ga(Context context) {
        this.f6983k = context;
        setConnectionTimeout(5000);
        setSoTimeout(5000);
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public Map<String, String> getRequestHead() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("Accept-Encoding", "gzip");
        map.put(RequestParamsUtils.USER_AGENT_KEY, "AMAP SDK Android core 4.3.2");
        map.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", "4.3.2", "core"));
        map.put("logversion", XStateConstants.VALUE_SSR_PV);
        return map;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public Map<String, String> getParams() {
        HashMap map = new HashMap();
        map.put("key", C3945fg.m4293f(this.f6983k));
        String strM4359a = C3947fi.m4359a();
        String strM4361a = C3947fi.m4361a(this.f6983k, strM4359a, C3957fs.m4540b(map));
        map.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, strM4359a);
        map.put("scode", strM4361a);
        return map;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public String getURL() {
        if (C3950fl.m4452a().m4460b()) {
            return "https://restapi.amap.com/rest/aaid/get";
        }
        return "http://restapi.amap.com/rest/aaid/get";
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public String getSDKName() {
        return "core";
    }
}
