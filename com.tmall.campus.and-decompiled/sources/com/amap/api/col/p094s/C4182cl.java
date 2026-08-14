package com.amap.api.col.p094s;

import android.content.Context;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.xstate.util.XStateConstants;

/* JADX INFO: renamed from: com.amap.api.col.s.cl */
/* JADX INFO: compiled from: BaseAAIDRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public class C4182cl extends AbstractC4168by {

    /* JADX INFO: renamed from: k */
    public Context f8598k;

    public C4182cl(Context context) {
        this.f8598k = context;
        m6495a(5000);
        m6499b(5000);
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: f */
    public final Map<String, String> mo5706f() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("Accept-Encoding", "gzip");
        map.put(RequestParamsUtils.USER_AGENT_KEY, "AMAP SDK Android core 4.3.2");
        map.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", "4.3.2", "core"));
        map.put("logversion", XStateConstants.VALUE_SSR_PV);
        return map;
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: e */
    public final Map<String, String> mo5789e() {
        HashMap map = new HashMap();
        map.put("key", C4161br.m5925f(this.f8598k));
        String strM5991a = C4164bu.m5991a();
        String strM5993a = C4164bu.m5993a(this.f8598k, strM5991a, C4174cd.m6165b(map));
        map.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, strM5991a);
        map.put("scode", strM5993a);
        return map;
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        if (C4167bx.m6077a().m6085b()) {
            return "https://restapi.amap.com/rest/aaid/get";
        }
        return "http://restapi.amap.com/rest/aaid/get";
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: c */
    public final String mo5704c() {
        return "core";
    }
}
